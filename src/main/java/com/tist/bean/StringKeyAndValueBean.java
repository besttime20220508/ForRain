package com.tist.bean;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 單純拿來模擬Map<>給JPQL查詢轉換用
 */
@Data
@AllArgsConstructor
public class StringKeyAndValueBean {
    private String key;
    private String value;
}
