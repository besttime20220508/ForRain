package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 匯入清冊類型
 *
 * @author Adair
 */
@Getter
@RequiredArgsConstructor
public enum ImportType implements Encodable {

    申請資料社("申請資料社"),
    托補資料社("托補資料社"),
    發放資料社("發放資料社"),
    發放資料教("發放資料教"),
    戶政資料匯出匯入社("戶政資料匯出匯入社"),
    戶政資料匯出匯入教("戶政資料匯出匯入教"),
    監護人清單匯入教("監護人清單匯入教");

    @NonNull
    private String code;
}
