package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.QuestionsAnswers;
import com.tist.repository.QuestionsAnswersRepository;
import com.tist.service.QuestionsAnswersService;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

/**
 * @author 柯伯昌
 */
@Service("com.tist.service.impl.QuestionsAnswersServiceImpl")
@Transactional
@Slf4j
public class QuestionsAnswersServiceImpl extends AbstractEntityServiceImpl<QuestionsAnswers, QuestionsAnswersRepository>
        implements QuestionsAnswersService {

    private static final String[] EXCLUDE_PROPERTIES = new String[] {
            AbstractEntity_.ID,
            AbstractEntity_.CREATE_USER_ID,
            AbstractEntity_.CREATE_TIME
    };

    @Resource
    private TistAdminConfig config;

    @Override
    public QuestionsAnswers fetchAndUpdateBy(QuestionsAnswers source) {
        if (source == null) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<QuestionsAnswers> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            QuestionsAnswers target = optionalTarget.get();
            BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
            return target;
        }
        return null;
    }

    @Override
    public Page<QuestionsAnswers> queryAll(Map<String, String> conditions, Pageable pageable) {
        Map<String, Object> conditionMap = new HashMap<>();
        if (conditions != null) {
            conditionMap.putAll(conditions);
        }
        return getBaseRepository().findAll(conditionMap, pageable);
    }

    @Override
    public List<QuestionsAnswers> queryAll(Map<String, String> conditions) {
        Map<String, Object> conditionMap = new HashMap<>();
        if (conditions != null) {
            conditionMap.putAll(conditions);
        }
        return getBaseRepository().findAll(conditionMap);
    }
}
