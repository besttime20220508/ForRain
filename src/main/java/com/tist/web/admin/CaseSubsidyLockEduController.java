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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 鎖帳及產出媒體檔
 *
 * @author adair
 */
@Controller("com.tist.web.admin.CaseSubsidyLockEduController")
@RequestMapping("/admin/case-subsidy-lock-edu")
@SessionAttributes("queryContext")
public class CaseSubsidyLockEduController extends BaseController {

    private static final String VIEW_INDEX = "/admin/case-subsidy-lock-edu/index";
    private static final String VIEW_INPUT = "/admin/case-subsidy-lock-edu/input";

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
    
    @Resource
    private AmountSettingService amountSettingService;

    @EncodableResource(MonthType.class)
    private Map<String, MonthType> monthType;

    @ModelAttribute("monthTypeMap")
    public Map<String, MonthType> getMonthTypeMap() {
        return monthType;
    }
    
    @EncodableResource(CaseSubsidyType.class)
    private Map<String, CaseSubsidyType> caseSubsidyType;

    @ModelAttribute("CaseSubsidyType")
    public Map<String, CaseSubsidyType> getCaseSubsidyTypeMap() {
        return caseSubsidyType;
    }

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.鎖帳及產出媒體檔, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        User user = SecurityContext.getUser();
        LocalDate last = LocalDate.now().minusMonths(1);
        int yyy = (last.getYear() - 1911);
        MonthType month = MonthType.getMonthTypeByInt(last.getMonthValue() - 1);
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getConditions().put("lockedDate", "null");
            queryContext.getConditions().put("ne-subsidyStatus", CaseSubsidyType.未發放.name());
            queryContext.getConditions().put("subsidyYyy", yyy + "");
            queryContext.getConditions().put("subsidyMonth", month.name());
            queryContext.getSorts().put("createTime", "desc");
        }
        queryContext.getConditions().put("status", CaseStatusType.第二階段.name());
        queryContext.getConditions().put("isCancel", "false");
        Page<CaseSubsidyRecord> page = caseSubsidyRecordService.queryAll(queryContext);
        model.addAttribute("page", page);
        CaseSubsidyRecord main = new CaseSubsidyRecord();
        main.setAppropriationDate(LocalDate.now());
        model.addAttribute("main", main);
        model.addAttribute("queryContext", queryContext);
        return VIEW_INDEX;
    }

    /** 產出檔案 */
    @PostMapping({"send"})
    @PermissionControl
    public void send(Model model, @RequestBody Map<String, Object> requestBody, BindingResult result, HttpServletResponse response) {
        User user = SecurityContext.getUser();
        String _appropriationDate = (String) requestBody.get("appropriationDate");
        LocalDate appropriationDate = DateUtils.parseRocDate(_appropriationDate);

        List<AmountSetting> amountSettings = amountSettingService.findAll();
        Map<String, Object> conditions1 = new HashMap<>();
        conditions1.put("lockedDate", null);
        conditions1.put("status", CaseStatusType.第二階段);
        conditions1.put("isCancel", false);
        List<CaseSubsidyRecord> _list = caseSubsidyRecordService.findAll(conditions1);
        List<CaseSubsidyRecord> _list1 = new ArrayList<>();
        for (CaseSubsidyRecord caseSubsidyRecord : _list) {
            if (caseSubsidyRecord.getAppropriationDate() == null) {
                List<AmountSetting> _amountSettings = amountSettings.stream()
                    .filter(x -> x.getYyy() == caseSubsidyRecord.getSubsidyYyy())
                    .collect(Collectors.toList());
                if (_amountSettings.size() > 0) {
                    AmountSetting amountSetting = _amountSettings.get(0);
                    caseSubsidyRecord.setAmount(amountSetting.getAmountEdu());
                    caseSubsidyRecord.setAppropriationDate(appropriationDate);
                    caseSubsidyRecord.setLockedDate(LocalDate.now());
                    _list1.add(caseSubsidyRecordService.update(caseSubsidyRecord));
                }
            }
        }
        caseSubsidyRecordService.createMediaFile(_list1, LocalDate.now(), response);
    }
}
