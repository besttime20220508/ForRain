package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 案件子類型
 *
 */
@Getter
@RequiredArgsConstructor
public enum CaseSubType implements Encodable {
    一般案件("一般案件"),
    專案案件("專案案件"),
    檔案上傳("檔案上傳"),
    Mydata("Mydata");

    @NonNull
    private final String code;
}
