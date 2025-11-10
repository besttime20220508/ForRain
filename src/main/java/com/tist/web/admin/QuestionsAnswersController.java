package com.tist.web.admin;

import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.QuestionsAnswers;
import com.tist.security.SecurityContext;
import com.tist.service.QuestionsAnswersService;
import com.tist.util.AuthorityHelper;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.domain.enum_package.OperationAction;
import org.apache.commons.lang3.StringUtils;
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
@Controller("com.tist.web.admin.QuestionsAnswersController")
@RequestMapping("/admin/questionsanswers")
@SessionAttributes("queryContext")
public class QuestionsAnswersController extends BaseController {

    private static final String VIEW_INDEX = "/admin/questionsanswers/questionsanswers-index";
    private static final String VIEW_INPUT = "/admin/questionsanswers/questionsanswers-input";
    private static final String VIEW_VIEW_ALL = "/admin/questionsanswers/questionsanswers-view-all";
    private static final String VIEW_VIEW = "/admin/questionsanswers/questionsanswers-view";

    @Resource
    private QuestionsAnswersService questionsAnswersService;

    /** 問答列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext,
            @RequestParam(required = false) String question,
            Model model,
            HttpServletRequest request) {

        addOperationLog(OperationMenu.問答管理, OperationAction.查詢, "",
                !queryContext.getConditions().isEmpty());

        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }

        if (StringUtils.isNotBlank(question)) {
            queryContext.getConditions().put("question", question);
        }

        Page<QuestionsAnswers> page = questionsAnswersService.queryAll(queryContext.getConditions(),
                queryContext.asPageable());
        model.addAttribute("page", page);
        model.addAttribute("queryContext", queryContext);

        if (StringUtils.isNotBlank(question) && page.getTotalElements() == 1) {
            QuestionsAnswers single = page.getContent().get(0);
            return "redirect:/admin/questionsanswers/index/" + single.getId();
        }

        return VIEW_INDEX;
    }

    @GetMapping("index/{id}")
    public String indexSingle(@PathVariable("id") String id, Model model) {
        QuestionsAnswers main = this.questionsAnswersService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_INDEX;
    }

    @GetMapping("add")
    public String add(Model model) {
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        QuestionsAnswers main = new QuestionsAnswers();
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    @PostMapping("add")
    public String save(@Validated({ Insert.class }) @ModelAttribute("main") QuestionsAnswers main,
            BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.問答管理, OperationAction.新增, "");
            return VIEW_INPUT;
        }
        this.questionsAnswersService.save(main);
        addOperationLog(OperationMenu.問答管理, OperationAction.新增, "");
        return "redirect:/admin/questionsanswers/index";
    }

    @GetMapping("update/{id}")
    public String edit(@PathVariable("id") String id, Model model) {
        QuestionsAnswers main = this.questionsAnswersService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    @PostMapping("update")
    public String update(@Validated({ Update.class }) @ModelAttribute("main") QuestionsAnswers main,
            BindingResult result) {
        if (result.hasErrors()) {
            addOperationLog(OperationMenu.問答管理, OperationAction.編輯, "");
            return VIEW_INPUT;
        }
        this.questionsAnswersService.update(main);
        addOperationLog(OperationMenu.問答管理, OperationAction.編輯, "");
        return "redirect:/admin/questionsanswers/index";
    }

    @GetMapping("delete/{id}")
    @ResponseBody
    @PermissionControl
    public boolean delete(@PathVariable("id") String id) {
        addOperationLog(OperationMenu.問答管理, OperationAction.刪除, "");
        QuestionsAnswers target = this.questionsAnswersService.delete(id);
        return target != null;
    }

    @RequestMapping("view-all")
    @PermissionControl
    public String viewAll(@ModelAttribute("queryContext") QueryContext queryContext,
            Model model,
            HttpServletRequest request) {

        addOperationLog(OperationMenu.問答管理, OperationAction.查詢, "",
                !queryContext.getConditions().isEmpty());

        if (request.getMethod().equalsIgnoreCase("GET")) {
            queryContext = new QueryContext();
            queryContext.getSorts().put("createTime", "desc");
        }

        Page<QuestionsAnswers> page = questionsAnswersService.queryAll(queryContext.getConditions(),
                queryContext.asPageable());
        model.addAttribute("page", page);
        return VIEW_VIEW_ALL;
    }

    @GetMapping("view/{id}")
    @PermissionControl
    public String view(@PathVariable("id") String id, Model model) {
        QuestionsAnswers main = this.questionsAnswersService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_VIEW;
    }
}
