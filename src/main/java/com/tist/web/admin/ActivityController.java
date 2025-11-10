package com.tist.web.admin;

import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.Activity;
import com.tist.security.SecurityContext;
import com.tist.service.ActivityService;
import com.tist.util.AuthorityHelper;
import com.tist.util.ControllerUtils;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.domain.enum_package.OperationAction;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author 柯伯昌
 */
@Controller("com.tist.web.admin.ActivityController")
@RequestMapping("/admin/activity")
@SessionAttributes("queryContext")
public class ActivityController extends BaseController {

    private static final String VIEW_INDEX = "/admin/activity/activity-index";
    private static final String VIEW_INPUT = "/admin/activity/activity-input";
    private static final String VIEW_VIEW_ALL = "/admin/activity/activity-view-all";
    private static final String VIEW_VIEW = "/admin/activity/activity-view";

    @Resource
    private ActivityService activityService;

    /** 年度選單 */
    @ModelAttribute("yyyMap")
    public Map<String, String> getYyyMap() {
        Map<String, String> yyyMap = new LinkedHashMap<>();
        int yyyNow = LocalDate.now().getYear() - 1911;
        for (int i = yyyNow; i > 112; i--) {
            yyyMap.put(i + "", i + "");
        }
        return yyyMap;
    }

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.活動列表, OperationAction.查詢, "",
                !queryContext.getConditions().isEmpty());

        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }

        Page<Activity> page = activityService.queryAll(queryContext.getConditions(), queryContext.asPageable());
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    /** 新增頁面 */
    @GetMapping("add")
    public String add(Model model) {
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        Activity main = new Activity();
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 新增儲存 */
    @PostMapping("add")
    public String save(@Validated({ Insert.class }) @ModelAttribute("main") Activity main, BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.活動列表, OperationAction.新增, "");
            return VIEW_INPUT;
        }
        this.activityService.save(main);
        addOperationLog(OperationMenu.活動列表, OperationAction.新增, "");
        return "redirect:/admin/activity/index";
    }

    /** 管理頁面 */
    @GetMapping("manage/{id}")
    @PermissionControl
    public String manage(@PathVariable("id") String id, Model model) {
        Activity main = this.activityService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 編輯頁面 */
    @GetMapping("update/{id}")
    public String edit(@PathVariable("id") String id, Model model) {
        Activity main = this.activityService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 更新處理 */
    @PostMapping("update")
    public String update(@Validated({ Update.class }) @ModelAttribute("main") Activity main, BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.活動列表, OperationAction.編輯, "");
            return VIEW_INPUT;
        }
        this.activityService.update(main);
        addOperationLog(OperationMenu.活動列表, OperationAction.編輯, "");
        return "redirect:/admin/activity/index";
    }

    /** 刪除 */
    @GetMapping("delete/{id}")
    @ResponseBody
    @PermissionControl
    public boolean delete(@PathVariable("id") String id) {
        addOperationLog(OperationMenu.活動列表, OperationAction.刪除, "");
        Activity target = this.activityService.delete(id);
        return target != null;
    }

    /** 全部檢視 */
    @RequestMapping("view-all")
    @PermissionControl
    public String viewAll(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.活動列表, OperationAction.查詢, "",
                !queryContext.getConditions().isEmpty());

        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }

        Page<Activity> page = activityService.queryAll(queryContext.getConditions(), queryContext.asPageable());
        model.addAttribute("page", page);
        return VIEW_VIEW_ALL;
    }

    /** 單筆檢視 */
    @GetMapping("view/{id}")
    @PermissionControl
    public String view(@PathVariable("id") String id, Model model) {
        Activity main = this.activityService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_VIEW;
    }
}
