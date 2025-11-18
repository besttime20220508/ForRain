package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 案件類型
 *
 */
@Getter
@RequiredArgsConstructor
public enum CaseType implements Encodable {
    中央案件("中央案件"),
    紙本案件("紙本案件"),
    線上申請("線上申請");

    @NonNull
    private final String code;
}
