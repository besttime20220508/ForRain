package com.tist.web.home;

import com.tist.bean.MessageBean;
import com.tist.constant.UrlPattern;
import com.tist.domain.HCCUser;
import com.tist.service.HCCUserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@Controller("com.tist.web.home.HomeController")
@RequestMapping({"/home"})
public class HomeController {

    private static final String BIND_CARD = "/admin/firstBinding";
    private static final String PIN_LOGIN = "/admin/pin-login";
    private static final String NHI_CARD = "/admin/firstNhiing";
    private static final String NHI_LOGIN = "/admin/nhi-login";
    private static final String ITEM_INDEX = "/admin/item";

    @Resource
    private HCCUserService hccUserService;

    @GetMapping(UrlPattern.INDEX)
    public String index() {
        return "redirect:/admin/login";
    }

    @GetMapping("/pincode-login/bind-card/index")
    public String index(HttpServletResponse response) {
        response.setHeader("X-Frame-Options", "SAMEORIGIN");
        response.setHeader("Content-Security-Policy", "frame-ancestors 'self'");
        return BIND_CARD;
    }

    @GetMapping("/pincode-login/pin-login")
    public String pinIndex(HttpServletResponse response) {
        response.setHeader("X-Frame-Options", "SAMEORIGIN");
        response.setHeader("Content-Security-Policy", "frame-ancestors 'self'");
        return PIN_LOGIN;
    }

    /**
     * pinCode綁定
     */
    @PostMapping("/pincode-login/bind-card")
    @ResponseBody
    public MessageBean bindCard(@RequestParam("bindingData") String t) {
        return hccUserService.bindCard(t);
    }

    /**
     * pinCode檢查
     */
    @PostMapping("/pincode-login/checkData")
    @ResponseBody
    public List<HCCUser> checkData(@RequestParam("queryData") String t) {
        return hccUserService.findAll(hccUserService.pinDataToQueryCondition(t));
    }

    /**
     * 健保卡首次綁定頁面
     */
    @GetMapping("/pincode-login/nhi-card/index")
    public String indexNHI(HttpServletResponse response) {
        response.setHeader("X-Frame-Options", "SAMEORIGIN");
        response.setHeader("Content-Security-Policy", "frame-ancestors 'self'");
        return NHI_CARD;
    }

    /**
     * 健保卡登入
     */
    @GetMapping("/pincode-login/nhi-login")
    public String loginNHI(HttpServletResponse response) {
        response.setHeader("X-Frame-Options", "SAMEORIGIN");
        response.setHeader("Content-Security-Policy", "frame-ancestors 'self'");
        return NHI_LOGIN;
    }

    /**
     * nhiCode綁定
     */
    @PostMapping("/pincode-login/nhi-card")
    @ResponseBody
    public MessageBean nhiCard(@RequestParam("bindingData") String t) {
        return hccUserService.nhiCard(t);
    }

    /**
     * pinCode檢查
     */
    @PostMapping("/pincode-login/nhi-checkData")
    @ResponseBody
    public List<HCCUser> checkNhiData(@RequestParam("queryData") String t) {
        return hccUserService.findAll(hccUserService.nhiDataToQueryCondition(t));
    }

    @GetMapping("item")
    public String itemIndex() {
        return ITEM_INDEX;
    }
}
