package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportApplyCaseSoc;
import com.tist.domain.ImportLog;
import com.tist.domain.enum_package.ImportStatus;
import com.tist.domain.enum_package.ImportType;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportApplyCaseSocRepository;
import com.tist.service.ImportApplyCaseSocService;
import com.tist.util.ImportExcelUtils;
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
                if (rowIndex++ < 1) {
                    continue;
                }
                if (!ImportExcelUtils.checkRow(row)) {
                    continue;
                }
                ImportApplyCaseSoc data = new ImportApplyCaseSoc();
                int cellIndex = 0;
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
            }
            return rowIndex;
        }catch (Exception ex) {
            System.out.println(ex.getMessage());
            return 0;
        }
    }
}
