package com.tist.web.admin;

import com.tist.annotation.PermissionControl;
import com.tist.bean.MessageBean;
import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.HCCUser;
import com.tist.service.HCCUserService;
import com.tist.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Controller("com.tist.web.admin.HCCUserController")
@RequestMapping("/admin/hcc-user")
@Slf4j
public class HCCUserController {

    @Resource
    private HCCUserService hccUserService;

    @Resource
    private UserService userService;

    private static final String VIEW_INDEX = "/admin/hcc-user/hcc-user-index";

    @RequestMapping({UrlPattern.EMPTY, UrlPattern.INDEX})
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {

//        // todo 舊資料使用 操作完記得刪除 ----
//        List<User> users = hccUserService.findAll().stream()
//                .map(HCCUser::getUser)
//                .collect(Collectors.toList());
//        List<User> source = userService.findAll().stream()
//                .filter(u -> u.getRoles().stream()
//                        .anyMatch(r -> "ELDER_WELFARE_SECTION".equals(r.getNo())))
//                .collect(Collectors.toList());
//        List<User> result = source.stream()
//                .filter(u -> !users.contains(u))
//                .collect(Collectors.toList());
//        if (!result.isEmpty()) {
//            for (User u : result) {
//                HCCUser hccUser = new HCCUser();
//                hccUser.setUser(u);
//                hccUserService.save(hccUser);
//            }
//        }
//        // todo ----

        if (null == queryContext) {
            queryContext = new QueryContext();
        }
        Page<HCCUser> page = this.hccUserService.queryAll(queryContext);
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    /**
     * pinCode解綁
     */
    @GetMapping({"unbind-card/{id}"})
    @ResponseBody
    @PermissionControl
    public MessageBean unbindCard(@PathVariable("id") String id) {
        HCCUser hccUser = hccUserService.findOne(id);
        return hccUserService.unBindCard(hccUser);
    }

    /**
     * nhiCode解綁
     */
    @GetMapping({"unNhi-card/{id}"})
    @ResponseBody
    @PermissionControl
    public MessageBean unNhiCard(@PathVariable("id") String id) {
        HCCUser hccUser = hccUserService.findOne(id);
        return hccUserService.unNhiCard(hccUser);
    }
}
