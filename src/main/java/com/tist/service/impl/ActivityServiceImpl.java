package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.Activity;
import com.tist.repository.ActivityRepository;
import com.tist.service.ActivityService;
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

/**
 * @author Hibiki柯伯昌
 */
@Service("com.tist.service.impl.ActivityServiceImpl")
@Transactional
@Slf4j
public class ActivityServiceImpl extends AbstractEntityServiceImpl<Activity, ActivityRepository>
        implements ActivityService {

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
    public Activity fetchAndUpdateBy(Activity source) {
        if (source == null) {
            return null;
        }

        saveFiles(source);
        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<Activity> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            Activity target = optionalTarget.get();
            BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
            return target;
        }
        return null;
    }

    private void saveFiles(Activity source) {
        try {
            if (source.getFile() != null) {
                if (source.getFile().isDeleted()
                        || (source.getFile().getFile() != null
                                && StringUtils.isBlank(source.getFile().getFile().getOriginalFilename()))) {
                    source.setFile(null);
                } else {
                    source.setFile(fileService.update(source.getFile()));
                }
            }
        } catch (Exception e) {
            log.error("附件儲存失敗：{}", e.getMessage(), e);
        }
    }

    @Override
    public Page<Activity> queryAll(Map<String, String> conditions, Pageable pageable) {
        Map<String, Object> conditionMap = new HashMap<>();
        if (conditions != null) {
            conditionMap.putAll(conditions);
        }
        return getBaseRepository().findAll(conditionMap, pageable);
    }

    @Override
    public List<Activity> queryAll(Map<String, String> conditions) {
        Map<String, Object> conditionMap = new HashMap<>();
        if (conditions != null) {
            conditionMap.putAll(conditions);
        }
        return getBaseRepository().findAll(conditionMap);
    }
}
