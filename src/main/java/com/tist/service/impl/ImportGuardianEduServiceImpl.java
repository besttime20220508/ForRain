package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.Case;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportComparison;
import com.tist.domain.ImportGuardianEdu;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportGuardianEduRepository;
import com.tist.service.ImportGuardianEduService;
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

@Service("com.tist.service.impl.ImportGuardianEduServiceImpl")
@Transactional
@Slf4j
public class ImportGuardianEduServiceImpl extends AbstractEntityServiceImpl<ImportGuardianEdu, ImportGuardianEduRepository>
        implements ImportGuardianEduService {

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
    public ImportGuardianEdu fetchAndUpdateBy(ImportGuardianEdu source) {
        if (source == null) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<ImportGuardianEdu> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            ImportGuardianEdu target = optionalTarget.get();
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

        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getFile().getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            int rowIndex = 0;
            while ((line = br.readLine()) != null) {
                rowIndex++;
                // 結束符號 @@ 中止
                if (line.trim().equals("@@")) break;

                String[] cols = line.split(",", -1); // -1 保留空白欄位

                ImportGuardianEdu data = new ImportGuardianEdu();
                data.setYyy(yyy);
                data.setMonth(month);

                data.setNumber(cols[0]);
                data.setIdNumber(cols[1]);
                data.setName(cols[2]);
                data.setBirthday(cols[3]);

                data.setIdNumber1(cols[4]);
                data.setName1(cols[5]);

                data.setIdNumber2(cols[6]);
                data.setName2(cols[7]);

                data.setVillageCode(cols[8]);
                data.setVillage(cols[9]);
                data.setLin(cols[10]);
                data.setLinDesc(cols[11]);
                data.setAddr(cols[12]);

                data.setMoveInDate(cols[13]);
                data.setMoveInCityDate1(cols[14]);
                data.setMoveInCityDate2(cols[15]);

                data.setIdNumber3(cols[16]);
                data.setName3(cols[17]);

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
                    _data.setName2(data.getName2());
                    _data.setIdNumber2(data.getIdNumber2());
                    caseService.update(_data);
                }

                importComparisonService.initData(yyy, month);
                Map<String, Object> conditions = new HashMap<>();
                conditions.put("yyy", yyy);
                conditions.put("month", month);
                conditions.put("type", ImportUnitType.教育處);
                List<ImportComparison> importComparisonList = importComparisonService.findAll(conditions);
                for (ImportComparison importComparison : importComparisonList) {
                    importComparison.setStep3("V");
                    importComparisonService.update(importComparison);
                }
            }
            return rowIndex;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return 0;
        }
    }
}

