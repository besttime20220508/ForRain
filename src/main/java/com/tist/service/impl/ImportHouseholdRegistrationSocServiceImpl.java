package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.FileAttach;
import com.tist.domain.ImportHouseholdRegistrationEdu;
import com.tist.domain.ImportHouseholdRegistrationSoc;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportHouseholdRegistrationSocRepository;
import com.tist.service.ImportHouseholdRegistrationSocService;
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

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * @author Adair
 */

@Service("com.tist.service.impl.ImportHouseholdRegistrationSocServiceImpl")
@Transactional
@Slf4j
public class ImportHouseholdRegistrationSocServiceImpl extends AbstractEntityServiceImpl<ImportHouseholdRegistrationSoc, ImportHouseholdRegistrationSocRepository>
        implements ImportHouseholdRegistrationSocService {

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
    public ImportHouseholdRegistrationSoc fetchAndUpdateBy(ImportHouseholdRegistrationSoc source) {
        if (source == null) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<ImportHouseholdRegistrationSoc> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            ImportHouseholdRegistrationSoc target = optionalTarget.get();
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

                ImportHouseholdRegistrationSoc data = new ImportHouseholdRegistrationSoc();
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
            }
            return rowIndex;
        }catch (Exception ex) {
            System.out.println(ex.getMessage());
            return 0;
        }
    }
}

