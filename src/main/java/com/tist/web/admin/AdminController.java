package com.tist.web.admin;

import com.tist.bean.QueryContext;
import com.tist.bean.sso.HeterogeneousSystem;
import com.tist.config.TistAdminConfig;
import com.tist.domain.Announcement;
import com.tist.domain.CaseSubsidyRecord;
import com.tist.domain.Department;
import com.tist.domain.ImportComparison;
import com.tist.domain.NewCase;
import com.tist.domain.Role;
import com.tist.domain.User;
import com.tist.domain.enum_package.AnnouncementType;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.CaseSubType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.NewCaseStatusType;
import com.tist.security.SecurityContext;
import com.tist.service.AnnouncementService;
import com.tist.service.CaseService;
import com.tist.service.CaseSubsidyRecordService;
import com.tist.service.CaseSubsidyService;
import com.tist.service.CountryCodeService;
import com.tist.service.ImportComparisonService;
import com.tist.service.NewCaseService;
import com.tist.util.CryptUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Controller("adminAdminController")
@RequestMapping({"/admin"})
@Slf4j
public class AdminController {

    private static final String VIEW_INDEX = "/admin/index";
    private static final String VIEW_LOGIN = "/admin/login";
    private static final String REDIRECT_INDEX = "redirect:/admin/index";

    @Resource
    private TistAdminConfig config;

    @Resource
    private AnnouncementService announcementService;

    @Resource
    private NewCaseService newCaseService;

    @Resource
    private CaseService caseService;

    @Resource
    private CaseSubsidyService caseSubsidyService;

    @Resource
    private CaseSubsidyRecordService caseSubsidyRecordService;

    @Resource
    private ImportComparisonService importComparisonService;

    @RequestMapping({"", "/"})
    public String home() {
        return REDIRECT_INDEX;
    }

    @RequestMapping({"index"})
    public String index(Model model) {
        LocalDate last = LocalDate.now().minusMonths(1);
        int yyy = (last.getYear() - 1911);
        MonthType month = MonthType.getMonthTypeByInt(last.getMonthValue() - 1);
        importComparisonService.initData(yyy, month);
        Map<String, Object> conditions = new HashMap<>();
        conditions.put("yyy", yyy);
        conditions.put("month", month);
        List<ImportComparison> importComparisonList = importComparisonService.findAll(conditions);
        model.addAttribute("yyy", yyy);
        model.addAttribute("month", month);
        // List<ImportComparison> _importComparisonList = importComparisonList.stream().sorted().collect(Collectors.toList());
        model.addAttribute("importComparisonList", importComparisonList);

        LocalDate today = LocalDate.now();
        conditions = new HashMap<>();
        conditions.put("adminType", true);
        conditions.put("after-effectiveEndDate", today);
        conditions.put("before-date", today);
        List<Announcement> announcementList = announcementService.findAll(conditions);
        model.addAttribute("announcementList", announcementList);
        
        conditions = new HashMap<>();
        conditions.put("subsidyYyy", yyy);
        conditions.put("subsidyMonth", month);
        conditions.put("status", CaseStatusType.第一階段);
        List<CaseSubsidyRecord> _list = caseSubsidyRecordService.findAll(conditions);
        long people = _list.stream()
                .map(CaseSubsidyRecord::getIdNumber)
                .filter(id -> StringUtils.isBlank(id))
                .distinct()
                .count();
        long peopleTime = _list.size();
        long amount = _list.stream()
                .map(CaseSubsidyRecord::getAmount)
                .filter(Objects::nonNull)
                .mapToLong(Long::longValue)
                .sum();
        model.addAttribute("people", people);
        model.addAttribute("peopleTime", peopleTime);
        model.addAttribute("amount", amount);
        
        conditions = new HashMap<>();
        conditions.put("subsidyYyy", yyy);
        conditions.put("subsidyMonth", month);
        conditions.put("status", CaseStatusType.第二階段);
        List<CaseSubsidyRecord> _list1 = caseSubsidyRecordService.findAll(conditions);
        Long peopleEdu = _list1.stream()
                .map(CaseSubsidyRecord::getIdNumber)
                .filter(id -> StringUtils.isBlank(id))
                .distinct()
                .count();
        Long peopleTimeEdu = (long)_list1.size();
        Long amountEdu = _list1.stream()
                .map(CaseSubsidyRecord::getAmount)
                .filter(Objects::nonNull)
                .mapToLong(Long::longValue)
                .sum();
        model.addAttribute("peopleEdu", peopleEdu);
        model.addAttribute("peopleTimeEdu", peopleTimeEdu);
        model.addAttribute("amountEdu", amountEdu);

        
        conditions = new HashMap<>();
        conditions.put("status", NewCaseStatusType.申請);
        List<NewCase> _newCaseList = newCaseService.findAll(conditions);

        Long reviewCount = _newCaseList.stream()
                .filter(x -> x.getSubType() == CaseSubType.一般案件 && x.getType() != CaseType.中央案件)
                .distinct()
                .count();
                
        conditions = new HashMap<>();
        conditions.put("status", NewCaseStatusType.完成初審);
        _newCaseList = newCaseService.findAll(conditions);
        Long reviewFinalCount = _newCaseList.stream()
                .filter(x -> x.getSubType() != CaseSubType.一般案件 && x.getType() != CaseType.中央案件)
                .distinct()
                .count();

        model.addAttribute("reviewCount", reviewCount);
        model.addAttribute("reviewFinalCount", reviewFinalCount);
        
        User user = SecurityContext.getUser();
        Role role = null;
        if (!user.getRoles().isEmpty()) {
            role = user.getRoles().iterator().next();
            model.addAttribute("role", role.getNo());
        }

        return VIEW_INDEX;
    }

