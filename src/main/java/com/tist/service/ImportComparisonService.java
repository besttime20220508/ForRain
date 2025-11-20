package com.tist.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.ImportComparison;
import com.tist.domain.enum_package.MonthType;
import com.tist.repository.ImportComparisonRepository;

/**
 * @author Adair
 */
public interface ImportComparisonService extends AbstractEntityService<ImportComparison, ImportComparisonRepository> {
    void initData(Integer yyy, MonthType month);
}
