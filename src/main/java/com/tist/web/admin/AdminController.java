package com.tist.web.admin;

import com.tist.bean.QueryContext;
import com.tist.bean.sso.HeterogeneousSystem;
import com.tist.config.TistAdminConfig;
import com.tist.domain.Department;
import com.tist.domain.Role;
import com.tist.domain.User;
import com.tist.security.SecurityContext;
import com.tist.service.CountryCodeService;
import com.tist.util.CryptUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Controller("adminAdminController")
@RequestMapping({"/admin"})
@Slf4j
public class AdminController {

    private static final String VIEW_INDEX = "/admin/index";
    private static final String VIEW_LOGIN = "/admin/login";
    private static final String REDIRECT_INDEX = "redirect:/admin/index";

    @Resource
    private TistAdminConfig config;

    @RequestMapping({"", "/"})
    public String home() {
        return REDIRECT_INDEX;
    }

    @RequestMapping({"index"})
    public String index(Model model) {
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
