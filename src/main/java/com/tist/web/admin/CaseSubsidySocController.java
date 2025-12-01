package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.ImportComparison;
import com.tist.domain.CaseSubsidy;
import com.tist.domain.CaseSubsidyRecord;
import com.tist.domain.User;
import com.tist.service.CaseService;
import com.tist.service.CaseSubsidyRecordService;
import com.tist.service.CountryCodeService;
import com.tist.service.ImportComparisonService;
import com.tist.service.CaseSubsidyService;

import org.springframework.data.domain.Page;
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

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 發放作業
 *
 * @author adair
 */
@Controller("com.tist.web.admin.CaseSubsidySocController")
@RequestMapping("/admin/case-subsidy-soc")
@SessionAttributes("queryContext")
public class CaseSubsidySocController extends BaseController {

    private static final String VIEW_INDEX = "/admin/case-subsidy-soc/index";
    private static final String VIEW_INPUT = "/admin/case-subsidy-soc/input";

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
    
    @EncodableResource(CaseSubsidyType.class)
    private Map<String, CaseSubsidyType> caseSubsidyType;

    @ModelAttribute("caseSubsidyType")
    public Map<String, CaseSubsidyType> getCaseSubsidyTypeMap() {
        return caseSubsidyType;
    }

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.發放作業, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        User user = SecurityContext.getUser();
        LocalDate last = LocalDate.now().minusMonths(1);
        int yyy = (last.getYear() - 1911);
        MonthType month = MonthType.getMonthTypeByInt(last.getMonthValue() - 1);
        int subsidyYyy = (LocalDate.now().getYear() - 1911);
        MonthType subsidyMonth = MonthType.getMonthTypeByInt(LocalDate.now().getMonthValue() - 1);
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getConditions().put("subsidyStatus", CaseSubsidyType.未發放.name());
            queryContext.getSorts().put("createTime", "desc");
        }
        queryContext.getConditions().put("yyy", yyy + "");
        queryContext.getConditions().put("month", month.name());
        queryContext.getConditions().put("status", CaseStatusType.第一階段.name());
        queryContext.getConditions().put("isCancel", "false");
        Page<CaseSubsidy> page = service.queryAll(queryContext);
        model.addAttribute("page", page);
        CaseSubsidy main = new CaseSubsidy();
        main.setSubsidyYyy(subsidyYyy);
        main.setSubsidyMonth(subsidyMonth);
        model.addAttribute("main", main);
        model.addAttribute("queryContext", queryContext);
        return VIEW_INDEX;
    }

    /** 發放處理 */
    @PostMapping({"send"})
    @PermissionControl
    public String send(Model model, @RequestBody Map<String, Object> requestBody, BindingResult result) {
        User user = SecurityContext.getUser();
        List<String> ids = (List<String>) requestBody.get("ids");
        Boolean all = (Boolean) requestBody.get("all");
        int yyy = Integer.parseInt((String) requestBody.get("yyy"));
        MonthType month = MonthType.valueOf((String) requestBody.get("month"));
        LocalDate last = LocalDate.of(yyy + 1911, month.getValue(), 1).minusMonths(1);
        if (ids == null || ids.isEmpty()) {
            return "/admin/case-subsidy-soc/index";
        }
        if (all) {
            Map<String, Object> conditions1 = new HashMap<>();
            conditions1.put("yyy", last.getYear() - 1911);
            conditions1.put("month", MonthType.getMonthTypeByInt(last.getMonthValue() - 1));
            List<CaseSubsidy> _list = service.findAll(conditions1);
            for (CaseSubsidy data : _list) {
                if (data.getSubsidyStatus() == CaseSubsidyType.未發放) {
                    data.setSubsidyStatus(CaseSubsidyType.已發放);
                    data.setSubsidyYyy(yyy);
                    data.setSubsidyMonth(month);
                    CaseSubsidyRecord _data = caseSubsidyRecordService.copyFromCaseSubsidy(data);
                    caseSubsidyRecordService.save(_data);
                    service.update(data);
                }                
            }
        } else {
            for (String id : ids) {
                CaseSubsidy data = service.findOne(id);
                if (data.getSubsidyStatus() == CaseSubsidyType.未發放) {
                    data.setSubsidyStatus(CaseSubsidyType.已發放);
                    data.setSubsidyYyy(yyy);
                    data.setSubsidyMonth(month);
                    CaseSubsidyRecord _data = caseSubsidyRecordService.copyFromCaseSubsidy(data);
                    caseSubsidyRecordService.save(_data);
                    service.update(data);
                }
            }
        }

        importComparisonService.initData(last.getYear() - 1911, MonthType.getMonthTypeByInt(last.getMonthValue() - 1));
        Map<String, Object> conditions = new HashMap<>();
        conditions.put("yyy", last.getYear() - 1911);
        conditions.put("month", MonthType.getMonthTypeByInt(last.getMonthValue() - 1));
        conditions.put("type", ImportUnitType.社會處);
        List<ImportComparison> importComparisonList = importComparisonService.findAll(conditions);
        for (ImportComparison importComparison : importComparisonList) {
            importComparison.setStep7("V");
            importComparisonService.update(importComparison);
        }
        return "/admin/case-subsidy-soc/index";
    }
}
