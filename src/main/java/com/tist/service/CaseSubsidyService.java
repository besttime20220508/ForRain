package com.tist.service;

import com.tist.domain.Case;
import com.tist.domain.CaseSubsidy;
import com.tist.repository.CaseSubsidyRepository;

/**
 * @author Adair
 */
public interface CaseSubsidyService extends AbstractEntityService<CaseSubsidy, CaseSubsidyRepository> {
    public CaseSubsidy copyFromCase(Case source);
    public void createReissuedCase();
}
