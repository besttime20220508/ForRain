package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.Case;
import com.tist.domain.NewCase;
import com.tist.repository.CaseRepository;
import com.tist.service.CaseService;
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

@Service("com.tist.service.impl.CaseServiceImpl")
@Transactional
@Slf4j
public class CaseServiceImpl extends AbstractEntityServiceImpl<Case, CaseRepository>
        implements CaseService {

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
    public Case copyFromNewCase(NewCase source) {
        String[] properties = new String[] {
            AbstractEntity_.ID,
            AbstractEntity_.CREATE_USER_ID,
            AbstractEntity_.CREATE_TIME,
            AbstractEntity_.MODIFY_USER_ID,
            AbstractEntity_.MODIFY_TIME,
            "status",
            "isCancel",
            "cancelRemark",
            "remark",
            "sign"
        };
        Case target = new Case();
        BeanUtils.copyProperties(source, target, properties);
        target.setStatus(target.getCaseStatusType());
        target.setIsCancel(false);
        
        return target;
    }

    @Override
    public Case fetchAndUpdateBy(Case source) {
        if (source == null) {
            return null;
        }

        saveFiles(source);

        if (source.getContactCity() != null && source.getContactCity().getId().isEmpty()) {
            source.setContactCity(null);
        }
        if (source.getContactTown() != null && source.getContactTown().getId().isEmpty()) {
            source.setContactTown(null);
        }
        if (source.getContactVillage() != null && source.getContactVillage().getId().isEmpty()) {
            source.setContactVillage(null);
        }
        if (source.getContactCity1() != null && source.getContactCity1().getId().isEmpty()) {
            source.setContactCity1(null);
        }
        if (source.getContactTown1() != null && source.getContactTown1().getId().isEmpty()) {
            source.setContactTown1(null);
        }
        if (source.getContactVillage1() != null && source.getContactVillage1().getId().isEmpty()) {
            source.setContactVillage1(null);
        }
        if (source.getRegistrationCity2() != null && source.getRegistrationCity2().getId().isEmpty()) {
            source.setRegistrationCity2(null);
        }
        if (source.getRegistrationTown2() != null && source.getRegistrationTown2().getId().isEmpty()) {
            source.setRegistrationTown2(null);
        }
        if (source.getRegistrationVillage2() != null && source.getRegistrationVillage2().getId().isEmpty()) {
            source.setRegistrationVillage2(null);
        }
        if (source.getContactCity2() != null && source.getContactCity2().getId().isEmpty()) {
            source.setContactCity2(null);
        }
        if (source.getContactTown2() != null && source.getContactTown2().getId().isEmpty()) {
            source.setContactTown2(null);
        }
        if (source.getContactVillage2() != null && source.getContactVillage2().getId().isEmpty()) {
            source.setContactVillage2(null);
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }

        Optional<Case> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            Case target = optionalTarget.get();
            BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
            return target;
        }
        return null;
    }

    private void saveFiles(Case source) {
        try {
            if (Objects.nonNull(source.getGuardian1IdCardFront()) && 
                source.getGuardian1IdCardFront().isDeleted() && 
                Objects.equals(source.getGuardian1IdCardFront().getFile().getOriginalFilename(), "")) {
                source.setGuardian1IdCardFront(null);
            } else {
                source.setGuardian1IdCardFront(fileService.update(source.getGuardian1IdCardFront()));
            }

            if (Objects.nonNull(source.getGuardian1IdCardBack()) && 
                source.getGuardian1IdCardBack().isDeleted() && 
                Objects.equals(source.getGuardian1IdCardBack().getFile().getOriginalFilename(), "")) {
                source.setGuardian1IdCardBack(null);
            } else {
                source.setGuardian1IdCardBack(fileService.update(source.getGuardian1IdCardBack()));
            }

            if (Objects.nonNull(source.getGuardian2IdCardFront()) && 
                source.getGuardian2IdCardFront().isDeleted() && 
                Objects.equals(source.getGuardian2IdCardFront().getFile().getOriginalFilename(), "")) {
                source.setGuardian2IdCardFront(null);
            } else {
                source.setGuardian2IdCardFront(fileService.update(source.getGuardian2IdCardFront()));
            }

            if (Objects.nonNull(source.getGuardian2IdCardBack()) && 
                source.getGuardian2IdCardBack().isDeleted() && 
                Objects.equals(source.getGuardian2IdCardBack().getFile().getOriginalFilename(), "")) {
                source.setGuardian2IdCardBack(null);
            } else {
                source.setGuardian2IdCardBack(fileService.update(source.getGuardian2IdCardBack()));
            }

            if (Objects.nonNull(source.getPassbookCover()) && 
                source.getPassbookCover().isDeleted() && 
                Objects.equals(source.getPassbookCover().getFile().getOriginalFilename(), "")) {
                source.setPassbookCover(null);
            } else {
                source.setPassbookCover(fileService.update(source.getPassbookCover()));
            }

            if (Objects.nonNull(source.getHouseholdRegister()) && 
                source.getHouseholdRegister().isDeleted() && 
                Objects.equals(source.getHouseholdRegister().getFile().getOriginalFilename(), "")) {
                source.setHouseholdRegister(null);
            } else {
                source.setHouseholdRegister(fileService.update(source.getHouseholdRegister()));
            }
        } catch (Exception e) {
            log.error("附件儲存失敗：{}", e.getMessage());
        }
    }
}
