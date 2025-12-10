package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.PermissionControl;
import com.tist.bean.MessageBean;
import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.Case;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportCaseSoc;
import com.tist.domain.ImportComparison;
import com.tist.domain.ImportGuardianEdu;
import com.tist.domain.ImportHouseholdRegistrationEdu;
import com.tist.domain.ImportLog;
import com.tist.service.CaseService;
import com.tist.service.CountryCodeService;
import com.tist.service.ImportComparisonService;
import com.tist.service.ImportGuardianEduService;
import com.tist.service.ImportHouseholdRegistrationEduService;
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
import com.tist.domain.enum_package.CaseStatusType;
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
@Controller("com.tist.web.admin.ImportHouseholdRegistrationEduController")
@RequestMapping("/admin/import-household-registration-edu")
@SessionAttributes("queryContext")
public class ImportHouseholdRegistrationEduController extends BaseController {

    private static final String VIEW_INDEX = "/admin/import-household-registration-edu/index";
    private static final String VIEW_QUERY = "/admin/import-household-registration-edu/query";

    @Value("${tist.admin.download.import-household-registration-edu}")
    private String template;

    @Resource
    private ImportHouseholdRegistrationEduService service;

    @Resource
    private ImportLogService logService;

    @Resource
    protected CountryCodeService codeService;

    @Resource
    private CaseService caseService;

    @Resource
    private ImportComparisonService importComparisonService;

    @Resource
    private ImportGuardianEduService importGuardianEduService;

    @EncodableResource(MonthType.class)
    private Map<String, MonthType> monthType;

    @ModelAttribute("monthTypeMap")
    public Map<String, MonthType> getMonthTypeMap() {
        return monthType;
    }

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.戶政資料匯出匯入教, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
            LocalDate last = LocalDate.now().minusMonths(1);
            queryContext.getConditions().put("yyy", (last.getYear() - 1911) + "");
            queryContext.getConditions().put("month", MonthType.getMonthTypeByInt(last.getMonthValue() - 1).name());
        }
        queryContext.getConditions().put("type", ImportType.戶政資料匯出匯入教.name());
        Page<ImportLog> page = logService.queryAll(queryContext);
        model.addAttribute("queryContext", queryContext);
        model.addAttribute("page", page);
        model.addAttribute("file", new FileAttach());
        return VIEW_INDEX;
    }

    @GetMapping({"delete"})
    @ResponseBody
    public boolean delete(@ModelAttribute("queryContext") QueryContext queryContext) {
        queryContext.getConditions().put("type", ImportType.戶政資料匯出匯入教.name());
        Page<ImportLog> page = logService.queryAll(queryContext);
        for (ImportLog importLog : page.getContent()) {
            logService.delete(importLog.getId());
        }
        return true;
    }


    /** 查詢列表 */
    @RequestMapping({ "query" })
    public String query(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.戶政資料匯出匯入教, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }
        Page<ImportHouseholdRegistrationEdu> page = service.queryAll(queryContext);
        model.addAttribute("page", page);
        return VIEW_QUERY;
    }
    
    /** 匯入 */
    @PostMapping("/import")
    public String importData(@ModelAttribute("file") FileAttach file,
                             @ModelAttribute("queryContext") QueryContext queryContext,
                             RedirectAttributes redirectAttributes,
                             BindingResult bindingResult) throws IOException {
        if (bindingResult.hasErrors()) {
            return "redirect:/admin/import-household-registration-edu/index";
        }

        // 檢查有無正在匯檔案
        MessageBean logResult = checkImportLog();
        if (logResult.isSuccess()) {
            redirectAttributes.addFlashAttribute("msg", logResult);
            return "redirect:/admin/import-household-registration-edu/index";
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
        log.setType(ImportType.戶政資料匯出匯入教);
        log.setStatus(ImportStatus.匯入完成);
        log.setActualImport(rowIndex-1);
        logService.save(log);
        return "redirect:/admin/import-household-registration-edu/index";
    }

    private MessageBean checkImportLog() {
        MessageBean msg = new MessageBean(false, "");
        Map<String, Object> condition = new HashMap<>();
        condition.put("type", ImportType.戶政資料匯出匯入教);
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

                String ext = getExtension(template, "docx");
                String encodedFileName = URLEncoder.encode("FD0207." + ext, StandardCharsets.UTF_8.toString());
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
        Map<String, Object> map = new HashMap<>();
        // map.put("type", CaseType.中央案件);
        map.put("status", CaseStatusType.第二階段);
        List<Case> list = caseService.findAll(map);

        // 轉成一整段文字（每行一個身分證字號）
        StringBuilder sb = new StringBuilder();
        list.stream()
            .map(Case::getIdNumber)
            .filter(Objects::nonNull)    //過濾掉 null
            .forEach(id -> sb.append(id).append("\n"));
        list.stream()
            .map(Case::getIdNumber1)
            .filter(Objects::nonNull)    //過濾掉 null
            .forEach(id -> sb.append(id).append("\n"));
        list.stream()
            .map(Case::getIdNumber2)
            .filter(Objects::nonNull)    //過濾掉 null
            .forEach(id -> sb.append(id).append("\n"));

        byte[] bytes = sb.toString().getBytes(StandardCharsets.UTF_8);
        ByteArrayResource resource = new ByteArrayResource(bytes);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        headers.setContentDispositionFormData("attachment", "idnumbers.txt");
        headers.setContentLength(bytes.length);

        Integer yyy = Optional.ofNullable(queryContext.getConditions().get("yyy"))
                .filter(s -> !s.trim().isEmpty())
                .map(Integer::parseInt)
                .orElse(0);
        MonthType month = Optional.ofNullable(queryContext.getConditions().get("month"))
                .filter(s -> !s.trim().isEmpty())
                .map(MonthType::valueOf)
                .orElse(MonthType.一月);
        
        importComparisonService.initData(yyy, month);
        Map<String, Object> conditions = new HashMap<>();
        conditions.put("yyy", yyy);
        conditions.put("month", month);
        conditions.put("type", ImportUnitType.教育處);
        List<ImportComparison> importComparisonList = importComparisonService.findAll(conditions);
        for (ImportComparison importComparison : importComparisonList) {
            importComparison.setStep4("V");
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
