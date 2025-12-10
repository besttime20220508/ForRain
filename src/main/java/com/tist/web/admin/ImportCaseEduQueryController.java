package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.PermissionControl;
import com.tist.bean.MessageBean;
import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.Case;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportCaseEdu;
import com.tist.domain.ImportCaseSoc;
import com.tist.domain.ImportComparison;
import com.tist.domain.ImportLog;
import com.tist.service.CountryCodeService;
import com.tist.service.ImportCaseEduService;
import com.tist.service.ImportComparisonService;
import com.tist.service.ImportLogService;

import org.springframework.beans.factory.annotation.Value;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.tist.domain.enum_package.OperationMenu;
import com.tist.security.SecurityContext;
import com.tist.domain.enum_package.ImportStatus;
import com.tist.domain.enum_package.ImportType;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.OperationAction;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 發放資料匯入(社)
 *
 * @author adair
 */
@Controller("com.tist.web.admin.ImportCaseEduQueryController")
@RequestMapping("/admin/import-case-edu-query")
@SessionAttributes("queryContext")
public class ImportCaseEduQueryController extends BaseController {

    private static final String VIEW_INDEX = "/admin/import-case-edu-query/index";

    @Value("${tist.admin.download.import-case-edu}")
    private String template;

    @Resource
    private ImportCaseEduService service;

    @Resource
    private ImportLogService logService;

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

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String query(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.發放資料匯入教, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
            LocalDate last = LocalDate.now().minusMonths(1);
            queryContext.getConditions().put("yyy", (last.getYear() - 1911) + "");
            queryContext.getConditions().put("month", MonthType.getMonthTypeByInt(last.getMonthValue() - 1).name());
        }
        model.addAttribute("queryContext", queryContext);
        Page<ImportCaseEdu> page = service.queryAll(queryContext);
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }
    
    /** 匯入 */
    @PostMapping("/import")
    public String importData(@ModelAttribute("file") FileAttach file,
                             @ModelAttribute("queryContext") QueryContext queryContext,
                             RedirectAttributes redirectAttributes,
                             BindingResult bindingResult) throws IOException {
        if (bindingResult.hasErrors()) {
            return "redirect:/admin/import-case-edu/index";
        }

        // 檢查有無正在匯檔案
        MessageBean logResult = checkImportLog();
        if (logResult.isSuccess()) {
            redirectAttributes.addFlashAttribute("msg", logResult);
            return "redirect:/admin/import-case-edu/index";
        }
        Integer yyy = Optional.ofNullable(queryContext.getConditions().get("yyy"))
                .filter(s -> !s.trim().isEmpty())
                .map(Integer::parseInt)
                .orElse(0);
        MonthType month = Optional.ofNullable(queryContext.getConditions().get("month"))
                .filter(s -> !s.trim().isEmpty())
                .map(MonthType::valueOf)
                .orElse(MonthType.一月);
        int rowIndex = service.Import(yyy, month, file);
        ImportLog log = new ImportLog();
        log.setYyy(yyy);
        log.setMonth(month);
        log.setExpectImport(rowIndex-1);
        log.setImpUser(SecurityContext.getUser());
        log.setType(ImportType.發放資料教);
        log.setStatus(ImportStatus.匯入完成);
        log.setActualImport(rowIndex-1);
        logService.save(log);
        return "redirect:/admin/import-case-edu/index";
    }

    private MessageBean checkImportLog() {
        MessageBean msg = new MessageBean(false, "");
        Map<String, Object> condition = new HashMap<>();
        condition.put("type", ImportType.發放資料教);
        ImportLog checkLog = logService.findAll(condition)
                .stream().max(Comparator.comparing(ImportLog::getCreateTime)).orElse(null);
        if (Objects.nonNull(checkLog) && checkLog.getStatus().equals(ImportStatus.匯入中)) {
            msg.setSuccess(true);
            msg.setMessage("檔案匯入中，請勿重複匯入");
            return msg;
        }
        return msg;
    }

    /** 範例下載 */
    @GetMapping({"template"})
    @PermissionControl
    public ResponseEntity<byte[]> template() {
        try {
            java.io.File file = new java.io.File(template);
            if (!file.exists()) {
                throw new IOException("檔案不存在: " + template);
            }
            
            try (FileInputStream fis = new FileInputStream(file)) {
                byte[] fileBytes = new byte[(int) file.length()];
                int bytesRead = fis.read(fileBytes);
                if (bytesRead != fileBytes.length) {
                    throw new IOException("無法讀取檔案: " + template);
                }

                String ext = getExtension(template, "xlsx");
                String encodedFileName = URLEncoder.encode("發放資料(教)." + ext, StandardCharsets.UTF_8.toString());
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
                headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + encodedFileName);
                
                return ResponseEntity
                    .ok()
                    .headers(headers)
                    .body(fileBytes);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage().getBytes());
        }
    }

    @RequestMapping(UrlPattern.EXPORT)
    @ResponseBody
    public ResponseEntity<org.springframework.core.io.Resource> export(
            @ModelAttribute("queryContext") QueryContext queryContext
    ) {
        QueryContext ctx = null != queryContext ? queryContext : new QueryContext();

        int yyy = Integer.parseInt(ctx.getConditions().get("yyy"));
        MonthType month = MonthType.valueOf(ctx.getConditions().get("month"));
        // 轉換查詢條件
        Map<String, Object> _conditions = service.getBaseRepository().convertConditions(ctx.getConditions());
        _conditions.putAll(ctx.getRawConditions());

        List<ImportCaseEdu> list = service.findAll(_conditions);

        // 轉成一整段文字（每行一個身分證字號）
        StringBuilder sb = new StringBuilder();
        list.stream()
            .map(ImportCaseEdu::getIdNumber)
            .filter(Objects::nonNull)    //過濾掉 null
            .forEach(id -> sb.append(id).append("\n"));

        byte[] bytes = sb.toString().getBytes(StandardCharsets.UTF_8);
        ByteArrayResource resource = new ByteArrayResource(bytes);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        headers.setContentDispositionFormData("attachment", "idnumbers.txt");
        headers.setContentLength(bytes.length);

        importComparisonService.initData(yyy, month);
        Map<String, Object> conditions = new HashMap<>();
        conditions.put("yyy", yyy);
        conditions.put("month", month);
        conditions.put("type", ImportUnitType.教育處);
        List<ImportComparison> importComparisonList = importComparisonService.findAll(conditions);
        for (ImportComparison importComparison : importComparisonList) {
            importComparison.setStep2("V");
            importComparisonService.update(importComparison);
        }
        
        return ResponseEntity.ok()
                .headers(headers)
                .body(resource);
    }
    
    protected String getExtension(String filename, String orElse) {
        return Optional.ofNullable(filename)
            .filter(s -> s.contains("."))
            .map(s -> s.substring(s.lastIndexOf(".") + 1))
            .orElse(orElse);
    }
}
