//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.tist.web.admin;

import com.tist.bean.Credentials;
import com.tist.bean.api.Result;
import com.tist.config.TistAdminConfig;
import com.tist.domain.User;
import com.tist.repository.UserRepository;
import com.tist.service.LocaleMessageService;
import com.tist.service.PasswordConfigService;
import com.tist.service.ResetPasswordService;
import com.tist.service.SecurityUserService;
import com.tist.util.CryptUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

@Controller("com.tist.web.admin.SecurityController")
@RequestMapping({"/security"})
public class SecurityController {
    private static final String VIEW_RESET_PWD = "/security/reset-pwd";
    private static final String VIEW_ACCOUNT_LOCKED = "/security/account-locked";
    private static final String VIEW_CHANGE_PASSWORD = "/security/change-password";
    private static final String VIEW_CHANGE_FORGOT_PASSWORD = "/security/change-forgot-password";
    private static final String REDIRECT_LOGIN = "redirect:../admin/login";
    @Resource
    private SecurityUserService securityUserService;
    @Resource
    private PasswordConfigService passwordConfigService;
    @Resource
    private LocaleMessageService localeMessageService;
    @Resource
    private TistAdminConfig adminConfig;
    @Resource
    private ResetPasswordService resetPassswordService;
    @Resource
    private UserRepository repository;
    @Resource
    private HttpSession session;

    public SecurityController() {
    }

    @GetMapping({"account-locked"})
    public String accountLocked(Model model) {
        return "/security/account-locked";
    }

    @GetMapping({"change-password"})
    public String showChangePassword(@RequestParam(value = "userId", required = false) String userId, Model model) {
        User user = null;

        // 優先從 URL 帶的 userId 查詢
        if (userId != null) {
            user = repository.findByUserId(userId);
        }
        // 次要從 session 中 username 查詢
        else {
            String sessionUserId = (String) session.getAttribute("username");
            if (sessionUserId != null) {
                user = repository.findByUserId(sessionUserId);
            }
        }

        model.addAttribute("user", user);
        model.addAttribute("passwordConfig", this.passwordConfigService.findOne());
        return "/security/change-password";
    }

    @PostMapping({"change-password"})
    public String changePassword(@ModelAttribute("main") Credentials main, HttpSession session, Model model) {
        String username = (String) session.getAttribute("username");
        boolean result = this.securityUserService.changePassword(username, main);
        if (result) {
            session.removeAttribute("username");
            session.removeAttribute("SPRING_SECURITY_LAST_EXCEPTION");
            return "redirect:../admin/login";
        } else {
            model.addAttribute("passwordConfig", this.passwordConfigService.findOne());
            return "/security/change-password";
        }
    }

    @ResponseBody
    @PostMapping({"simple-change-password"})
    public Result simpleChangePassword(@ModelAttribute("main") Credentials main, HttpSession session) {
        String username = (String) session.getAttribute("username");
        Result result = new Result();
        boolean ret = this.securityUserService.changePassword(username.toUpperCase(), main);
        if (ret) {
            result.setCode(0);
            result.setMessage("修改成功，請重新登入系統。");
            session.removeAttribute("username");
            session.removeAttribute("SPRING_SECURITY_LAST_EXCEPTION");
            return result;
        } else {
            result.setCode(1);
            result.setMessage("修改失敗");
            return result;
        }
    }

    @GetMapping({"forgot-password"})
    public String forgotPassword(Model model) {
        User main = new User();
        main.setName("name");
        model.addAttribute("main", main);
        return "/security/reset-pwd";
    }

    @PostMapping({"forgot-password"})
    public String mailForgotPassword(@ModelAttribute("main") @Valid User main, BindingResult result, Model model, @RequestParam("kaptcha") String kaptcha) {
        String viewName = "/security/reset-pwd";
        String ret = this.resetPassswordService.forgotPassword(main, kaptcha);
        model.addAttribute("invalidInput", ret);
        if (result.hasErrors()) {
            viewName = "/security/reset-pwd";
            model.addAttribute("invalidInput", this.localeMessageService.getMessage("admin.login.forgot"));
        } else {
            viewName = "/security/reset-pwd";
            model.addAttribute("invalidInput", ret);
        }

        return viewName;
    }

    @GetMapping({"change-forgot-password"})
    public String changeForgotPassword(Model model, @RequestParam("t") String token) {
        String id;
        try {
            if (this.session.getAttribute("forgot-password") == null) {
                throw new Exception("無效OTP");
            }

            id = CryptUtils.decryptWithSalt(token);
            this.session.removeAttribute("forgot-password");
        } catch (Exception var6) {
            User main = new User();
            main.setName("name");
            model.addAttribute("main", main);
            model.addAttribute("invalidInput", this.localeMessageService.getMessage("admin.login.forgot.expire"));
            return "/security/reset-pwd";
        }

        model.addAttribute("passwordConfig", this.passwordConfigService.findOne());
        model.addAttribute("user", this.repository.getById(id));
        return "/security/change-forgot-password";
    }

    @PostMapping({"change-forgot-password"})
    public String updateForgotPassword(@ModelAttribute("main") Credentials main, @RequestParam("userId") String userId, Model model) {
        boolean result = this.securityUserService.changeForgotPassword(userId, main);
        if (result) {
            return "redirect:../admin/login";
        } else {
            model.addAttribute("passwordConfig", this.passwordConfigService.findOne());
            model.addAttribute("user", this.repository.findByUserId(userId));
            return "/security/change-forgot-password";
        }
    }

    @ModelAttribute("adminConfig")
    public TistAdminConfig getAdminConfig() {
        return this.adminConfig;
    }
}