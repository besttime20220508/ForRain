package com.tist.web.home;

import com.tist.bean.MessageBean;
import com.tist.constant.UrlPattern;
import com.tist.domain.HCCUser;
import com.tist.service.HCCUserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.util.Arrays;
import java.util.List;

@Controller("com.tist.web.home.HomeController")
@RequestMapping({"/home"})
public class HomeController {
    // 首頁
    @GetMapping({"", "/", "/index"})
    public String index(Model model) {
        // 傳遞首頁需要的資料
        model.addAttribute("noticeList", java.util.Collections.emptyList());
        model.addAttribute("activityList", java.util.Collections.emptyList());
        return "/home/index"; // 對應 templates/index.ftl
    }

    // 我要查詢頁面
    @GetMapping("/makeup_step01")
    public String makeupStep01(Model model) {
        model.addAttribute("pageTitle", "我要查詢｜育兒津貼加碼補助平台");
        model.addAttribute("captchaCode", "82d7"); // 這裡是測試用識別碼，可以改成動態產生
        return "/home/makeup_step01"; // 對應 templates/makeup_step01.ftl
    }
    // 修改個人資料頁面
    @GetMapping("/revise_step01")
    public String reviseStep01(HttpServletRequest request, Model model) {
        model.addAttribute("pageTitle", "修改個人資料｜育兒津貼加碼補助平台");
        model.addAttribute("captchaCode", "82d7"); // 測試用
        model.addAttribute("contextPath", request.getContextPath());
        
        // 添加案件類型選項
        List<String> caseTypes = Arrays.asList("一般案件", "緊急案件", "特殊案件");
        model.addAttribute("caseTypes", caseTypes);
        model.addAttribute("selectedCaseType", "一般案件"); // 預設選擇
        
        // 添加表單提交的目標路徑
        model.addAttribute("formAction", "/revise_step01/submit");
        
        // 添加其他必要的預設值
        model.addAttribute("IdCardNumber", "");
        model.addAttribute("caseNumber", "");
        model.addAttribute("accountNumber", "");
        model.addAttribute("generatedCode", "XYZ123"); // 預設的識別碼
        
        return "/home/revise_step01";
    }

    // 我要補件頁面
    @GetMapping("/inquire_step01")
    public String inquireStep01(Model model) {  
        model.addAttribute("pageTitle", "我要補件｜育兒津貼加碼補助平台");
        model.addAttribute("captchaCode", "82d7"); // 這裡是測試用識別碼，可以改成動態產生
        return "/home/inquire_step01"; // 對應 templates/inquire_step01.ftl
    }

    @GetMapping("/public-notice")
    public String publicNotice(Model model) {
        model.addAttribute("pageTitle", "公告｜育兒津貼加碼補助平台");
        model.addAttribute("captchaCode", "82d7"); // 這裡是測試用識別碼，可以改成動態產生
        return "/home/public-notice"; // 對應 templates/public-notice.ftl
    }
    @GetMapping("/activity-info")
    public String activityInfo(Model model) {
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
        model.addAttribute("pageTitle", "常見問題｜育兒津貼加碼補助平台");
        return "/home/faq"; // 對應 templates/faq.ftl
    }
    @GetMapping("/link")
    public String link(Model model) {
        model.addAttribute("pageTitle", "連結｜育兒津貼加碼補助平台");
        return "/home/link"; // 對應 templates/link.ftl
    }
}