    @RequestMapping({"login"})
    public String login() {
        return VIEW_LOGIN;
    }

    @RequestMapping({"sso/{key}"})
    public String sso(@PathVariable("key") String key) throws UnsupportedEncodingException {
        String viewName = "redirect:";
        Optional<String> url = this.config.getHeterogeneousSystems().stream()
                .filter((system) -> StringUtils.equals(key, system.getId()))
                .map(HeterogeneousSystem::getUrl).findFirst();
        if (url.isPresent()) {
            String encodedKey = URLEncoder.encode(CryptUtils.encryptWithSalt(SecurityContext.getUserId()), "UTF-8");
            viewName = viewName + String.format(url.get(), encodedKey);
        } else {
            viewName = viewName + "../index";
        }

        return viewName;
    }

    @GetMapping({"ccs"})
    public String ccs(Model model) {
        StringBuilder url = new StringBuilder();
        User user = SecurityContext.getUser();
        url.append("https://eip.tist.com.tw/jsp/cm/cm2/cm2010_add.jsp");
        url.append(String.format("?sys_id=%s", this.config.getSystemId()));
        url.append(String.format("&userName=%s", this.base64UrlEncode(user.getName())));
        url.append(String.format("&deptName=%s", this.base64UrlEncode(user.getDepartment().getName())));
        url.append(String.format("&userId=%s", this.base64UrlEncode(user.getUserId())));
        url.append(String.format("&serIp=%s", this.base64UrlEncode("")));
        url.append(String.format("&proj_name=%s", this.urlEncode(this.config.getSystemName())));
        url.append(String.format("&email=%s", this.urlEncode(user.getEmail())));
        model.addAttribute("url", url.toString());
        return "redirect:" + url;
    }

    @GetMapping({"faq"})
    public String faq() {
        String url = "https://eip.tist.com.tw/jsp/cm/cm1/cm1040_list.jsp" + String.format("?sys_id=%s", this.config.getSystemId());
        return "redirect:" + url;
    }

    private String base64UrlEncode(String input) {
        String result;
        result = this.urlEncode(Base64.getEncoder().encodeToString(input.getBytes(StandardCharsets.UTF_8)));
        return result;
    }

    private String urlEncode(String input) {
        String result = "";

        try {
            result = URLEncoder.encode(input, "UTF-8");
        } catch (UnsupportedEncodingException var4) {
            log.debug(var4.getLocalizedMessage(), var4);
        }

        return result;
    }
}
