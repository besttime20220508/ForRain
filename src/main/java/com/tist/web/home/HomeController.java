package com.tist.web.home;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.PermissionControl;
import com.tist.bean.MessageBean;
import com.tist.bean.Notification;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.config.TistAdminConfig;
import com.tist.constant.UrlPattern;
import com.tist.domain.Activity;
import com.tist.domain.Announcement;
import com.tist.domain.Case;
import com.tist.domain.CountryCode;
import com.tist.domain.DepartmentType;
import com.tist.domain.FileAttach;
import com.tist.domain.FileUpload;
import com.tist.domain.Gender;
import com.tist.domain.HCCUser;
import com.tist.domain.NewCase;
import com.tist.domain.QuestionsAnswers;
import com.tist.domain.Role;
import com.tist.domain.User;
import com.tist.domain.enum_package.AnnouncementType;
import com.tist.domain.enum_package.CaseSubType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.GuardianTitleType;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.NewCaseStatusType;
import com.tist.domain.enum_package.OperationAction;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.domain.enum_package.ReviewType;
import com.tist.security.SecurityContext;
import com.tist.security.authentication.CaptchaException;
import com.tist.service.ActivityService;
import com.tist.service.AnnouncementService;
import com.tist.service.CaseService;
import com.tist.service.CountryCodeService;
import com.tist.service.FileAttachService;
import com.tist.service.FileUploadService;
import com.tist.service.HCCUserService;
import com.tist.service.LocaleMessageService;
import com.tist.service.NewCaseService;
import com.tist.service.NotificationService;
import com.tist.service.QuestionsAnswersService;
import com.tist.service.RoleService;
import com.tist.service.UserService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

@Controller("com.tist.web.home.HomeController")
@RequestMapping({ "/home" })
@SessionAttributes("newCase")
public class HomeController {
    @Value("${city-code.hsinchu-city}")
    protected String hsinchuCityCode;

    @Resource
    private NewCaseService service;

    @Resource
    private CaseService caseService;

    @Resource
    private ActivityService activityService;

    @Resource
    private AnnouncementService announcementService;

    @Resource
    protected CountryCodeService codeService;

    @Resource
    private QuestionsAnswersService questionsAnswersService;

    @Resource
    private FileUploadService fileUploadService;

    @Resource
    private FileAttachService fileService;
    
    @Resource
    private NotificationService notificationService;
    
    @Resource
    private UserService userService;
    
    @Resource
    private RoleService roleService;

    @Resource
    private HttpSession session;
    
    @Resource
    private LocaleMessageService localeMessageService;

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

    @ModelAttribute("newCase")
    public NewCase initNewCase() {
        return new NewCase();
    }

