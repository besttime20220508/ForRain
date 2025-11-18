package com.tist.service;

import com.tist.domain.FileAttach;
import com.tist.domain.ImportHouseholdRegistrationSoc;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportHouseholdRegistrationSocRepository;

/**
 * @author Adair
 */
public interface ImportHouseholdRegistrationSocService extends AbstractEntityService<ImportHouseholdRegistrationSoc, ImportHouseholdRegistrationSocRepository> {
    public void Import(Integer yyy, MonthType month, FileAttach file);
}
