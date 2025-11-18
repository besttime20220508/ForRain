package com.tist.service;

import com.tist.bean.Address;
import com.tist.domain.CountryCode;
import com.tist.domain.CountryType;
import com.tist.domain.Feature;
import com.tist.repository.CountryCodeRepository;

import java.util.List;
import java.util.Map;

public interface CountryCodeService extends SimpleAbstractEntityService<CountryCode, CountryCodeRepository>, ExportAbleService {
    List<CountryCode> findAll(String propertyName, Object value);

    CountryCode findByCode(String code);

    List<CountryCode> findByIdNotAndCode(String id, String code);

    List<CountryCode> findByParentCode(String code);

    List<Feature> findFeaturesByParentCode(String code);

    List<CountryCode> findByParentId(String parentId);

    List<Feature> findFeaturesByParentId(String parentId);

    List<CountryCode> findByParentIdOrderBySort(String parentId);

    List<Feature> findFeaturesByParentIdOrderBySort(String parentId);

    List<CountryCode> findByParentIdOrderBySortAsc(String parentId);

    List<Feature> findFeaturesByParentIdOrderBySortAsc(String parentId);

    List<CountryCode> findByType(CountryType type);

    List<Feature> findFeaturesByType(CountryType type);

    List<CountryCode> findByTypeOrderBySortAsc(CountryType type);

    List<Feature> findFeaturesByTypeOrderBySortAsc(CountryType type);

    Map<String, String> findMapByParentCode(String code);

    Map<String, Map<String, String>> findNestedMapByParentCode(String code);

    List<Map<String, String>> findNestedCodesByParentCode(String code);

    CountryCode findVillageByCode(String code);

    void initCache();

    Address parseAddress(String input);

    void clearCache();

    List<String> findNameByParentCode(String code);

    Map<String, String> getHsinchuTowns();
}
