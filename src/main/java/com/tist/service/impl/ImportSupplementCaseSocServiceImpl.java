package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportComparison;
import com.tist.domain.ImportSupplementCaseSoc;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportSupplementCaseSocRepository;
import com.tist.service.ImportSupplementCaseSocService;
import com.tist.util.ImportExcelUtils;
import com.tist.service.FileAttachService;
import com.tist.service.ImportComparisonService;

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
import java.util.*;

/**
 * @author Adair
 */

@Service("com.tist.service.impl.ImportSupplementCaseSocServiceImpl")
@Transactional
@Slf4j
public class ImportSupplementCaseSocServiceImpl extends AbstractEntityServiceImpl<ImportSupplementCaseSoc, ImportSupplementCaseSocRepository>
        implements ImportSupplementCaseSocService {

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
    private ImportComparisonService importComparisonService;

    @Override
    public ImportSupplementCaseSoc fetchAndUpdateBy(ImportSupplementCaseSoc source) {
        if (source == null) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<ImportSupplementCaseSoc> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            ImportSupplementCaseSoc target = optionalTarget.get();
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
                if (rowIndex++ < 4) {
                    continue;
                }
                if (!ImportExcelUtils.checkRow(row)) {
                    continue;
                }
                if (row.getLastCellNum() < 5) {
                    continue;
                }
                ImportSupplementCaseSoc data = new ImportSupplementCaseSoc();
                int cellIndex = 1;
                data.setYyy(yyy);
                data.setMonth(month);
                data.setVillage(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setName(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setIdNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setName1(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setName2(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setReleaseDate(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setSubsidyYyyMonth(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setAmount(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setSubsidyDate(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setAccountIdNumber(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setDays(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPaymentName(ImportExcelUtils.getCellStringValue(row, cellIndex++));
                data.setPostOfficeAccount(ImportExcelUtils.getCellStringValue(row, cellIndex++));

                save(data);
            }

            importComparisonService.initData(yyy, month);
            Map<String, Object> conditions = new HashMap<>();
            conditions.put("yyy", yyy);
            conditions.put("month", month);
            conditions.put("type", ImportUnitType.社會處);
            List<ImportComparison> importComparisonList = importComparisonService.findAll(conditions);
            for (ImportComparison importComparison : importComparisonList) {
                importComparison.setStep3("V");
                importComparisonService.update(importComparison);
            }
            return rowIndex;
        }catch (Exception ex) {
            System.out.println(ex.getMessage());
            return 0;
        }
    }
}
