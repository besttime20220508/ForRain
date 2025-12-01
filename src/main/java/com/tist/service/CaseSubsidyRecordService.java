package com.tist.service;

import java.time.LocalDate;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import com.tist.domain.CaseSubsidy;
import com.tist.domain.CaseSubsidyRecord;
import com.tist.repository.CaseSubsidyRecordRepository;

/**
 * @author Adair
 */
public interface CaseSubsidyRecordService extends AbstractEntityService<CaseSubsidyRecord, CaseSubsidyRecordRepository> {
    public CaseSubsidyRecord copyFromCaseSubsidy(CaseSubsidy source);
    public void createMediaFile(List<CaseSubsidyRecord> list, LocalDate lockDate, HttpServletResponse response);
}
