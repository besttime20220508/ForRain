package com.tist.service;

import com.tist.domain.FileAttach;
import com.tist.domain.ImportHouseholdRegistrationEdu;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportHouseholdRegistrationEduRepository;

/**
 * @author Adair
 */
public interface ImportHouseholdRegistrationEduService extends AbstractEntityService<ImportHouseholdRegistrationEdu, ImportHouseholdRegistrationEduRepository> {
    public void Import(Integer yyy, MonthType month, FileAttach file);
}
