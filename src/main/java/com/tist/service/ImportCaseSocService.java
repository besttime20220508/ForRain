package com.tist.service;

import com.tist.domain.FileAttach;
import com.tist.domain.ImportCaseSoc;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportCaseSocRepository;

/**
 * @author Adair
 */
public interface ImportCaseSocService extends AbstractEntityService<ImportCaseSoc, ImportCaseSocRepository> {
    public void Import(Integer yyy, MonthType month, FileAttach file);
}
