package com.tist.service;

import com.tist.domain.CaseSubsidy;
import com.tist.domain.CaseSubsidyRecord;
import com.tist.repository.CaseSubsidyRecordRepository;

/**
 * @author Adair
 */
public interface CaseSubsidyRecordService extends AbstractEntityService<CaseSubsidyRecord, CaseSubsidyRecordRepository> {
    public CaseSubsidyRecord copyFromCaseSubsidy(CaseSubsidy source);
}