    @GetMapping({"attach/{id}"})
    public ResponseEntity<byte[]> attach(@PathVariable("id") String id) {
        try {
            FileAttach main = fileService.findOne(id);
            java.io.File file = fileService.convertToFile(main);
            if (!file.exists()) {
                throw new IOException("檔案不存在");
            }
            
            try (FileInputStream fis = new FileInputStream(file)) {
                byte[] fileBytes = new byte[(int) file.length()];
                int bytesRead = fis.read(fileBytes);
                if (bytesRead != fileBytes.length) {
                    throw new IOException("無法讀取檔案");
                }

                String encodedFileName = URLEncoder.encode(main.getPath(), StandardCharsets.UTF_8.toString());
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

    // 首頁
    @GetMapping({ "", "/", "/index" })
    public String index(Model model) {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        QueryContext queryContext = new QueryContext();
        queryContext.getSorts().put("date", "desc");
        queryContext.getConditions().put("before-date", today.format(formatter));
        queryContext.getConditions().put("after-effectiveEndDate", today.format(formatter));
        queryContext.setSize(3);
        // 傳遞首頁需要的資料
        Page<Activity> activityList = activityService.queryAll(queryContext.getConditions(), queryContext.asPageable());
        
        Map<String, Object> conditionMap = new HashMap<>();
        conditionMap.put("before-date", today);
        conditionMap.put("after-effectiveEndDate", today);
        conditionMap.put("homeType", true);
        Page<Announcement> noticeList = announcementService.getBaseRepository().findAll(conditionMap, queryContext.asPageable());

        model.addAttribute("noticeList", noticeList.getContent());
        model.addAttribute("activityList", activityList.getContent());

        return "/home/index"; // 對應 templates/index.ftl
    }

    // 我要查詢頁面
    @GetMapping("/makeup_step01")
    public String makeupStep01(Model model) {
        NewCase main = new NewCase();
        model.addAttribute("main", main);
        model.addAttribute("pageTitle", "我要查詢｜育兒津貼加碼補助平台");
        model.addAttribute("captchaCode", "82d7"); // 這裡是測試用識別碼，可以改成動態產生
        return "/home/makeup_step01"; // 對應 templates/makeup_step01.ftl
    }

    @RequestMapping("/makeup_step02")
    public String makeup_step02(@ModelAttribute("main") NewCase main, Model model, @RequestParam("kaptcha") String kaptcha) {
        if (!kaptcha.equals(session.getAttribute("kaptcha.code").toString())) {
            return "/home/makeup_step01";
        }
        Map<String, Object> maps = new HashMap<>();
        maps.put("idNumber", main.getIdNumber());
        maps.put("number", main.getNumber());
        List<NewCase> list = service.findAll(maps);
        String label = "查無此案件！";
        if (list.size() > 0) {
            NewCase _main = list.get(0);
            switch (_main.getStatus()) {
                case 申請:
                    label = "本案件尚未進行審核！";
                    break;
                case 完成初審:
                    label = "本案件已完成初審！";
                    break;
                case 完成審核:
                    label = "本案件已完成複審！";
                    break;
                case 退件:
                    label = "本案件已退件！";
                    break;
                case 補件:
                    label = "本案件需進行補件！";
                    break;
                default:
                    break;
            }
        }
        model.addAttribute("number", main.getNumber());
        model.addAttribute("label", label);
        model.addAttribute("pageTitle", "我要查詢｜育兒津貼加碼補助平台");
        return "/home/makeup_step02";
    }

    // 修改個人資料頁面
    @GetMapping("/revise_step01")
    public String reviseStep01(Model model) {
        NewCase main = new NewCase();
        model.addAttribute("main", main);
        model.addAttribute("pageTitle", "修改個人資料頁面｜育兒津貼加碼補助平台");
        model.addAttribute("captchaCode", "82d7"); // 這裡是測試用識別碼，可以改成動態產生
        return "/home/revise_step01";
    }

    @RequestMapping("/revise_step02")
    public String revise_step02(@ModelAttribute("main") NewCase newCase, Model model, @RequestParam("kaptcha") String kaptcha) {
        if (!kaptcha.equals(session.getAttribute("kaptcha.code").toString())) {
            model.addAttribute("message", "識別碼錯誤");
            return "/home/revise_step01";
        }
        Map<String, Object> maps = new HashMap<>();
        maps.put("idNumber", newCase.getIdNumber());
        maps.put("number", newCase.getNumber());
        List<NewCase> list = service.findAll(maps);
        NewCase main = new NewCase();
        if (list.size() > 0) {
            main = list.get(0);
        } else {
            model.addAttribute("message", "查無此案件");
            return "/home/revise_step01";
        }
        model.addAttribute("main", main);
        model.addAttribute("pageTitle", "修改個人資料頁面｜育兒津貼加碼補助平台");
        return "/home/revise_step02";
    }

    @PostMapping("/revise_step03")
    public String revise_step03(@ModelAttribute("main") NewCase main, Model model) {
        NewCase _main = service.findOne(main.getId());
        _main.setContactCity1(main.getContactCity1());
        _main.setContactTown1(main.getContactTown1());
        _main.setContactVillage1(main.getContactVillage1());
        _main.setContactLin1(main.getContactLin1());
        _main.setContactAddress1(main.getContactAddress1());
        _main.setPhone1(main.getPhone1());
        _main.setEmail1(main.getEmail1());
        _main.setTitle1(main.getTitle1());
        this.service.save(_main);

        Case _case = caseService.getBaseRepository().findOneByNumber(_main.getNumber()).orElse(null);
        if (_case != null) {
            _case.setContactCity1(main.getContactCity1());
            _case.setContactTown1(main.getContactTown1());
            _case.setContactVillage1(main.getContactVillage1());
            _case.setContactLin1(main.getContactLin1());
            _case.setContactAddress1(main.getContactAddress1());
            _case.setPhone1(main.getPhone1());
            _case.setEmail1(main.getEmail1());
            _case.setTitle1(main.getTitle1());
            this.caseService.save(_case);
        }

        model.addAttribute("main", _main);
        model.addAttribute("number", _main.getNumber());
        model.addAttribute("pageTitle", "修改個人資料頁面");
        model.addAttribute("message", "修改成功");
        return "/home/message";
    }

    // 我要補件頁面
    @GetMapping("/inquire_step01")
    public String inquireStep01(Model model) {
        model.addAttribute("pageTitle", "我要補件｜育兒津貼加碼補助平台");
        model.addAttribute("captchaCode", "82d7"); // 這裡是測試用識別碼，可以改成動態產生
        return "/home/inquire_step01"; // 對應 templates/inquire_step01.ftl
    }

    @RequestMapping("/inquire_step02")
    public String inquire_step02(@ModelAttribute("main") NewCase newCase, Model model, @RequestParam("kaptcha") String kaptcha) {
        if (!kaptcha.equals(session.getAttribute("kaptcha.code").toString())) {
            model.addAttribute("message", "識別碼錯誤");
            return "/home/inquire_step01";
        }
        Map<String, Object> maps = new HashMap<>();
        maps.put("idNumber", newCase.getIdNumber());
        maps.put("number", newCase.getNumber());
        List<NewCase> list = service.findAll(maps);
        NewCase main = new NewCase();
        if (list.size() > 0) {
            main = list.get(0);
        } else {
            model.addAttribute("message", "查無此案件");
            return "/home/inquire_step01";
        }
        if (main.getStatus() != NewCaseStatusType.補件) {
            model.addAttribute("number", main.getNumber());
            model.addAttribute("pageTitle", "我要補件");
            model.addAttribute("message", "此案件現階段無需補件");
            return "/home/inquire_step01";
        }

        model.addAttribute("main", main);
        model.addAttribute("pageTitle", "我要補件｜育兒津貼加碼補助平台");
        return "/home/inquire_step02";
    }

    @PostMapping("/inquire_step03")
    public String inquire_step03(@ModelAttribute("main") NewCase main, Model model) {
        NewCase _main = service.findOne(main.getId());
        _main.setGuardian1IdCardBack(main.getGuardian1IdCardBack());
        _main.setGuardian1IdCardFront(main.getGuardian1IdCardFront());
        _main.setPassbookCover(main.getPassbookCover());
        _main.setHouseholdRegister(main.getHouseholdRegister());
        this.service.save(_main);
        model.addAttribute("number", _main.getNumber());
        model.addAttribute("pageTitle", "我要補件");
        model.addAttribute("message", "補件成功");
        return "/home/message";
    }

    @GetMapping("/public-notice")
    public String publicNotice(Model model) {
        QueryContext queryContext = new QueryContext();
        queryContext.getSorts().put("date", "desc");
        queryContext.setSize(10);
        LocalDate today = LocalDate.now();
        Map<String, Object> conditionMap = new HashMap<>();
        conditionMap.put("before-date", today);
        conditionMap.put("after-effectiveEndDate", today);
        conditionMap.put("homeType", true);
        Page<Announcement> noticeList = announcementService.getBaseRepository().findAll(conditionMap, queryContext.asPageable());

        model.addAttribute("noticeList", noticeList.getContent());
        model.addAttribute("pageTitle", "公告｜育兒津貼加碼補助平台");
        model.addAttribute("captchaCode", "82d7"); // 這裡是測試用識別碼，可以改成動態產生
        return "/home/public-notice"; // 對應 templates/public-notice.ftl
    }

    @GetMapping("/activity-info")
    public String activityInfo(Model model) {
        QueryContext queryContext = new QueryContext();
        queryContext.getSorts().put("date", "desc");
        queryContext.setSize(10);
        LocalDate today = LocalDate.now();
        Map<String, Object> conditionMap = new HashMap<>();
        conditionMap.put("before-date", today);
        conditionMap.put("after-effectiveEndDate", today);
        Page<Activity> activityList = activityService.getBaseRepository().findAll(conditionMap, queryContext.asPageable());

        model.addAttribute("activityList", activityList.getContent());
        model.addAttribute("pageTitle", "活動資訊｜育兒津貼加碼補助平台");
        model.addAttribute("captchaCode", "82d7"); // 這裡是測試用識別碼，可以改成動態產生
        return "/home/activity-info"; // 對應 templates/activity-info.ftl
    }

    @GetMapping("/sitemap")
    public String sitemap(Model model) {
        model.addAttribute("pageTitle", "網站地圖｜育兒津貼加碼補助平台");
        return "/home/sitemap"; // 對應 templates/sitemap.ftl
    }

    @GetMapping("/faq")
    public String faq(Model model) {
        List<QuestionsAnswers> faqList = questionsAnswersService.findAll();
        model.addAttribute("faqList", faqList);
        model.addAttribute("pageTitle", "問答集｜育兒津貼加碼補助平台");
        return "/home/faq"; // 對應 templates/faq.ftl
    }

    @GetMapping("/link")
    public String link(Model model) {
        List<FileUpload> fileList = fileUploadService.findAll();
        model.addAttribute("list", fileList);
        model.addAttribute("pageTitle", "檔案下載｜育兒津貼加碼補助平台");
        return "/home/link"; // 對應 templates/link.ftl
    }

    @RequestMapping("/apply_step")
    public String step(@ModelAttribute("newCase") NewCase newCase, Model model) {
        newCase = new NewCase();
        model.addAttribute("newCase", newCase);
        model.addAttribute("step", 1);
        return "/home/apply_step01";
    }

    // Step 01
    @RequestMapping("/apply_step01")
    public String step01(@ModelAttribute("newCase") NewCase newCase, Model model) {
        model.addAttribute("step", 1);
        return "/home/apply_step01";
    }

    // Step02
    @RequestMapping("/apply_step02")
    public String step02(@ModelAttribute("newCase") NewCase newCase, Model model) {
        CountryCode hsinchuCity = this.codeService.findByCode(hsinchuCityCode);
        newCase.setRegistrationCity(hsinchuCity);
        newCase.setRegistrationCity1(hsinchuCity);
        model.addAttribute("step", 2);
        return "/home/apply_step02";
    }

    // Step03
    @RequestMapping("/apply_step03")
    public String step03(@ModelAttribute("newCase") NewCase newCase, Model model) {
        List<NewCase> list = service.findAll();
        boolean exists = list.stream()
            .anyMatch(x -> x.getIdNumber().equals(newCase.getIdNumber()) && x.getStatus() != NewCaseStatusType.退件);
        if (exists) {
            model.addAttribute("message", "新案幼兒身分證不得重複");
            return "/home/apply_step02";
        }
        List<Case> caseList = caseService.findAll();
        exists = caseList.stream()
            .anyMatch(x -> x.getIdNumber().equals(newCase.getIdNumber()));
        if (exists) {
            model.addAttribute("message", "案件幼兒身分證不得重複");
            return "/home/apply_step02";
        }
        model.addAttribute("step", 3);
        return "/home/apply_step03";
    }

    // Step04
    @RequestMapping("/apply_step04")
    public String step04(@ModelAttribute("newCase") NewCase newCase, Model model) {
        if (newCase.getIdNumber().equals(newCase.getIdNumber1())) {
            model.addAttribute("message", "幼兒身分證不得與監護人身分證重複");
            return "/home/apply_step03";
        }
        model.addAttribute("step", 4);
        return "/home/apply_step04";
    }

    // Step05
    @RequestMapping("/apply_step05")
    public String step05(@ModelAttribute("newCase") NewCase newCase, Model model) {
        if (Objects.nonNull(newCase.getGuardian1IdCardFront()) && 
            newCase.getGuardian1IdCardFront().isDeleted() && 
            Objects.equals(newCase.getGuardian1IdCardFront().getFile().getOriginalFilename(), "")) {
            newCase.setGuardian1IdCardFront(null);
        } else {
            newCase.setGuardian1IdCardFront(fileService.update(newCase.getGuardian1IdCardFront()));
        }

        if (Objects.nonNull(newCase.getGuardian1IdCardBack()) && 
            newCase.getGuardian1IdCardBack().isDeleted() && 
            Objects.equals(newCase.getGuardian1IdCardBack().getFile().getOriginalFilename(), "")) {
            newCase.setGuardian1IdCardBack(null);
        } else {
            newCase.setGuardian1IdCardBack(fileService.update(newCase.getGuardian1IdCardBack()));
        }
        
        if (Objects.nonNull(newCase.getPassbookCover()) && 
            newCase.getPassbookCover().isDeleted() && 
            Objects.equals(newCase.getPassbookCover().getFile().getOriginalFilename(), "")) {
            newCase.setPassbookCover(null);
        } else {
            newCase.setPassbookCover(fileService.update(newCase.getPassbookCover()));
        }

        if (Objects.nonNull(newCase.getHouseholdRegister()) && 
            newCase.getHouseholdRegister().isDeleted() && 
            Objects.equals(newCase.getHouseholdRegister().getFile().getOriginalFilename(), "")) {
            newCase.setHouseholdRegister(null);
        } else {
            newCase.setHouseholdRegister(fileService.update(newCase.getHouseholdRegister()));
        }
        model.addAttribute("step", 5);
        return "/home/apply_step05";
    }

    // Step06
    @RequestMapping("/apply_step06")
    public String step06(@ModelAttribute("newCase") NewCase newCase, Model model) {
        newCase.setRegistrationCity(this.codeService.findOne(newCase.getRegistrationCity().getId()));
        newCase.setRegistrationTown(this.codeService.findOne(newCase.getRegistrationTown().getId()));
        newCase.setRegistrationVillage(this.codeService.findOne(newCase.getRegistrationVillage().getId()));
        newCase.setContactCity(this.codeService.findOne(newCase.getContactCity().getId()));
        newCase.setContactTown(this.codeService.findOne(newCase.getContactTown().getId()));
        newCase.setContactVillage(this.codeService.findOne(newCase.getContactVillage().getId()));
        model.addAttribute("step", 6);
        return "/home/apply_step06";
    }

    // Step07
    @RequestMapping("/apply_step07")
    public String step07(@ModelAttribute("newCase") NewCase newCase, Model model, @RequestParam("kaptcha") String kaptcha) {
        if (!kaptcha.equals(session.getAttribute("kaptcha.code").toString())) {
            return "/home/apply_step06";
        }
        List<NewCase> list = service.findAll();
        newCase.setApplyDate(LocalDate.now());
        newCase.setStatus(NewCaseStatusType.申請);
        newCase.setYyy(LocalDate.now().getYear() - 1911);
        newCase.setMonth(MonthType.getMonthTypeByInt(LocalDate.now().getMonthValue() - 1));
        newCase.setType(CaseType.線上申請);
        newCase.setSubType(CaseSubType.檔案上傳);
        newCase.setStatus(NewCaseStatusType.申請);
        Long maxNumber = list.stream()
            .filter(Objects::nonNull)
            .map(NewCase::getNumber)
            .filter(Objects::nonNull)
            .mapToLong(Long::longValue)
            .max()
            .orElse(0L);
        Long number = ((newCase.getApplyDate().getYear() - 1911) * 10000000L) + (newCase.getApplyDate().getMonthValue() * 100000) + (newCase.getApplyDate().getDayOfMonth() * 1000);
        if (maxNumber - number > 0) {
            newCase.setNumber(number + (maxNumber % 1000) + 1);
        } else {
            newCase.setNumber(number + 1);
        }
        newCase = this.service.save(newCase);
        sendEmail(newCase);

        model.addAttribute("step", 7);
        return "/home/apply_step07";
    }

    @GetMapping("/revise_apply_form")
    public String revise_apply_form(Model model) {
        model.addAttribute("pageTitle", "申辦填寫（修改）");
        return "/home/revise_apply_form";
    }
    
    private void sendEmail(NewCase newCase) {
        if (Objects.isNull(newCase)) {
            throw new IllegalArgumentException("無法發送通知。");
        }

        Map<String, Object> maps = new HashMap<>();
        maps.put("no", "OFFICE_EDU");
        List<Role> roles = roleService.findAll(maps);
        
        List<User> users = userService.findAll();
        users = users.stream()
            .filter(x -> x.getRoles().contains(roles.iterator().next()))
            .collect(Collectors.toList());

        for (User user : users) {
            try { 
                if (!user.getEmail().isEmpty()) {
                    Notification notification = new Notification();
                    notification.setSubject("新竹市政府社會局育兒津貼加碼補助平台-申請通知");
                    notification.setToEmail(user.getEmail());
                    notification.setToName(user.getName());
                    notification.setTemplate("child-subsidy/email/new-case.ftl");
                    notification.getModel().put("newCase", newCase);
                    notification.getModel().put("name", user.getName());

                    notificationService.sendMail(notification);
                }   
            } catch (Exception e) {
            }
        }
        Notification notification1 = new Notification();
        notification1.setSubject("新竹市政府社會局育兒津貼加碼補助平台-申請通知");
        notification1.setToEmail(newCase.getEmail1());
        notification1.setToName(newCase.getName1());
        notification1.setTemplate("child-subsidy/email/new-case.ftl");
        notification1.getModel().put("newCase", newCase);
        notification1.getModel().put("name", newCase.getName1());

        notificationService.sendMail(notification1);
    }

    /**
     * 縣市預設三階下拉
     */
    @PostMapping({"queryHsinchuCity"})
    @ResponseBody
    public List<CountryCode> queryHsinchuCity(@RequestParam(value = "parentId", required = false) String parentId) {
        if (Objects.isNull(parentId)) {
            return Collections.singletonList(this.codeService.findByCode(hsinchuCityCode));
        }
        return this.codeService.findByParentIdOrderBySort(parentId);
    }
}
