package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.Case;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportApplyCaseSoc;
import com.tist.domain.ImportComparison;
import com.tist.domain.ImportLog;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.ImportStatus;
import com.tist.domain.enum_package.ImportType;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportApplyCaseSocRepository;
import com.tist.service.ImportApplyCaseSocService;
import com.tist.service.ImportComparisonService;
import com.tist.util.DateUtils;
import com.tist.util.ImportExcelUtils;
import com.tist.service.CaseService;
import com.tist.service.FileAttachService;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.*;

/**
 * @author Adair
 */

@Service("com.tist.service.impl.ImportApplyCaseSocServiceImpl")
@Transactional
@Slf4j
public class ImportApplyCaseSocServiceImpl extends AbstractEntityServiceImpl<ImportApplyCaseSoc, ImportApplyCaseSocRepository>
        implements ImportApplyCaseSocService {

    private static final String[] EXCLUDE_PROPERTIES = new String[] {
            AbstractEntity_.ID,
            AbstractEntity_.CREATE_USER_ID,
            AbstractEntity_.CREATE_TIME
    };

    @Resource
    private TistAdminConfig config;

    @Resource
    private FileAttachService fileService;

    @Resource
    private CaseService caseService;

    @Resource
    private ImportComparisonService importComparisonService;

    @Override
    public ImportApplyCaseSoc fetchAndUpdateBy(ImportApplyCaseSoc source) {
        if (source == null) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<ImportApplyCaseSoc> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            ImportApplyCaseSoc target = optionalTarget.get();
            BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
            return target;
        }
        return null;
    }
    
    @Override
    public int Import(Integer yyy, MonthType month, FileAttach file) {
        if (file == null) {
            return 0;
        }

        try (InputStream inputStream = file.getFile().getInputStream()) {
            Workbook workbook = new XSSFWorkbook(inputStream);
            Sheet sheet = workbook.getSheetAt(0);

            int rowIndex = 0;
            for (Row row : sheet) {
                if (rowIndex++ < 2) {
                    continue;
                }
                if (!ImportExcelUtils.checkRow(row)) {
                    continue;
                }
                if (row.getLastCellNum() < 5) {
                    continue;
                }
                ImportApplyCaseSoc data = new ImportApplyCaseSoc();
                int cellIndex = 1;
                data.setYyy(yyy);
                data.setMonth(month);
                data.setCity(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setVillage(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setApplyDate(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setStatus(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setName(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setIdNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setBirthday(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setApprovalDate(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setApprovalResult(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setApprovalReason(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setChildrenSort(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setName1(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setIdNumber1(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPhone1(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setName2(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setIdNumber2(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPhone2(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setOrganization(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPostOfficeNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPostOfficeAccount(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPaymentName(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPaymentIdNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setApprovalDateStart(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setApprovalDateEnd(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setAmount(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setApprovalNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                
                save(data);
                
                Map<String, Object> map = new HashMap<>();
                map.put("idNumber", data.getIdNumber());
                map.put("type", CaseType.中央案件);
                List<Case> list = caseService.findAll(map);
                if (list.size() > 0) {
                    Case _data = list.get(0);
                    LocalDate date = LocalDate.of(yyy + 1911, month.getValue(), 1);
                    _data.setName1(data.getName1());
                    _data.setIdNumber1(data.getIdNumber1());
                    _data.setPhone1(data.getPhone1());
                    _data.setName2(data.getName2());
                    _data.setIdNumber2(data.getIdNumber2());
                    _data.setPhone2(data.getPhone2());
                    _data.setPaymentName(data.getPaymentName());
                    _data.setPaymentIdNumber(data.getPaymentIdNumber());
                    _data.setPostOfficeNumber(data.getPostOfficeNumber());
                    _data.setPostOfficeAccount(data.getPostOfficeAccount());
                    caseService.update(_data);
                }
            }

            importComparisonService.initData(yyy, month);
            Map<String, Object> conditions = new HashMap<>();
            conditions.put("yyy", yyy);
            conditions.put("month", month);
            conditions.put("type", ImportUnitType.社會處);
            List<ImportComparison> importComparisonList = importComparisonService.findAll(conditions);
            for (ImportComparison importComparison : importComparisonList) {
                importComparison.setStep2("V");
                importComparisonService.update(importComparison);
            }
            return rowIndex;
        }catch (Exception ex) {
            System.out.println(ex.getMessage());
            return 0;
        }
    }
}
