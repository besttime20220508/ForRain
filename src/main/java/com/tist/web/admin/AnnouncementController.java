package com.tist.web.admin;

import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.Announcement;
import com.tist.domain.enum_package.AnnouncementType;
import com.tist.security.SecurityContext;
import com.tist.service.AnnouncementService;
import com.tist.util.AuthorityHelper;
import com.tist.util.ControllerUtils;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.domain.enum_package.OperationAction;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 公告列表
 *
 * @author 柯伯昌
 */
@Controller("com.tist.web.admin.AnnouncementController")
@RequestMapping("/admin/announcement")
@SessionAttributes("queryContext")
public class AnnouncementController extends BaseController {

    private static final String VIEW_INDEX = "/admin/announcement/announcement-index";
    private static final String VIEW_INPUT = "/admin/announcement/announcement-input";
    private static final String VIEW_VIEW_ALL = "/admin/announcement/announcement-view-all";
    private static final String VIEW_VIEW = "/admin/announcement/announcement-view";

    @Resource
    private AnnouncementService announcementService;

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

    /** 公告類型 */
    @ModelAttribute("announcementTypeMap")
    public Map<String, String> getAnnouncementTypeMap() {
        Map<String, String> map = new LinkedHashMap<>();
        map.put(AnnouncementType.一般公告.name(), "民眾公告");
        map.put(AnnouncementType.系統訊息.name(), "後台公告");
        return map;
    }

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.公告列表, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }
        Page<Announcement> page = announcementService.queryAll(queryContext.getConditions(),
                queryContext.asPageable());
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    /** 新增頁面 */
    @GetMapping("add")
    public String add(Model model) {
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        Announcement main = new Announcement();
        model.addAttribute("main", main);
        return ControllerUtils.getAdminViewInput(this.getClass());
    }

    /** 新增儲存 */
    @PostMapping("add")
    public String save(@Validated({ Insert.class }) @ModelAttribute("main") Announcement main, BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.公告列表, OperationAction.新增, "");
            return VIEW_INPUT;
        }
        this.announcementService.save(main);
        addOperationLog(OperationMenu.公告列表, OperationAction.新增, "");
        return "redirect:/admin/announcement/index";
    }

    /** 管理頁面 */
    @GetMapping("manage/{id}")
    @PermissionControl
    public String manage(@PathVariable("id") String id, Model model) {
        Announcement main = this.announcementService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 編輯頁面 */
    @GetMapping("update/{id}")
    public String edit(@PathVariable("id") String id, Model model) {
        Announcement main = this.announcementService.findOne(id);
        model.addAttribute("main", main);
        return ControllerUtils.getAdminViewInput(this.getClass());
    }

    /** 更新處理 */
    @PostMapping("update")
    public String update(@Validated({ Update.class }) @ModelAttribute("main") Announcement main,
            BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.公告列表, OperationAction.編輯, "");
            return VIEW_INPUT;
        }
        this.announcementService.update(main);
        addOperationLog(OperationMenu.公告列表, OperationAction.編輯, "");
        return "redirect:/admin/announcement/index";
    }

    /** 刪除 */
    @GetMapping("delete/{id}")
    @ResponseBody
    @PermissionControl
    public boolean delete(@PathVariable("id") String id) {
        addOperationLog(OperationMenu.公告列表, OperationAction.刪除, "");
        Announcement target = this.announcementService.delete(id);
        return target != null;
    }

    /** 全部檢視 */
    @RequestMapping("view-all")
    @PermissionControl
    public String viewAll(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.公告列表, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }
        Page<Announcement> page = announcementService.queryAll(queryContext.getConditions(),
                queryContext.asPageable());
        model.addAttribute("page", page);
        return VIEW_VIEW_ALL;
    }

    /** 單筆檢視 */
    @GetMapping("view/{id}")
    @PermissionControl
    public String view(@PathVariable("id") String id, Model model) {
        Announcement main = this.announcementService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_VIEW;
    }
}
