package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.AmountSetting;
import com.tist.repository.AmountSettingRepository;
import com.tist.service.AmountSettingService;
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
 * @author 柯伯昌
 */

@Service("com.tist.service.impl.AmountSettingServiceImpl")
@Transactional
@Slf4j
public class AmountSettingServiceImpl extends AbstractEntityServiceImpl<AmountSetting, AmountSettingRepository>
        implements AmountSettingService {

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
    public AmountSetting fetchAndUpdateBy(AmountSetting source) {
        if (source == null) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<AmountSetting> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            AmountSetting target = optionalTarget.get();
            BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
            return target;
        }
        return null;
    }
}
