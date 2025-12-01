package com.tist.bean;

import lombok.Data;

/**
 * 媒體檔
 */
@Data
public class MediaBean {
    private String date; // 轉存日期
    private String account; // 局號帳號
    private String personalId; // 身分證字號
    private Integer money; // 補助金額(多個月分要加總)
}
