package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.Case;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportComparison;
import com.tist.domain.ImportGuardianEdu;
import com.tist.domain.ImportHouseholdRegistrationEdu;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportHouseholdRegistrationEduRepository;
import com.tist.service.ImportHouseholdRegistrationEduService;
import com.tist.util.ImportExcelUtils;
import com.tist.service.CaseService;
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

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.*;

/**
 * @author Adair
 */

@Service("com.tist.service.impl.ImportHouseholdRegistrationEduServiceImpl")
@Transactional
@Slf4j
public class ImportHouseholdRegistrationEduServiceImpl extends AbstractEntityServiceImpl<ImportHouseholdRegistrationEdu, ImportHouseholdRegistrationEduRepository>
        implements ImportHouseholdRegistrationEduService {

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
    public ImportHouseholdRegistrationEdu fetchAndUpdateBy(ImportHouseholdRegistrationEdu source) {
        if (source == null) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<ImportHouseholdRegistrationEdu> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            ImportHouseholdRegistrationEdu target = optionalTarget.get();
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

        List<ImportHouseholdRegistrationEdu> list = new ArrayList();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getFile().getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            int rowIndex = 0;
            while ((line = br.readLine()) != null) {
                rowIndex++;
                // 結束符號 @@ 中止
                if (line.trim().equals("@@")) break;

                String[] cols = line.split(",", -1); // -1 保留空白欄位

                ImportHouseholdRegistrationEdu data = new ImportHouseholdRegistrationEdu();
                data.setYyy(yyy);
                data.setMonth(month);

                data.setNumber(cols[0]);
                data.setIdNumber(cols[1]);
                data.setName(cols[2]);
                data.setBirthday(cols[3]);

                data.setVillageCode(cols[4]);
                data.setVillage(cols[5]);
                data.setLin(cols[6]);
                data.setLinDesc(cols[7]);
                data.setAddr(cols[8]);

                data.setMoveInDate(cols[9]);
                data.setMoveInCityDate(cols[10]);

                save(data);
                list.add(data);
            }

            Map<String, Object> map = new HashMap<>();
            // map.put("type", CaseType.中央案件);
            map.put("status", CaseStatusType.第二階段);
            List<Case> _list = caseService.findAll(map);
            for (Case _data : _list) {
                boolean exists = list.stream()
                    .anyMatch(x -> x.getIdNumber().equals(_data.getIdNumber()));
                if (exists) {
                    _data.setNonHsinchu(false);
                } else {
                    _data.setNonHsinchu(true);
                }
                boolean exists1 = list.stream()
                    .anyMatch(x -> x.getIdNumber().equals(_data.getIdNumber1()));
                if (exists1) {
                    _data.setNonHsinchu1(false);
                } else {
                    _data.setNonHsinchu1(true);
                }
                boolean exists2 = list.stream()
                    .anyMatch(x -> x.getIdNumber().equals(_data.getIdNumber2()));
                if (exists2) {
                    _data.setNonHsinchu2(false);
                } else {
                    _data.setNonHsinchu2(true);
                }
                caseService.update(_data);
            }

            importComparisonService.initData(yyy, month);
            Map<String, Object> conditions = new HashMap<>();
            conditions.put("yyy", yyy);
            conditions.put("month", month);
            conditions.put("type", ImportUnitType.教育處);
            List<ImportComparison> importComparisonList = importComparisonService.findAll(conditions);
            for (ImportComparison importComparison : importComparisonList) {
                importComparison.setStep5("V");
                importComparisonService.update(importComparison);
            }

            return rowIndex;
        }catch (Exception ex) {
            System.out.println(ex.getMessage());
            return 0;
        }
    }
}

