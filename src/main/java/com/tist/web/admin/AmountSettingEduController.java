package com.tist.web.admin;

import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.AmountSetting;
import com.tist.service.AmountSettingService;
import com.tist.util.ControllerUtils;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.domain.enum_package.OperationAction;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 發放金額設定(教)
 *
 * @author adair
 */
@Controller("com.tist.web.admin.AmountSettingEduController")
@RequestMapping("/admin/amount-setting-edu")
@SessionAttributes("queryContext")
public class AmountSettingEduController extends BaseController {

    private static final String VIEW_INDEX = "/admin/amount-setting-edu/index";
    private static final String VIEW_INPUT = "/admin/amount-setting-edu/input";

    @Resource
    private AmountSettingService service;

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.發放金額設定, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("yyy", "desc");
        }
        Page<AmountSetting> page = service.queryAll(queryContext);
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    /** 新增頁面 */
    @GetMapping("add")
    public String add(Model model) {
        AmountSetting main = new AmountSetting();
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 新增儲存 */
    @PostMapping("add")
    public String save(@Validated({ Insert.class }) @ModelAttribute("main") AmountSetting main, BindingResult result) {
        List<AmountSetting> list = service.findAll();
        boolean exists = list.stream()
            .anyMatch(x -> x.getYyy() == main.getYyy());
        if (exists) {
            result.rejectValue("yyy", "", "年度不得重複");
        }
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.發放金額設定, OperationAction.新增, "");
            return VIEW_INPUT;
        } 
        this.service.save(main);
        addOperationLog(OperationMenu.發放金額設定, OperationAction.新增, "");
        return "redirect:/admin/amount-setting-edu/index";
    }

    /** 編輯頁面 */
    @GetMapping("update/{id}")
    public String edit(@PathVariable("id") String id, Model model) {
        AmountSetting main = this.service.findOne(id);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /** 更新處理 */
    @PostMapping("update")
    public String update(@Validated({ Update.class }) @ModelAttribute("main") AmountSetting main,
            BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.發放金額設定, OperationAction.編輯, "");
            return VIEW_INPUT;
        }
        this.service.update(main);
        addOperationLog(OperationMenu.發放金額設定, OperationAction.編輯, "");
        return "redirect:/admin/amount-setting-edu/index";
    }
}
