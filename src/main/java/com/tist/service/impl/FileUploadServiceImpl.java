package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.FileUpload;
import com.tist.repository.FileUploadRepository;
import com.tist.service.FileUploadService;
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
 * @author 柯伯昌
 */
@Service("com.tist.service.impl.FileUploadServiceImpl")
@Transactional
@Slf4j
public class FileUploadServiceImpl extends AbstractEntityServiceImpl<FileUpload, FileUploadRepository>
        implements FileUploadService {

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
    public FileUpload fetchAndUpdateBy(FileUpload source) {
        if (source == null) {
            return null;
        }

        saveFiles(source);

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<FileUpload> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            FileUpload target = optionalTarget.get();
            BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
            return target;
        }
        return null;
    }

    private void saveFiles(FileUpload source) {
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
    public Page<FileUpload> queryAll(Map<String, String> conditions, Pageable pageable) {
        Map<String, Object> conditionMap = new HashMap<>();
        if (conditions != null) {
            conditionMap.putAll(conditions);
        }
        return getBaseRepository().findAll(conditionMap, pageable);
    }

    @Override
    public List<FileUpload> queryAll(Map<String, String> conditions) {
        Map<String, Object> conditionMap = new HashMap<>();
        if (conditions != null) {
            conditionMap.putAll(conditions);
        }
        return getBaseRepository().findAll(conditionMap);
    }
}
