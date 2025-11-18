package com.tist.service;

import com.tist.domain.FileAttach;
import com.tist.domain.ImportGuardianEdu;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportGuardianEduRepository;

/**
 * @author Adair
 */
public interface ImportGuardianEduService extends AbstractEntityService<ImportGuardianEdu, ImportGuardianEduRepository> {
    public void Import(Integer yyy, MonthType month, FileAttach file);
}
