package com.tist.web.admin;

import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.FileUpload;
import com.tist.security.SecurityContext;
import com.tist.service.FileUploadService;
import com.tist.util.AuthorityHelper;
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

/**
 * @author 柯伯昌
 */
@Controller("com.tist.web.admin.FileUploadController")
@RequestMapping("/admin/fileupload")
@SessionAttributes("queryContext")
public class FileUploadController extends BaseController {

    private static final String VIEW_INDEX = "/admin/fileupload/fileupload-index";
    private static final String VIEW_INPUT = "/admin/fileupload/fileupload-input";
    private static final String VIEW_VIEW_ALL = "/admin/fileupload/fileupload-view-all";
    private static final String VIEW_VIEW = "/admin/fileupload/fileupload-view";

    @Resource
    private FileUploadService fileUploadService;

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.檔案上傳列表, OperationAction.查詢, "",
                !queryContext.getConditions().isEmpty());

        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }

        Page<FileUpload> page = fileUploadService.queryAll(queryContext.getConditions(), queryContext.asPageable());
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    /** 新增頁面 */
    @GetMapping("add")
    public String add(Model model) {
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        FileUpload main = new FileUpload();
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 新增儲存 */
    @PostMapping("add")
    public String save(@Validated({ Insert.class }) @ModelAttribute("main") FileUpload main, BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.檔案上傳列表, OperationAction.新增, "");
            return VIEW_INPUT;
        }
        this.fileUploadService.save(main);
        addOperationLog(OperationMenu.檔案上傳列表, OperationAction.新增, "");
        return "redirect:/admin/fileupload/index";
    }

    /** 編輯頁面 */
    @GetMapping("update/{id}")
    public String edit(@PathVariable("id") String id, Model model) {
        FileUpload main = this.fileUploadService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 更新處理 */
    @PostMapping("update")
    public String update(@Validated({ Update.class }) @ModelAttribute("main") FileUpload main, BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.檔案上傳列表, OperationAction.編輯, "");
            return VIEW_INPUT;
        }
        this.fileUploadService.update(main);
        addOperationLog(OperationMenu.檔案上傳列表, OperationAction.編輯, "");
        return "redirect:/admin/fileupload/index";
    }

    /** 刪除 */
    @GetMapping("delete/{id}")
    @ResponseBody
    @PermissionControl
    public boolean delete(@PathVariable("id") String id) {
        addOperationLog(OperationMenu.檔案上傳列表, OperationAction.刪除, "");
        FileUpload target = this.fileUploadService.delete(id);
        return target != null;
    }

    /** 全部檢視 */
    @RequestMapping("view-all")
    @PermissionControl
    public String viewAll(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.檔案上傳列表, OperationAction.查詢, "",
                !queryContext.getConditions().isEmpty());

        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }

        Page<FileUpload> page = fileUploadService.queryAll(queryContext.getConditions(), queryContext.asPageable());
        model.addAttribute("page", page);
        return VIEW_VIEW_ALL;
    }

    /** 單筆檢視 */
    @GetMapping("view/{id}")
    @PermissionControl
    public String view(@PathVariable("id") String id, Model model) {
        FileUpload main = this.fileUploadService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_VIEW;
    }
}
