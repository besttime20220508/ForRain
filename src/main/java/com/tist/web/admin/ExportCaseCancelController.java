package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.ImportComparison;
import com.tist.domain.AmountSetting;
import com.tist.domain.Case;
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
@Controller("com.tist.web.admin.ExportCaseCancelController")
@RequestMapping("/admin/export-case-cancel")
@SessionAttributes("queryContext")
public class ExportCaseCancelController extends BaseController {

    private static final String VIEW_INDEX = "/admin/export-case-cancel/index";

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
        maps.put("第一階段", CaseStatusType.第一階段);
        maps.put("第二階段", CaseStatusType.第二階段);
        return maps;
    }

    @ModelAttribute("townMap")
    public Map<String, String> getTown() {
        return codeService.getHsinchuTowns();
    }

    /** 首頁列表 */
    @RequestMapping({UrlPattern.EMPTY, UrlPattern.INDEX})
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model, HttpServletRequest request) {
        addOperationLog(OperationMenu.註銷清冊, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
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
        addOperationLog(OperationMenu.註銷清冊, OperationAction.匯出, "", !queryContext.getConditions().isEmpty());
        Map<String, String> conditions = queryContext.getConditions();
        LocalDate startDate = Optional.ofNullable(conditions.get("startDate"))
                .filter(s -> !s.trim().isEmpty())
                .map(s ->  {
                    String[] parts = s.split("/");
                    int year = Integer.parseInt(parts[0]) + 1911;
                    int month = Integer.parseInt(parts[1]);
                    int day = Integer.parseInt(parts[2]);
                    return LocalDate.of(year, month, day);
                })
                .orElse(null);
        LocalDate endDate = Optional.ofNullable(conditions.get("endDate"))
                .filter(s -> !s.trim().isEmpty())
                .map(s ->  {
                    String[] parts = s.split("/");
                    int year = Integer.parseInt(parts[0]) + 1911;
                    int month = Integer.parseInt(parts[1]);
                    int day = Integer.parseInt(parts[2]);
                    return LocalDate.of(year, month, day);
                })
                .orElse(null);      
        CaseStatusType status =  CaseStatusType.valueOf(conditions.get("status"));

        Map<String, Object> maps = new HashMap<>();
        maps.put("after-cancelDate", startDate);
        maps.put("before-cancelDate", endDate);
        maps.put("status", status);
        maps.put("isCancel", true);

        List<Case> list = caseService.findAll(maps);
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("註銷清冊");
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
            "階段", "註銷日期", 
            "幼童姓名", "幼童身分證", "出生日期", 
            "註銷人員", "註銷原因"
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
        for (Case data : list) {
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getStatus().name());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, DateUtils.format(data.getCancelDate(), DateUtils.EEEMMDD));
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getName());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getIdNumber());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, DateUtils.format(data.getBirthday(), DateUtils.EEEMMDD));
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getModifyUserId());
            ExcelUtils.setCell(sheet, rowIndex, cellIndex++, cellStyle, data.getCancelRemark());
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
