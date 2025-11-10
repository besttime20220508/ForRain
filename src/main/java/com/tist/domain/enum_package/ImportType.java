package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 匯入清冊類型
 *
 * @author Noel_Chen
 */
@Getter
@RequiredArgsConstructor
public enum ImportType implements Encodable {

    長者基本資料("elder-data"),
    帳號基本資料("user-data"),
    場勘紀錄("survey-record-data"),
    據點基本資料("station-data"),
    財產資料("property-inventory"),
    長青基本資料("evergreen-data");

    @NonNull
    private String code;
}
