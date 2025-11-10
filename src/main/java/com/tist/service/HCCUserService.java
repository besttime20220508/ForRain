package com.tist.service;

import com.tist.bean.MessageBean;
import com.tist.domain.HCCUser;
import com.tist.repository.HCCUserRepository;

import java.util.Map;

public interface HCCUserService extends AbstractEntityService<HCCUser, HCCUserRepository> {
    /**
     * 自然人憑證綁定
     *
     * @param bindingData Json格式的字串
     * @return 更新好資料的帳號
     */
    MessageBean bindCard(String bindingData);

    /**
     * 自然人憑證解綁
     *
     * @param hccUser 使用者
     * @return 更新好資料的帳號
     */
    MessageBean unBindCard(HCCUser hccUser);

    /**
     * 把前台傳進來的自然人憑證訊息轉成Map 供查詢用
     *
     * @param queryString 前台傳進來的自然人憑證訊息
     * @return QueryCondition
     */
    Map<String, Object> pinDataToQueryCondition(String queryString);

    /**
     * 健保卡綁定
     *
     * @param bindingData Json格式的字串
     * @return 更新好資料的帳號
     */
    MessageBean nhiCard(String bindingData);

    /**
     * 把前台傳進來的健保卡訊息轉成Map 供查詢用
     *
     * @param queryString 前台傳進來的健保卡訊息
     * @return QueryCondition
     */
    Map<String, Object> nhiDataToQueryCondition(String queryString);

    /**
     * 健保卡解綁
     *
     * @param hccUser 使用者
     * @return 更新好資料的帳號
     */
    MessageBean unNhiCard(HCCUser hccUser);
}
