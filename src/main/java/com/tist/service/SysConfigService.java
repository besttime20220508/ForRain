package com.tist.service;

import com.tist.bean.FlatSysConfig;
import com.tist.bean.tree.Node;
import com.tist.domain.Feature;
import com.tist.domain.SysConfig;
import com.tist.repository.SysConfigRepository;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface SysConfigService extends NodeService<SysConfig, SysConfigRepository> {
    List<Feature> findFeaturesByParentIsNullOrderBySortAsc();

    List<SysConfig> findByParentNoOrderBySortAsc(String no);

    Map<String, List<SysConfig>> findByParentNosOrderBySortAsc(Collection<String> nos);

    List<Feature> findFeaturesByParentNoOrderBySortAsc(String no);

    Map<String, List<Feature>> findFeaturesByParentNosOrderBySortAsc(Collection<String> nos);

    Map<String, String> findMapByParentNo(String no);

    SysConfig findOneByParentAndNo(SysConfig parent, String no);

    SysConfig findOneByParentNoAndNo(String parentNo, String no);

    List<SysConfig> findAllByParentNoLike(String no);

    List<Feature> findFeatureByParentNoLike(String no);

    List<SysConfig> findAllByParentsNo(String grandparentNo, String parentNo);

    SysConfig findByParentNoAndKeyword(String parentNo, String keyword);

    List<SysConfig> findAllByParentNoAndKeywords(String parentNo, List<String> keywords);

    List<SysConfig> findAllByParentNoAndKeywords(String parentNo, String keywords);

    List<SysConfig> findAllByParentNoStartWithAndKeywords(String parentNo, List<String> keywords);

    List<SysConfig> findAllByParentNoStartWithAndKeywords(String parentNo, String keywords);

    List<Node> findAllNodes();

    List<SysConfig> findAllByParentNoAndCode1OrderBySortAsc(String parentNo, String code1);

    List<Feature> findByParentNoAndCode1OrderBySortAsc(String parentNo, String code1);

    List<FlatSysConfig> findFlatsByParentNo(String parentNo);

    Map<String, List<FlatSysConfig>> findFlatMapByParentNos(Collection<String> parentNos);
}
