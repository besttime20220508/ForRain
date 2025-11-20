package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 補助狀態
 *
 */
@Getter
@RequiredArgsConstructor
public enum CaseSubsidyType implements Encodable {
    未發放("未發放"),
    已發放("已發放"),
    已補發("已補發");

    @NonNull
    private final String code;
}
