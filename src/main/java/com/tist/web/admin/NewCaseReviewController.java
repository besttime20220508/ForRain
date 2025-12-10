package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.Case;
import com.tist.domain.Gender;
import com.tist.domain.NewCase;
import com.tist.service.CaseService;
import com.tist.service.CountryCodeService;
import com.tist.service.NewCaseService;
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
import com.tist.domain.enum_package.CaseSubType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.GuardianTitleType;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.NewCaseStatusType;
import com.tist.domain.enum_package.OperationAction;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 案件初審
 *
 * @author adair
 */
@Controller("com.tist.web.admin.NewCaseReviewController")
@RequestMapping("/admin/new-case-review")
@SessionAttributes("queryContext")
public class NewCaseReviewController extends BaseController {

    private static final String VIEW_INDEX = "/admin/new-case-review/index";
    private static final String VIEW_INPUT = "/admin/new-case-review/input";

    @Resource
    private NewCaseService service;

    @Resource
    private CaseService caseService;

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

    @EncodableResource(NewCaseStatusType.class)
    private Map<NewCaseStatusType, NewCaseStatusType> newCaseStatusType;
    
    @ModelAttribute("newCaseStatusType")
    public Map<NewCaseStatusType, NewCaseStatusType> getNewCaseStatusType() {
        return this.newCaseStatusType;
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
        addOperationLog(OperationMenu.案件初審, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }
        String keyword = queryContext.getConditions().containsKey("like-name") ? queryContext.getConditions().get("like-name") : "";
        queryContext.getConditions().remove("like-name");
        Map<String, Object> conditions = service.getBaseRepository().convertConditions(queryContext.getConditions());
        conditions.putAll(queryContext.getRawConditions());
        List<NewCase> list = service.findAll(conditions);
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
        List<NewCase> subList = start > list.size() ? List.of() : list.subList(start, end);
        Page<NewCase> page = new PageImpl<>(subList, queryContext.asPageable(), list.size());
        queryContext.getConditions().put("like-name", keyword);
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    /** 編輯頁面 */
    @GetMapping("update/{id}")
    public String edit(@PathVariable("id") String id, Model model) {
        NewCase main = this.service.findOne(id);
        main.setReviewDate(LocalDate.now());
        main.setReviewYyy(main.getYyy());
        main.setReviewMonth(main.getMonth());
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 更新處理 */
    @PostMapping("update")
    public String update(@Validated({ Update.class }) @ModelAttribute("main") NewCase main,
            BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.案件初審, OperationAction.審核, "");
            return VIEW_INPUT;
        }
        NewCase _main = this.service.findOne(main.getId());
        if (main.getReviewType() == ReviewType.核准) {
            _main.setStatus(NewCaseStatusType.完成初審);
        } else if (main.getReviewType() == ReviewType.退件) {
            _main.setStatus(NewCaseStatusType.退件);
        }
        _main.setReviewDate(main.getReviewDate());
        _main.setReviewType(main.getReviewType());
        _main.setReviewYyy(main.getReviewYyy());
        _main.setReviewMonth(main.getReviewMonth());
        _main.setReviewRemark(main.getReviewRemark());
        this.service.update(_main);
        if ((_main.getType() == CaseType.紙本案件 && _main.getSubType() == CaseSubType.一般案件) && _main.getReviewType() == ReviewType.核准) {
            Case data = this.caseService.copyFromNewCase(_main);
            data.setStatus(CaseStatusType.第二階段);
            this.caseService.save(data);
        }
        addOperationLog(OperationMenu.案件初審, OperationAction.審核, "");
        return "redirect:/admin/new-case-review/index";
    }

    @PostMapping("supplementary")
    public String supplementary(@Validated({ Update.class }) @ModelAttribute("main") NewCase main,
            BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.案件初審, OperationAction.補件, "");
            return VIEW_INPUT;
        }
        NewCase _main = this.service.findOne(main.getId());
        _main.setStatus(NewCaseStatusType.補件);
        _main.setReviewRemark(main.getReviewRemark());
        this.service.update(_main);
        addOperationLog(OperationMenu.案件初審, OperationAction.補件, "");
        return "redirect:/admin/new-case-review/index";
    }
}
