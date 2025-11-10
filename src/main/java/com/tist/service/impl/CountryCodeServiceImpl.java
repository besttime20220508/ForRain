package com.tist.service.impl;

import com.tist.bean.QueryContext;
import com.tist.domain.CountryCode;
import com.tist.repository.CountryCodeRepository;
import com.tist.service.CountryCodeService;
import com.tist.service.ExportAbleService;
import com.tist.util.CrudServiceUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.*;

@Transactional
@Service("CountryCodeServiceImpl")
public class CountryCodeServiceImpl extends GenericCountryCodeServiceImpl<CountryCode, CountryCodeRepository> implements CountryCodeService, ExportAbleService {

    @Value("${city-code.taipei}")
    protected String taipeiCityCode;

    @Override
    public ResponseEntity<Resource> createExportResponseEntity(QueryContext queryContext) {
        return CrudServiceUtils.createExportExcelResponseEntity(queryContext, this, "country-code.xlsx");
    }

    @Override
    public List<CountryCode> findByParentIdOrderBySort(String parentId) {
        List<CountryCode> list = ((CountryCodeRepository) this.getBaseRepository()).findByParentIdOrderBySort(parentId);

        // 若 parentId 為 null，不再進行處理
        if (parentId == null) {
            return list;
        }

        // 用 repository 拿 parent Entity
        CountryCode parent = getBaseRepository().findById(parentId).orElse(null);

        if (parent != null && taipeiCityCode.equals(parent.getCode())) {
            List<String> customOrder = Arrays.asList(
                    "中正區", "大同區", "中山區", "松山區", "大安區", "萬華區",
                    "信義區", "士林區", "北投區", "內湖區", "南港區", "文山區"
            );

            list.sort(Comparator.comparing(cc -> {
                int index = customOrder.indexOf(cc.getName());
                return index != -1 ? index : Integer.MAX_VALUE;
            }));
        }
        return list;
    }

    /**
     * 台北市行政區
     */
    @Override
    @Cacheable(cacheNames = "country-code-service", key = "'taipei-towns'", sync = true)
    public Map<String, String> getTaipeiTowns() {
        Map<String, String> map = new LinkedHashMap<>();
        CountryCode taipei = findByCode(taipeiCityCode);

        List<CountryCode> children = new ArrayList<>(taipei.getChildren());

        // 自訂排序順序
        List<String> customOrder = Arrays.asList(
                "中正區", "大同區", "中山區", "松山區", "大安區", "萬華區",
                "信義區", "士林區", "北投區", "內湖區", "南港區", "文山區"
        );

        // 排序處理
        children.sort(Comparator.comparing(t -> {
            int index = customOrder.indexOf(t.getName());
            return index != -1 ? index : Integer.MAX_VALUE;
        }));

        for (CountryCode countryCode : children) {
            map.put(countryCode.getId(), countryCode.getName());
        }
        return map;
    }

}
