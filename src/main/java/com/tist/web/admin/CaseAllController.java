package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.Gender;
import com.tist.domain.Case;
import com.tist.domain.CaseSubsidyRecord;
import com.tist.service.CountryCodeService;
import com.tist.service.CaseService;
import com.tist.service.CaseSubsidyRecordService;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.domain.enum_package.ReviewType;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.GuardianTitleType;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.OperationAction;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 全部案件查詢
 *
 * @author adair
 */
@Controller("com.tist.web.admin.CaseAllController")
@RequestMapping("/admin/case-all")
@SessionAttributes("queryContext")
public class CaseAllController extends BaseController {

    private static final String VIEW_INDEX = "/admin/case-all/index";
    private static final String VIEW_VIEW = "/admin/case-all/view";

    @Resource
    private CaseService service;

    @Resource
    private CaseSubsidyRecordService caseSubsidyRecordService;

    @Resource
    protected CountryCodeService codeService;

    @ModelAttribute("townMap")
    public Map<String, String> getTown() {
        return codeService.getHsinchuTowns();
    }

    @EncodableResource(CaseType.class)
    private Map<CaseType, CaseType> caseType;
    
    @ModelAttribute("caseType")
    public Map<CaseType, CaseType> getCaseType() {
        return this.caseType;
    }

    @EncodableResource(CaseStatusType.class)
    private Map<CaseStatusType, CaseStatusType> caseStatusType;
    
    @ModelAttribute("caseStatusType")
    public Map<CaseStatusType, CaseStatusType> getCaseStatusType() {
        return this.caseStatusType;
    }

    @EncodableResource(MonthType.class)
    private Map<String, MonthType> monthType;

    @ModelAttribute("monthTypeMap")
    public Map<String, MonthType> getMonthTypeMap() {
        return monthType;
    }

    @EncodableResource(Gender.class)
    private Map<Gender, Gender> gender;
    
    @ModelAttribute("gender")
    public Map<Gender, Gender> getGender() {
        return this.gender;
    }

    @EncodableResource(GuardianTitleType.class)
    private Map<GuardianTitleType, GuardianTitleType> guardianTitleType;
    
    @ModelAttribute("guardianTitleType")
    public Map<GuardianTitleType, GuardianTitleType> getGuardianTitleType() {
        return this.guardianTitleType;
    }

    @EncodableResource(ReviewType.class)
    private Map<ReviewType, ReviewType> reviewType;
    
    @ModelAttribute("reviewType")
    public Map<ReviewType, ReviewType> getReviewType() {
        return this.reviewType;
    }

    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.全部案件查詢, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }
        Page<Case> page = service.queryAll(queryContext);
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    @GetMapping("view/{id}")
    public String edit(@PathVariable("id") String id, Model model) {
        Case main = this.service.findOne(id);
        Map<String, Object> maps = new HashMap<>();
        List<CaseSubsidyRecord> list = caseSubsidyRecordService.findAll(maps);
        model.addAttribute("list", list);
        model.addAttribute("main", main);
        return VIEW_VIEW;
    }
}
