package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.Gender;
import com.tist.domain.NewCase;
import com.tist.domain.Case;
import com.tist.domain.User;
import com.tist.service.CaseService;
import com.tist.service.CountryCodeService;
import com.tist.service.NewCaseService;
import com.tist.util.ControllerUtils;

import net.sf.jasperreports.engine.json.expression.member.ObjectKeyExpression;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.domain.enum_package.ReviewType;
import com.tist.security.SecurityContext;
import com.tist.domain.enum_package.CaseSubType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.GuardianTitleType;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.NewCaseStatusType;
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
 * 新案管理
 *
 * @author adair
 */
@Controller("com.tist.web.admin.NewCaseController")
@RequestMapping("/admin/new-case")
@SessionAttributes("queryContext")
public class NewCaseController extends BaseController {

    private static final String VIEW_INDEX = "/admin/new-case/index";
    private static final String VIEW_INPUT = "/admin/new-case/input";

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

    @EncodableResource(CaseSubType.class)
    private Map<CaseSubType, CaseSubType> caseSubType;
    
    @ModelAttribute("caseSubType")
    public Map<CaseSubType, CaseSubType> getCaseType() {
        return this.caseSubType;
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
        addOperationLog(OperationMenu.新案管理, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        User user = SecurityContext.getUser();
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }
        queryContext.getConditions().put("user.id", user.getId());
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

    /** 新增頁面 */
    @GetMapping("add")
    public String add(Model model) {
        NewCase main = new NewCase();
        main.setApplyDate(LocalDate.now());
        main.setStatus(NewCaseStatusType.申請);
        LocalDate last = LocalDate.now().minusMonths(1);
        main.setYyy(last.getYear() - 1911);
        main.setMonth(MonthType.getMonthTypeByInt(last.getMonthValue() - 1));
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 新增儲存 */
    @PostMapping("add")
    public String save(@Validated({ Insert.class }) @ModelAttribute("main") NewCase main, BindingResult result) {
        LocalDate last = LocalDate.now().minusMonths(1);
        if (main.getSubType() == CaseSubType.一般案件 && main.getYyy() != (last.getYear() - 1911) && main.getMonth() != MonthType.getMonthTypeByInt(last.getMonthValue() - 1)) {
            result.rejectValue("yyy", "", "一般案件的方法年月只能是上個月");
        }
        if (main.getIdNumber().equals(main.getIdNumber1()) || main.getIdNumber().equals(main.getIdNumber2())) {
            result.rejectValue("idNumber", "", "幼兒身分證不得與監護人身分證重複");
        }
        User user = SecurityContext.getUser();
        List<NewCase> list = service.findAll();
        boolean exists = list.stream()
            .anyMatch(x -> x.getIdNumber().equals(main.getIdNumber()) && x.getStatus() != NewCaseStatusType.退件);
        if (exists) {
            result.rejectValue("idNumber", "", "新案幼兒身分證不得重複");
        }
        List<Case> caseList = caseService.findAll();
        exists = caseList.stream()
            .anyMatch(x -> x.getIdNumber().equals(main.getIdNumber()));
        if (exists) {
            result.rejectValue("idNumber", "", "案件幼兒身分證不得重複");
        }
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.新案管理, OperationAction.新增, "");
            return VIEW_INPUT;
        }
        main.setType(CaseType.紙本案件);
        main.setUser(user);
        main.setStatus(NewCaseStatusType.申請);
        // Long maxNumber = list.stream()
        //     .mapToLong(NewCase::getNumber)
        //     .max()
        //     .orElse(0L);
        // Long number = ((main.getApplyDate().getYear() - 1911) * 10000000L) + (main.getApplyDate().getMonthValue() * 100000) + (main.getApplyDate().getDayOfMonth() * 1000);
        // if (maxNumber - number > 0) {
        //     main.setNumber(number + (maxNumber % 1000) + 1);
        // } else {
        //     main.setNumber(number + 1);
        // }
        this.service.save(main);
        addOperationLog(OperationMenu.新案管理, OperationAction.新增, "");
        return "redirect:/admin/new-case/index";
    }

    /** 編輯頁面 */
    @GetMapping("update/{id}")
    public String edit(@PathVariable("id") String id, Model model) {
        NewCase main = this.service.findOne(id);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 更新處理 */
    @PostMapping("update")
    public String update(@Validated({ Update.class }) @ModelAttribute("main") NewCase main,
            BindingResult result) {
        User user = SecurityContext.getUser();
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.新案管理, OperationAction.編輯, "");
            return VIEW_INPUT;
        }
        main.setType(CaseType.紙本案件);
        main.setUser(user);
        main.setStatus(NewCaseStatusType.申請);
        this.service.update(main);
        addOperationLog(OperationMenu.新案管理, OperationAction.編輯, "");
        return "redirect:/admin/new-case/index";
    }

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("daleteAll")
    public String daleteAll() {
        jdbcTemplate.execute("DELETE FROM public.tist_case_subsidy_record");
        jdbcTemplate.execute("DELETE FROM public.tist_case_subsidy");
        jdbcTemplate.execute("DELETE FROM public.tist_case");
        jdbcTemplate.execute("DELETE FROM public.tist_new_case");
        jdbcTemplate.execute("DELETE FROM public.tist_import_case_edu");
        jdbcTemplate.execute("DELETE FROM public.tist_import_case_soc");
        jdbcTemplate.execute("DELETE FROM public.tist_import_apply_case_soc");
        jdbcTemplate.execute("DELETE FROM public.tist_import_supplement_case_soc");
        jdbcTemplate.execute("DELETE FROM public.tist_import_guardian_edu");
        jdbcTemplate.execute("DELETE FROM public.tist_import_household_registration_edu");
        jdbcTemplate.execute("DELETE FROM public.tist_import_household_registration_soc");
        jdbcTemplate.execute("DELETE FROM public.tist_import_log");
        jdbcTemplate.execute("DELETE FROM public.tist_import_comparison");
        return "redirect:/admin/index";
    }
}
