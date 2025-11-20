package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.Gender;
import com.tist.domain.CaseSubsidy;
import com.tist.domain.CaseSubsidyRecord;
import com.tist.domain.Case;
import com.tist.domain.User;
import com.tist.service.CaseService;
import com.tist.service.CaseSubsidyRecordService;
import com.tist.service.CountryCodeService;
import com.tist.service.CaseSubsidyService;
import com.tist.util.ControllerUtils;

import net.sf.jasperreports.engine.json.expression.member.ObjectKeyExpression;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.domain.enum_package.ReviewType;
import com.tist.security.SecurityContext;
import com.tist.domain.enum_package.CaseSubType;
import com.tist.domain.enum_package.CaseSubsidyType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.GuardianTitleType;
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
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getConditions().put("subsidyStatus", CaseSubsidyType.未發放.getCode());
            queryContext.getSorts().put("createTime", "desc");
        }
        Page<CaseSubsidy> page = service.queryAll(queryContext);
        model.addAttribute("page", page);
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
        if (ids == null || ids.isEmpty()) {
            return "/admin/case-subsidy-soc/index";
        }
        if (all) {
            Map<String, Object> conditions1 = new HashMap<>();
            conditions1.put("yyy", yyy);
            conditions1.put("month", month);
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
        return "/admin/case-subsidy-soc/index";
    }
}
