package com.tist.service.impl;

import com.tist.bean.MediaBean;
import com.tist.bean.MessageBean;
import com.tist.config.TistAdminConfig;
import com.tist.domain.AbstractEntity_;
import com.tist.domain.CaseSubsidy;
import com.tist.domain.CaseSubsidyRecord;
import com.tist.repository.CaseSubsidyRecordRepository;
import com.tist.service.CaseSubsidyRecordService;
import com.tist.service.FileAttachService;
import com.tist.util.DateUtils;

import lombok.extern.slf4j.Slf4j;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.*;
import java.io.*;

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
            "lockedDate",
            "appropriationDate",
            "caseData",
            "caseSubsidyData"
        };
        CaseSubsidyRecord target = new CaseSubsidyRecord();
        BeanUtils.copyProperties(source, target, properties);
        target.setCaseData(source.getCaseData());
        target.setCaseSubsidyData(source);
        return target;
    }

    /**
     * 產媒體檔
     */
    @Override
    public void createMediaFile(List<CaseSubsidyRecord> list, LocalDate lockDate, HttpServletResponse response) {
        response.setContentType("text/plain");
        response.setHeader("Content-Disposition", "attachment; filename=postMedia.txt");

        // 同main的detail加總金額
        Map<CaseSubsidyRecord, Integer> allotMoneyMap = new HashMap<>();
        for (CaseSubsidyRecord detail : list) {
            Integer allotMoneySum = detail.getAmount() == null ? null : Math.toIntExact(detail.getAmount());
            allotMoneyMap.put(detail, allotMoneySum);
        }

        List<MediaBean> mediaBeans = new ArrayList<>();
        for (Map.Entry<CaseSubsidyRecord, Integer> entry : allotMoneyMap.entrySet()) {
            MediaBean bean = new MediaBean();
            bean.setDate(DateUtils.format(lockDate));
            bean.setPersonalId(entry.getKey().getPaymentIdNumber());
            bean.setMoney(entry.getValue());
            bean.setAccount(entry.getKey().getPostOfficeNumber() + entry.getKey().getPostOfficeAccount());
            mediaBeans.add(bean);
        }

        try (OutputStream output = response.getOutputStream();
                Writer writer = new BufferedWriter(new OutputStreamWriter(output, StandardCharsets.UTF_8))) {
            response.setContentType("text/plain");
            response.setHeader("Content-Disposition",
                    "attachment; filename=postMedia.txt");
            String monthCode = switchLockDate(lockDate);
            String CDRolloverDate = DateUtils.format(lockDate, DateUtils.EEEMMDD);
            for (MediaBean bean : mediaBeans) {
                writer.write(
                        String.format(POST_DATA,
                                CDRolloverDate,
                                bean.getAccount(),
                                bean.getPersonalId(),
                                bean.getMoney(),
                                monthCode)
                );
            }
            response.flushBuffer();
        } catch (IOException e) {
            log.error(e.getLocalizedMessage());
        }
    }
    
    /**
     * %s 轉存日期 EEEMMDD
     * %s 帳號 14碼
     * %s 身分證號
     * %08d 金額整數部分
     * %s 月份編號
     */
    private static final String POST_DATA = "0330061066      99935677%s%s%s%08d00%s\r\n";
    
    /**
     * 月份代碼轉換
     *
     * <p>
     * 實際代碼為
     * 1月:369, 2月:370, 3月:371, 4月:372, 5月:373, 6月:374,
     * 7月:375, 8月:376, 9月:377, 10月:378, 11月:379, 12月:380
     * </p>
     * <p>
     * 但實際上是發放當月，補助(鎖帳)上個月，需預扣一個月
     * </p>
     *
     * @return code
     */
    private String switchLockDate(LocalDate localDate) {
        switch (localDate.getMonthValue()) {
            case 1:
                return "380";
            case 2:
                return "369";
            case 3:
                return "370";
            case 4:
                return "371";
            case 5:
                return "372";
            case 6:
                return "373";
            case 7:
                return "374";
            case 8:
                return "375";
            case 9:
                return "376";
            case 10:
                return "377";
            case 11:
                return "378";
            case 12:
                return "379";
        }
        return null;
    }

    @Override
    public CaseSubsidyRecord fetchAndUpdateBy(CaseSubsidyRecord source) {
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
