package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.CaseSubsidy;
import com.tist.domain.CaseSubsidyRecord;
import com.tist.repository.CaseSubsidyRecordRepository;
import com.tist.service.CaseSubsidyRecordService;
import com.tist.service.FileAttachService;

import lombok.extern.slf4j.Slf4j;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

/**
 * @author Adair
 */

@Service("com.tist.service.impl.CaseSubsidyRecordServiceImpl")
@Transactional
@Slf4j
public class CaseSubsidyRecordServiceImpl extends AbstractEntityServiceImpl<CaseSubsidyRecord, CaseSubsidyRecordRepository>
        implements CaseSubsidyRecordService {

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
    public CaseSubsidyRecord copyFromCaseSubsidy(CaseSubsidy source) {
        String[] properties = new String[] {
            AbstractEntity_.ID,
            AbstractEntity_.CREATE_USER_ID,
            AbstractEntity_.CREATE_TIME,
            AbstractEntity_.MODIFY_USER_ID,
            AbstractEntity_.MODIFY_TIME,
            "amount",
            "lockedDate"
        };
        CaseSubsidyRecord target = new CaseSubsidyRecord();
        BeanUtils.copyProperties(source, target, properties);
        return target;
    }

    @Override
    public CaseSubsidyRecord fetchAndUpdateBy(CaseSubsidyRecord source) {
        if (source == null) {
            return null;
        }

        saveFiles(source);

        if (source.getContactCity().getId().isEmpty()) {
            source.setContactCity(null);
        }
        if (source.getContactTown().getId().isEmpty()) {
            source.setContactTown(null);
        }
        if (source.getContactVillage().getId().isEmpty()) {
            source.setContactVillage(null);
        }
        if (source.getContactCity1().getId().isEmpty()) {
            source.setContactCity1(null);
        }
        if (source.getContactTown1().getId().isEmpty()) {
            source.setContactTown1(null);
        }
        if (source.getContactVillage1().getId().isEmpty()) {
            source.setContactVillage1(null);
        }
        if (source.getContactCity2().getId().isEmpty()) {
            source.setContactCity2(null);
        }
        if (source.getContactTown2().getId().isEmpty()) {
            source.setContactTown2(null);
        }
        if (source.getContactVillage2().getId().isEmpty()) {
            source.setContactVillage2(null);
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<CaseSubsidyRecord> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            CaseSubsidyRecord target = optionalTarget.get();
            BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
            return target;
        }
        return null;
    }

    private void saveFiles(CaseSubsidyRecord source) {
        try {
            if (source.getGuardian1IdCardFront() != null) {
                if (source.getGuardian1IdCardFront().isDeleted() ||
                    (source.getGuardian1IdCardFront().getFile() != null &&
                    StringUtils.isBlank(source.getGuardian1IdCardFront().getFile().getOriginalFilename()))) {
                    source.setGuardian1IdCardFront(null);
                } else {
                    source.setGuardian1IdCardFront(fileService.update(source.getGuardian1IdCardFront()));
                }
            }
            if (source.getGuardian1IdCardBack() != null) {
                if (source.getGuardian1IdCardBack().isDeleted() ||
                    (source.getGuardian1IdCardBack().getFile() != null &&
                    StringUtils.isBlank(source.getGuardian1IdCardBack().getFile().getOriginalFilename()))) {
                    source.setGuardian1IdCardBack(null);
                } else {
                    source.setGuardian1IdCardBack(fileService.update(source.getGuardian1IdCardBack()));
                }
            }
            if (source.getGuardian2IdCardFront() != null) {
                if (source.getGuardian2IdCardFront().isDeleted() ||
                    (source.getGuardian2IdCardFront().getFile() != null &&
                    StringUtils.isBlank(source.getGuardian2IdCardFront().getFile().getOriginalFilename()))) {
                    source.setGuardian2IdCardFront(null);
                } else {
                    source.setGuardian2IdCardFront(fileService.update(source.getGuardian2IdCardFront()));
                }
            }
            if (source.getGuardian2IdCardBack() != null) {
                if (source.getGuardian2IdCardBack().isDeleted() ||
                    (source.getGuardian2IdCardBack().getFile() != null &&
                    StringUtils.isBlank(source.getGuardian2IdCardBack().getFile().getOriginalFilename()))) {
                    source.setGuardian2IdCardBack(null);
                } else {
                    source.setGuardian2IdCardBack(fileService.update(source.getGuardian2IdCardBack()));
                }
            }
            if (source.getPassbookCover() != null) {
                if (source.getPassbookCover().isDeleted() ||
                    (source.getPassbookCover().getFile() != null &&
                    StringUtils.isBlank(source.getPassbookCover().getFile().getOriginalFilename()))) {
                    source.setPassbookCover(null);
                } else {
                    source.setPassbookCover(fileService.update(source.getPassbookCover()));
                }
            }
            if (source.getHouseholdRegister() != null) {
                if (source.getHouseholdRegister().isDeleted() ||
                    (source.getHouseholdRegister().getFile() != null &&
                    StringUtils.isBlank(source.getHouseholdRegister().getFile().getOriginalFilename()))) {
                    source.setHouseholdRegister(null);
                } else {
                    source.setHouseholdRegister(fileService.update(source.getHouseholdRegister()));
                }
            }
        } catch (Exception e) {
            log.error("附件儲存失敗：{}", e.getMessage());
        }
    }
}
