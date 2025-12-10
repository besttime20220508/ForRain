package com.tist.web.home;

import com.tist.bean.MessageBean;
import com.tist.domain.HCCUser;
import com.tist.service.HCCUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * @author MingYe
 */
@Controller("com.tist.web.home.HCCUserController")
@RequestMapping("/home/pincode-login")
@Slf4j
public class HCCUserController {

    private static final String BIND_CARD = "/admin/firstBinding";
    private static final String PIN_LOGIN = "/admin/pin-login";

    @Resource
    private HCCUserService hccUserService;

    /**
     *
     */
    @GetMapping("/bind-card/index")
    public String index(HttpServletResponse response) {
        response.setHeader("X-Frame-Options", "SAMEORIGIN");
        response.setHeader("Content-Security-Policy", "frame-ancestors 'self'");
        return BIND_CARD;
    }

    @GetMapping("/pin-login")
    public String pinIndex(HttpServletResponse response) {
        response.setHeader("X-Frame-Options", "SAMEORIGIN");
        response.setHeader("Content-Security-Policy", "frame-ancestors 'self'");
        return PIN_LOGIN;
    }

    /**
     * pinCode綁定
     */
    @PostMapping("/bind-card")
    @ResponseBody
    public MessageBean bindCard(@RequestParam("bindingData") String t) {
        return hccUserService.bindCard(t);
    }

    /**
     * pinCode檢查
     */
    @PostMapping("/checkData")
    @ResponseBody
    public List<HCCUser> checkData(@RequestParam("queryData") String t) {
        return hccUserService.findAll(hccUserService.pinDataToQueryCondition(t));
    }
}
