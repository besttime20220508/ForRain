package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportCaseSoc;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportCaseSocRepository;
import com.tist.service.ImportCaseSocService;
import com.tist.util.ImportExcelUtils;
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

            int rowIndex = 0;
            for (Row row : sheet) {
                if (rowIndex++ < 1) {
                    continue;
                }
                if (!ImportExcelUtils.checkRow(row)) {
                    continue;
                }
                ImportCaseSoc data = new ImportCaseSoc();
                int cellIndex = 0;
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
            }
            return rowIndex;
        }catch (Exception ex) {
            System.out.println(ex.getMessage());
            return 0;
        }
    }
}
