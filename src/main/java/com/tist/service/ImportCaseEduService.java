package com.tist.service;

import com.tist.domain.FileAttach;
import com.tist.domain.ImportCaseEdu;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportCaseEduRepository;

/**
 * @author Adair
 */
public interface ImportCaseEduService extends AbstractEntityService<ImportCaseEdu, ImportCaseEduRepository> {
    public void Import(Integer yyy, MonthType month, FileAttach file);
}
