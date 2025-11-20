package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.Case;
import com.tist.domain.Gender;
import com.tist.domain.ImportComparison;
import com.tist.service.CaseService;
import com.tist.domain.User;
import com.tist.service.CountryCodeService;
import com.tist.service.ImportComparisonService;
import com.tist.util.ControllerUtils;

import net.sf.jasperreports.engine.json.expression.member.ObjectKeyExpression;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.domain.enum_package.ReviewType;
import com.tist.security.SecurityContext;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.CaseSubType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.GuardianTitleType;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.OperationAction;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 本月匯入資料比對
 *
 * @author adair
 */
@Controller("com.tist.web.admin.ImportComparisonEduController")
@RequestMapping("/admin/import-comparison-edu")
@SessionAttributes("queryContext")
public class ImportComparisonEduController extends BaseController {

    private static final String VIEW_INDEX = "/admin/import-comparison-edu/index";

    @Resource
    private ImportComparisonService service;

    @Resource
    protected CountryCodeService codeService;

    @Resource
    private CaseService caseService;

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.本月匯入資料比對, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        User user = SecurityContext.getUser();
        if (request.getMethod().equalsIgnoreCase("POST")) {
            Map<String, Object> map1 = new HashMap<>();
            map1.put("type", CaseType.中央案件);
            map1.put("status", CaseStatusType.第二階段);
            List<Case> _list = caseService.findAll(map1);
            for (Case _data : _list) {
                if (_data.getNonHsinchu()) {
                    _data.setCancelRemark(_data.getCancelRemark() + "\r\n幼兒已遷出新竹市戶籍地。");
                    _data.setIsCancel(true);
                } else if (_data.getNonHsinchu1() && _data.getNonHsinchu2()) {
                    _data.setCancelRemark(_data.getCancelRemark() + "\r\n幼兒之監護人已遷出新竹市戶籍地。");
                    _data.setIsCancel(true);
                } else {
                    _data.setIsCancel(false);
                }
                caseService.update(_data);
            }
        }
        Map<String, Object> map = new HashMap<>();
        LocalDate last = LocalDate.now().minusMonths(1);
        service.initData(last.getYear() - 1911, MonthType.getMonthTypeByInt(last.getMonthValue() - 1));
        map.put("yyy", last.getYear() - 1911);
        map.put("month", MonthType.getMonthTypeByInt(last.getMonthValue() - 1));
        List<ImportComparison> list = service.findAll(map);

        model.addAttribute("list", list);
        return VIEW_INDEX;
    }
}
