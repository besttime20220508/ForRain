package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.Case;
import com.tist.domain.CountryCode;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportCaseSoc;
import com.tist.domain.ImportComparison;
import com.tist.domain.NewCase;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportCaseSocRepository;
import com.tist.service.ImportCaseSocService;
import com.tist.service.ImportComparisonService;
import com.tist.util.DateUtils;
import com.tist.util.ImportExcelUtils;
import com.tist.service.CaseService;
import com.tist.service.CountryCodeService;
import com.tist.service.FileAttachService;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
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

@Service("com.tist.service.impl.ImportCaseSocServiceImpl")
@Transactional
@Slf4j
public class ImportCaseSocServiceImpl extends AbstractEntityServiceImpl<ImportCaseSoc, ImportCaseSocRepository>
        implements ImportCaseSocService {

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

    @Resource
    private CountryCodeService codeService;

    @Override
    public ImportCaseSoc fetchAndUpdateBy(ImportCaseSoc source) {
        if (source == null) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<ImportCaseSoc> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            ImportCaseSoc target = optionalTarget.get();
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
            List<CountryCode> codeList = codeService.findByParentCode("1001800000");

            int rowIndex = 0;
            for (Row row : sheet) {
                if (rowIndex++ < 4) {
                    continue;
                }
                if (!ImportExcelUtils.checkRow(row)) {
                    continue;
                }
                if (row.getLastCellNum() < 5) {
                    continue;
                }
                ImportCaseSoc data = new ImportCaseSoc();
                int cellIndex = 1;
                data.setYyy(yyy);
                data.setMonth(month);
                data.setCityVillage(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setName(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setIdNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setBirthday(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setSubsidyYyyMonth(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setStatus(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setAmount(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setAccountName(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setAccountIdNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPostOfficeNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPostOfficeAccount(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setRemark(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                
                save(data);

                Map<String, Object> map = new HashMap<>();
                map.put("idNumber", data.getIdNumber());
                List<Case> list = caseService.findAll(map);
                if (list.size() > 0) {

                } else {
                    Case _data = new Case();
                    LocalDate date = LocalDate.of(yyy + 1911, month.getValue(), 1);
                    _data.setType(CaseType.中央案件);
                    _data.setApplyDate(date);
                    _data.setStatus(CaseStatusType.第一階段);
                    _data.setYyy(yyy);
                    _data.setMonth(month);
                    _data.setIsCancel(false);
                    _data.setName(data.getName());
                    _data.setIdNumber(data.getIdNumber());
                    _data.setBirthday(DateUtils.parseRocDate(data.getBirthday()));
                    _data.setPaymentName(data.getAccountName());
                    _data.setPaymentIdNumber(data.getAccountIdNumber());
                    _data.setRegistrationCity(codeService.findByCode("1001800000"));
                    _data.setRegistrationTown(codeList.stream().filter(x -> data.getCityVillage().contains(x.getName())).findFirst().orElse(null));
                    _data.setPostOfficeNumber(data.getPostOfficeNumber());
                    _data.setPostOfficeAccount(data.getPostOfficeAccount());
                    caseService.save(_data);
                }
            }

            importComparisonService.initData(yyy, month);
            Map<String, Object> conditions = new HashMap<>();
            conditions.put("yyy", yyy);
            conditions.put("month", month);
            conditions.put("type", ImportUnitType.社會處);
            List<ImportComparison> importComparisonList = importComparisonService.findAll(conditions);
            for (ImportComparison importComparison : importComparisonList) {
                importComparison.setStep1("V");
                importComparisonService.update(importComparison);
            }
            
            return rowIndex;
        }catch (Exception ex) {
            System.out.println(ex.getMessage());
            return 0;
        }
    }
}
