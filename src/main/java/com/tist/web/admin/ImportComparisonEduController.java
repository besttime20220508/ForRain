package com.tist.web.admin;

import com.tist.annotation.EncodableResource;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.constant.UrlPattern;
import com.tist.domain.Case;
import com.tist.domain.CaseSubsidy;
import com.tist.domain.Gender;
import com.tist.domain.ImportComparison;
import com.tist.service.CaseService;
import com.tist.service.CaseSubsidyService;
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
import com.tist.domain.enum_package.CaseSubsidyType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.GuardianTitleType;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.OperationAction;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

    @Resource
    private CaseSubsidyService caseSubsidyService;

    /** 首頁列表 */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model,
            HttpServletRequest request) {
        addOperationLog(OperationMenu.本月匯入資料比對, OperationAction.查詢, "", !queryContext.getConditions().isEmpty());
        User user = SecurityContext.getUser();
        LocalDate last = LocalDate.now().minusMonths(1);
        int yyy = last.getYear() - 1911;
        MonthType month = MonthType.getMonthTypeByInt(last.getMonthValue() - 1);
        if (request.getMethod().equalsIgnoreCase("POST")) {
            Map<String, Object> map1 = new HashMap<>();
            // map1.put("type", CaseType.中央案件);
            map1.put("status", CaseStatusType.第二階段);
            List<Case> _list = caseService.findAll(map1);
            
            for (Case _data : _list) {
                Map<String, Object> conditions1 = new HashMap<>();
                conditions1.put("yyy", yyy);
                conditions1.put("month", month);
                conditions1.put("idNumber", _data.getIdNumber());
                List<CaseSubsidy> _list1 = caseSubsidyService.findAll(conditions1);
                if (_data.getNonHsinchu()) {
                    if (_data.getCancelRemark() == null) {
                        _data.setCancelRemark("");
                    }
                    _data.setCancelRemark(_data.getCancelRemark() + "\r\n" + (LocalDate.now().getYear() - 1911) + "年" + (LocalDate.now().getMonthValue()) + "月" + (LocalDate.now().getDayOfMonth()) + "日比對紀錄，幼兒已遷出新竹市戶籍地。");
                    _data.setIsCancel(true);
                    if (_list1.size() == 0) {
                        CaseSubsidy _data1 = caseSubsidyService.copyFromCase(_data);
                        _data1.setSubsidyStatus(CaseSubsidyType.未發放);
                        _data1.setYyy(yyy);
                        _data1.setMonth(month);
                        caseSubsidyService.save(_data1);
                    } else {
                        CaseSubsidy _data1 = _list1.get(0);
                        _data1.setIsCancel(true);
                        caseSubsidyService.update(_data1);
                    }
                } else if (_data.getNonHsinchu1() && _data.getNonHsinchu2()) {
                    if (_data.getCancelRemark() == null) {
                        _data.setCancelRemark("");
                    }
                    _data.setCancelRemark(_data.getCancelRemark() + "\r\n" + (LocalDate.now().getYear() - 1911) + "年" + (LocalDate.now().getMonthValue()) + "月" + (LocalDate.now().getDayOfMonth()) + "日比對紀錄，幼兒之監護人已遷出新竹市戶籍地");
                    _data.setIsCancel(true);
                    if (_list1.size() == 0) {
                        CaseSubsidy _data1 = caseSubsidyService.copyFromCase(_data);
                        _data1.setSubsidyStatus(CaseSubsidyType.未發放);
                        _data1.setYyy(yyy);
                        _data1.setMonth(month);
                        caseSubsidyService.save(_data1);
                    } else {
                        CaseSubsidy _data1 = _list1.get(0);
                        _data1.setIsCancel(true);
                        caseSubsidyService.update(_data1);
                    }
                } else {
                    _data.setIsCancel(false);
                    if (_list1.size() == 0) {
                        CaseSubsidy _data1 = caseSubsidyService.copyFromCase(_data);
                        _data1.setSubsidyStatus(CaseSubsidyType.未發放);
                        _data1.setYyy(yyy);
                        _data1.setMonth(month);
                        caseSubsidyService.save(_data1);
                    } else {
                        CaseSubsidy _data1 = _list1.get(0);
                        _data1.setIsCancel(false);
                        caseSubsidyService.update(_data1);
                    }
                }
                caseService.update(_data);
            }

            Map<String, Object> conditions = new HashMap<>();
            conditions.put("yyy", yyy);
            conditions.put("month", month);
            conditions.put("type", ImportUnitType.教育處);
            List<ImportComparison> importComparisonList = service.findAll(conditions);
            for (ImportComparison importComparison : importComparisonList) {
                importComparison.setStep6("V");
                service.update(importComparison);
            }
        }
        Map<String, Object> map = new HashMap<>();
        service.initData(yyy, month);
        map.put("yyy", yyy);
        map.put("month", month);
        List<ImportComparison> list = service.findAll(map);
        //list = list.stream().sorted().collect(Collectors.toList());

        model.addAttribute("list", list);
        return VIEW_INDEX;
    }
}
