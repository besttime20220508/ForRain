package com.tist.service.impl;

import com.tist.domain.AbstractEntity_;
import com.tist.domain.OperationLog;
import com.tist.repository.OperationLogRepository;
import com.tist.service.OperationLogService;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("com.tist.service.impl.OperationLogServiceImpl")
@Transactional
@Slf4j
public class OperationLogServiceImpl extends AbstractEntityServiceImpl<OperationLog, OperationLogRepository> implements OperationLogService {

    private static final String[] EXCLUDE_PROPERTIES = new String[]{
            AbstractEntity_.ID,
            AbstractEntity_.CREATE_USER_ID,
            AbstractEntity_.CREATE_TIME
    };

    @Override
    public OperationLog fetchAndUpdateBy(OperationLog source) {
        if (null == source) {
            return null;
        }
        if (Strings.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }
        return prepareMergedEntity(source, EXCLUDE_PROPERTIES);
    }

}
