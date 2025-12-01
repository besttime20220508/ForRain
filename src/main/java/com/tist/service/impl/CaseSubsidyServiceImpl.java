package com.tist.service.impl;

import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.Case;
import com.tist.domain.CaseSubsidy;
import com.tist.domain.enum_package.CaseSubsidyType;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.CaseSubsidyRepository;
import com.tist.service.CaseService;
import com.tist.service.CaseSubsidyService;
import com.tist.service.FileAttachService;

import lombok.extern.slf4j.Slf4j;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

import java.time.LocalDate;
import java.util.*;

/**
 * @author Adair
 */

@Service("com.tist.service.impl.CaseSubsidyServiceImpl")
@Transactional
@Slf4j
public class CaseSubsidyServiceImpl extends AbstractEntityServiceImpl<CaseSubsidy, CaseSubsidyRepository>
        implements CaseSubsidyService {

    private static final String[] EXCLUDE_PROPERTIES = new String[] {
            AbstractEntity_.ID,
            AbstractEntity_.CREATE_USER_ID,
            AbstractEntity_.CREATE_TIME
    };

    @Resource
    private TistAdminConfig config;

    @Resource
    private FileAttachService fileService;

    @Resource
    private CaseService caseService;

    @Override
    public CaseSubsidy copyFromCase(Case source) {
        String[] properties = new String[] {
            AbstractEntity_.ID,
            AbstractEntity_.CREATE_USER_ID,
            AbstractEntity_.CREATE_TIME,
            AbstractEntity_.MODIFY_USER_ID,
            AbstractEntity_.MODIFY_TIME,
            "subsidyStatus",
            "subsidyYyy",
            "subsidyMonth"
        };
        CaseSubsidy target = new CaseSubsidy();
        BeanUtils.copyProperties(source, target, properties);
        target.setSubsidyStatus(CaseSubsidyType.未發放);
        target.setCaseData(source);
        return target;
    }

    @Override
    public void createReissuedCase() {
        List<Case> list = caseService.findAll();
        Boolean isCancel = false;
        for (Case case1 : list) {
            for (int yyy = case1.getYyy(); yyy >= LocalDate.now().getYear() - 1911; yyy++) {
                int monthS = MonthType.一月.getValue();
                int monthE = MonthType.十二月.getValue();
                if (case1.getYyy() == yyy) {
                    monthS = case1.getMonth().getValue();
                }
                if (LocalDate.now().getYear() - 1911 == yyy) {
                    monthE = LocalDate.now().getMonthValue();
                }
                for (int month = monthS; month <= monthE; month++) {
                    Map<String, Object> conditions1 = new HashMap<>();
                    conditions1.put("yyy", yyy);
                    conditions1.put("month", MonthType.getMonthTypeByInt(month - 1));
                    List<CaseSubsidy> _list1 = findAll(conditions1);
                    if (_list1.size() == 0) {
                        CaseSubsidy _data1 = copyFromCase(case1);
                        _data1.setSubsidyStatus(CaseSubsidyType.未發放);
                        _data1.setYyy(yyy);
                        _data1.setMonth(MonthType.getMonthTypeByInt(month - 1));
                        save(_data1);
                    } else {
                        CaseSubsidy _data1 = _list1.get(0);
                        isCancel = _data1.getIsCancel();
                    }
                    if (isCancel) {
                        break;
                    }
                }
                if (isCancel) {
                    break;
                }
            }
        }
    }

    @Override
    public CaseSubsidy fetchAndUpdateBy(CaseSubsidy source) {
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

        Optional<CaseSubsidy> optionalTarget = getBaseRepository().findById(source.getId());
        if (optionalTarget.isPresent()) {
            CaseSubsidy target = optionalTarget.get();
            BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
            return target;
        }
        return null;
    }

    private void saveFiles(CaseSubsidy source) {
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
