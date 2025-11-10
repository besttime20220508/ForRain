package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.OperationLog;
import com.tist.domain.enum_package.OperationAction;
import com.tist.domain.enum_package.OperationMenu;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

/**
 * 操作異動紀錄
 *
 * @author MingYe
 */
@Controller("com.tist.web.admin.OperationLogController")
@RequestMapping("/admin/operation-log")
public class OperationLogController extends BaseController<OperationLog> {

    private static final String VIEW_INDEX = "/admin/operation-log/operation-log-index";

    @EncodableResource(OperationMenu.class)
    private Map<String, OperationMenu> OperationMenuMap;

    // 操作選單
    @ModelAttribute("operationMenuMap")
    public Map<String, OperationMenu> getOperationMenuMap() {
        return OperationMenuMap;
    }

    @EncodableResource(OperationAction.class)
    private Map<String, OperationAction> operationActionMap;

    // 操作動作
    @ModelAttribute("operationActionMap")
    public Map<String, OperationAction> getOperationActionMap() {
        return operationActionMap;
    }

    @RequestMapping({UrlPattern.EMPTY, UrlPattern.INDEX})
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
        beforeQuery(queryContext);
        Page<OperationLog> page = operationLogService.queryAll(queryContext);
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

}
