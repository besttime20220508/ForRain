package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.ImportComparison;
import com.tist.domain.AmountSetting;
import com.tist.domain.CaseSubsidy;
import com.tist.domain.CaseSubsidyRecord;
import com.tist.domain.User;
import com.tist.service.AmountSettingService;
import com.tist.service.CaseService;
import com.tist.service.CaseSubsidyRecordService;
import com.tist.service.CountryCodeService;
import com.tist.service.ImportComparisonService;
import com.tist.util.DateUtils;
import com.tist.util.ExcelUtils;
import com.tist.service.CaseSubsidyService;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.security.SecurityContext;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.CaseSubsidyType;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.OperationAction;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 發放清冊
 *
 * @author adair
 */
@Controller("com.tist.web.admin.ExportCaseReissuedSubsidyController")
@RequestMapping("/admin/export-case-reissued-subsidy")
@SessionAttributes("queryContext")
public class ExportCaseReissuedSubsidyController extends BaseController {

    private static final String VIEW_INDEX = "/admin/export-case-reissued-subsidy/index";

    @Resource
    private CaseSubsidyService service;

    @Resource
    private CaseSubsidyRecordService caseSubsidyRecordService;

    @Resource
    private CaseService caseService;

    @Resource
    protected CountryCodeService codeService;

    @Resource
    private ImportComparisonService importComparisonService;

    @EncodableResource(MonthType.class)
    private Map<String, MonthType> monthType;

    @ModelAttribute("monthTypeMap")
    public Map<String, MonthType> getMonthTypeMap() {
        return monthType;
    }

    @ModelAttribute("CaseStatusTypeMap")
    public Map<String, CaseStatusType> getCaseStatusTypeMap() {
        Map<String, CaseStatusType> maps = new HashMap<>();
        maps.put("社會局", CaseStatusType.第一階段);
        maps.put("教育局", CaseStatusType.第二階段);
        return maps;
    }

    @ModelAttribute("townMap")
    public Map<String, String> getTown() {
        return codeService.getHsinchuTowns();
    }

    /** 首頁列表 */
    @RequestMapping({UrlPattern.EMPTY, UrlPattern.INDEX})
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model, HttpServletRequest request) {
        addOperationLog(OperationMenu.發放清冊, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        String method = request.getMethod();
        if (method.equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getConditions().put("status", CaseStatusType.第一階段.name());
            queryContext.getSorts().put("createTime", "desc");
        }
        return VIEW_INDEX;
    }

    @RequestMapping("export")
    @ResponseBody
    public ResponseEntity<org.springframework.core.io.Resource> export(
            @ModelAttribute("queryContext") QueryContext queryContext
    ) {
        addOperationLog(OperationMenu.發放清冊, OperationAction.匯出, "", !queryContext.getConditions().isEmpty());
        Map<String, String> conditions = queryContext.getConditions();
        String town = Optional.ofNullable(conditions.get("registrationTown"))
                .filter(s -> !s.trim().isEmpty())
                .orElse("");
        String idNumber = Optional.ofNullable(conditions.get("idNumber"))
                .filter(s -> !s.trim().isEmpty())
                .orElse("");
        String name = Optional.ofNullable(conditions.get("name"))
                .filter(s -> !s.trim().isEmpty())
                .orElse("");                
        CaseStatusType status =  CaseStatusType.valueOf(conditions.get("status"));
        MonthType month =  MonthType.valueOf(conditions.get("month"));
        MonthType subsidyMonth =  MonthType.valueOf(conditions.get("subsidyMonth"));

        Map<String, Object> maps = new HashMap<>();
        maps.put("month", month);
        maps.put("subsidyMonth", subsidyMonth);
        maps.put("like-idNumber", idNumber);
        maps.put("like-name", name);
        maps.put("status", status);
        maps.put("registrationTown.id", town);

        List<CaseSubsidyRecord> list = caseSubsidyRecordService.findAll(maps);
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("發放清冊");
        int rowIndex = 0;
        int cellIndex = 0;

        Font boldFont = workbook.createFont();
        boldFont.setBold(true);
        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setWrapText(true);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headerStyle.setFont(boldFont);

        String[] headers = {
            "補助年月", "發放年月", "發放單位", 
            "幼童姓名\r\n身分證號", "戶籍縣市\r\n鄉鎮", "設籍日期", 
            "監護人一姓名\r\n身分證號", "戶籍縣市\r\n鄉鎮", "設籍日期", 
            "監護人二姓名\r\n身分證號", "戶籍縣市\r\n鄉鎮", "設籍日期",
            "領款人姓名\r\n身分證號", "局號\r\n帳號", "金額"
        };

        for (int i = 0; i < headers.length; i++) {
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, headerStyle, headers[i]);
        }
        rowIndex++;
        cellIndex = 0;

        CellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setWrapText(true);
        cellStyle.setAlignment(HorizontalAlignment.CENTER);
        cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (CaseSubsidyRecord data : list) {
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getYyy() + "年" + data.getMonth().getCode());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getSubsidyYyy() + "年" + data.getSubsidyMonth().getCode());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getStatus() == CaseStatusType.第一階段 ? "社會局" : "教育局");
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getName() + "\r\n" + data.getIdNumber());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getRegistrationCity().getName() + "\r\n" + data.getRegistrationTown().getName());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getDateOfNaturalization().format(formatter));
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getName1() + "\r\n" + data.getIdNumber1());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getRegistrationCity1().getName() + "\r\n" + data.getRegistrationTown1().getName());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getDateOfNaturalization1().format(formatter));
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getName2() + "\r\n" + data.getIdNumber2());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getRegistrationCity2().getName() + "\r\n" + data.getRegistrationTown2().getName());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getDateOfNaturalization2().format(formatter));
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getPaymentName() + "\r\n" + data.getPaymentIdNumber());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getPostOfficeNumber() + "\r\n" + data.getPostOfficeAccount());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getAmount() + "");
            rowIndex++;
            cellIndex = 0;
        }

        // 自適應列寬
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
            
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            workbook.write(out);
            workbook.close();

            ByteArrayResource resource = new ByteArrayResource(out.toByteArray());

            String fileName = URLEncoder.encode("發放清冊.xlsx", StandardCharsets.UTF_8.toString())
                            .replaceAll("\\+", "%20");
            HttpHeaders headersResp = new HttpHeaders();
            headersResp.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName);

            return ResponseEntity.ok()
                    .headers(headersResp)
                    .contentLength(resource.contentLength())
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(resource);

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
