package com.tist.service;

import com.tist.domain.FileAttach;
import com.tist.domain.ImportApplyCaseSoc;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportApplyCaseSocRepository;

/**
 * @author Adair
 */
public interface ImportApplyCaseSocService extends AbstractEntityService<ImportApplyCaseSoc, ImportApplyCaseSocRepository> {
    public void Import(Integer yyy, MonthType month, FileAttach file);
}
