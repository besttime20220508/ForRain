package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.Case;
import com.tist.domain.CountryCode;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportCaseEdu;
import com.tist.domain.ImportComparison;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportCaseEduRepository;
import com.tist.service.ImportCaseEduService;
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
import java.security.CodeSource;
import java.time.LocalDate;
import java.util.*;

/**
 * @author Adair
 */

@Service("com.tist.service.impl.ImportCaseEduServiceImpl")
@Transactional
@Slf4j
public class ImportCaseEduServiceImpl extends AbstractEntityServiceImpl<ImportCaseEdu, ImportCaseEduRepository>
        implements ImportCaseEduService {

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
    public ImportCaseEdu fetchAndUpdateBy(ImportCaseEdu source) {
        if (source == null) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<ImportCaseEdu> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            ImportCaseEdu target = optionalTarget.get();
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
                ImportCaseEdu data = new ImportCaseEdu();
                int cellIndex = 1;
                data.setYyy(yyy);
                data.setMonth(month);
                data.setVillage(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setName(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setIdNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setBirthday(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setReleaseDate(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setOrganization(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setOrganizationCode(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPostOfficeAccount(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPaymentIdNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPaymentName(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setApplyDate(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setType(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setIdentity(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setReleaseYM(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setAmount(ImportExcelUtils.getCellStringValue(row, cellIndex++));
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
                    _data.setStatus(CaseStatusType.第二階段);
                    _data.setYyy(yyy);
                    _data.setMonth(month);
                    _data.setIsCancel(false);
                    _data.setName(data.getName());
                    _data.setIdNumber(data.getIdNumber());
                    _data.setBirthday(DateUtils.parseDate(data.getBirthday()));
                    _data.setPaymentName(data.getPaymentName());
                    _data.setPaymentIdNumber(data.getPaymentIdNumber());
                    _data.setRegistrationCity(codeService.findByCode("1001800000"));
                    _data.setRegistrationTown(codeList.stream().filter(x -> x.getName().contains(data.getVillage())).findFirst().orElse(null));
                    // _data.setPostOfficeNumber(data.getPostOfficeNumber());
                    _data.setPostOfficeAccount(data.getPostOfficeAccount());
                    caseService.save(_data);
                }
            }

            importComparisonService.initData(yyy, month);
            Map<String, Object> conditions = new HashMap<>();
            conditions.put("yyy", yyy);
            conditions.put("month", month);
            conditions.put("type", ImportUnitType.教育處);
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

