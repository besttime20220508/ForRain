package com.tist.service.impl;

import com.tist.domain.AbstractEntity_;
import com.tist.domain.ImportLog;
import com.tist.repository.ImportLogRepository;
import com.tist.service.ImportLogService;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("com.tist.service.impl.ImportLogServiceImpl")
@Transactional
@Slf4j
public class ImportLogServiceImpl extends AbstractEntityServiceImpl<ImportLog, ImportLogRepository> implements ImportLogService {

    private static final String[] EXCLUDE_PROPERTIES = new String[]{
            AbstractEntity_.ID,
            AbstractEntity_.CREATE_USER_ID,
            AbstractEntity_.CREATE_TIME
    };

    @Override
    public ImportLog fetchAndUpdateBy(ImportLog source) {
        if (null == source) {
            return null;
        }

        if (Strings.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }
        source.setCreateHook(false);

        ImportLog target = findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }
}
