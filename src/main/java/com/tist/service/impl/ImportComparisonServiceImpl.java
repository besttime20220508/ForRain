package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.ImportComparison;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportComparisonRepository;
import com.tist.service.ImportComparisonService;
import com.tist.service.FileAttachService;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author Adair
 */

@Service("com.tist.service.impl.ImportComparisonServiceImpl")
@Transactional
@Slf4j
public class ImportComparisonServiceImpl extends AbstractEntityServiceImpl<ImportComparison, ImportComparisonRepository>
        implements ImportComparisonService {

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
    public void initData(Integer yyy, MonthType month) {
        Map<String, Object> conditions = new HashMap<>();
        conditions.put("yyy", yyy);
        conditions.put("month", month);
        List<ImportComparison> importComparisonList = findAll(conditions);
        if (importComparisonList.size() == 0) {
            ImportComparison _data = new ImportComparison();
            _data.setYyy(yyy);
            _data.setMonth(month);
            _data.setType(ImportUnitType.教育處);
            _data.setStep1("");
            _data.setStep2("");
            _data.setStep3("");
            _data.setStep4("");
            _data.setStep5("");
            _data.setStep6("");
            _data.setStep7("");
            save(_data);
            ImportComparison _data2 = new ImportComparison();
            _data2.setYyy(yyy);
            _data2.setMonth(month);
            _data2.setType(ImportUnitType.社會處);
            _data2.setStep1("");
            _data2.setStep2("");
            _data2.setStep3("");
            _data2.setStep4("");
            _data2.setStep5("");
            _data2.setStep6("");
            _data2.setStep7("");
            save(_data2);
        }
    }

    @Override
    public ImportComparison fetchAndUpdateBy(ImportComparison source) {
        if (source == null) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<ImportComparison> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            ImportComparison target = optionalTarget.get();
            BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
            return target;
        }
        return null;
    }
}
