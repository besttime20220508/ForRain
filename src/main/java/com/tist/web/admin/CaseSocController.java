package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.Gender;
import com.tist.domain.NewCase;
import com.tist.domain.Case;
import com.tist.domain.CaseSubsidyRecord;
import com.tist.service.CountryCodeService;
import com.tist.service.CaseService;
import com.tist.service.CaseSubsidyRecordService;
import com.tist.util.ControllerUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.domain.enum_package.ReviewType;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.GuardianTitleType;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.NewCaseStatusType;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.OperationAction;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 案件管理(社)
 *
 * @author adair
 */
@Controller("com.tist.web.admin.CaseSocController")
@RequestMapping("/admin/case-soc")
@SessionAttributes("queryContext")
public class CaseSocController extends BaseController {

    private static final String VIEW_INDEX = "/admin/case-soc/index";
    private static final String VIEW_INPUT = "/admin/case-soc/input";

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

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.案件管理, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }
        queryContext.getConditions().put("status", CaseStatusType.第一階段.name());
        
        String isCancel = queryContext.getConditions().containsKey("isCancel") ? queryContext.getConditions().get("isCancel") : "false";
        String keyword = queryContext.getConditions().containsKey("like-name") ? queryContext.getConditions().get("like-name") : "";
        queryContext.getConditions().remove("like-name");
        queryContext.getConditions().put("isCancel", isCancel);
        Map<String, Object> conditions = service.getBaseRepository().convertConditions(queryContext.getConditions());
        conditions.putAll(queryContext.getRawConditions());
        List<Case> list = service.findAll(conditions);
        list = list.stream()
            .filter(x -> 
                Optional.ofNullable(x.getName()).orElse("").contains(keyword) ||
                Optional.ofNullable(x.getName1()).orElse("").contains(keyword) ||
                Optional.ofNullable(x.getName2()).orElse("").contains(keyword) ||
                Optional.ofNullable(x.getIdNumber()).orElse("").contains(keyword) ||
                Optional.ofNullable(x.getIdNumber1()).orElse("").contains(keyword) ||
                Optional.ofNullable(x.getIdNumber2()).orElse("").contains(keyword)).collect(Collectors.toList());
        int pageSize = queryContext.asPageable().getPageSize();
        int start = (int) queryContext.asPageable().getOffset();
        int end = Math.min(start + pageSize, list.size());
        List<Case> subList = start > list.size() ? List.of() : list.subList(start, end);
        Page<Case> page = new PageImpl<>(subList, queryContext.asPageable(), list.size());

        queryContext.getConditions().put("like-name", keyword);
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    /** 編輯頁面 */
    @GetMapping("update/{id}")
    public String edit(@PathVariable("id") String id, Model model) {
        Case main = this.service.findOne(id);
        Map<String, Object> maps = new HashMap<>();
        maps.put("caseData.id", main.getId());
        List<CaseSubsidyRecord> list = caseSubsidyRecordService.findAll(maps);
        model.addAttribute("list", list);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 更新處理 */
    @PostMapping("update")
    public String update(@Validated({ Update.class }) @ModelAttribute("main") Case main,
            BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.案件管理, OperationAction.編輯, "");
            return VIEW_INPUT;
        }
        Case _main = this.service.findOne(main.getId());
        if (_main.getCancelRemark() == null) {
            _main.setCancelRemark("");
        }
        _main.setCancelRemark(main.getCancelRemark());
        _main.setRemark(main.getRemark());
        this.service.update(_main);
        addOperationLog(OperationMenu.案件管理, OperationAction.編輯, "");
        return "redirect:/admin/case-soc/index";
    }

    @PostMapping("cancel")
    @ResponseBody
    @PermissionControl
    public boolean cancel(@Validated({ Update.class }) @ModelAttribute("main") Case main,
            BindingResult result) {
        boolean hasNotErrors = true;
        if (result.hasErrors()) {
            hasNotErrors = false;
        } else {
            Case _main = this.service.findOne(main.getId());
            _main.setIsCancel(true);
            if (_main.getCancelRemark() == null) {
                _main.setCancelRemark("");
            }
            _main.setCancelRemark(_main.getCancelRemark() + "\r\n" + (LocalDate.now().getYear() - 1911) + "年" + (LocalDate.now().getMonthValue()) + "月" + (LocalDate.now().getDayOfMonth()) + "日，" + main.getCancelRemark());
            this.service.update(_main);
        }
        return hasNotErrors;
    }

    @PostMapping("reapply")
    @ResponseBody
    @PermissionControl
    public boolean reapply(@Validated({ Update.class }) @ModelAttribute("main") Case main,
            BindingResult result) {
        boolean hasNotErrors = true;
        if (result.hasErrors()) {
            hasNotErrors = false;
        } else {
            Case _main = this.service.findOne(main.getId());
            _main.setIsCancel(false);
            if (_main.getCancelRemark() == null) {
                _main.setCancelRemark("");
            }
            _main.setCancelRemark(_main.getCancelRemark() + "\r\n" + (LocalDate.now().getYear() - 1911) + "年" + (LocalDate.now().getMonthValue()) + "月" + (LocalDate.now().getDayOfMonth()) + "日，" + main.getCancelRemark());
            this.service.update(_main);
        }
        return hasNotErrors;
    }
}
