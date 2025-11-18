package com.tist.service;

import com.tist.domain.Case;
import com.tist.domain.NewCase;
import com.tist.repository.CaseRepository;

/**
 * @author Adair
 */
public interface CaseService extends AbstractEntityService<Case, CaseRepository> {
    public Case copyFromNewCase(NewCase source);
}
