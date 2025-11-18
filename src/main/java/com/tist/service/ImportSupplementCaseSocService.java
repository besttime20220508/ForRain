package com.tist.service;

import com.tist.domain.FileAttach;
import com.tist.domain.ImportSupplementCaseSoc;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportSupplementCaseSocRepository;

/**
 * @author Adair
 */
public interface ImportSupplementCaseSocService extends AbstractEntityService<ImportSupplementCaseSoc, ImportSupplementCaseSocRepository> {
    public void Import(Integer yyy, MonthType month, FileAttach file);
}
