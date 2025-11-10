package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;

/**
 * 活動資訊 資料類別
 */
@Getter
public enum DataType implements Encodable {

    原始資料("Original"),
    更新資料("Updated");

    @NonNull
    private final String code;

    DataType(String code) {
        this.code = code;
    }
}
