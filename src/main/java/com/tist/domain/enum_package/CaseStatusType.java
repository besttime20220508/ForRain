package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 專案階段
 *
 */
@Getter
@RequiredArgsConstructor
public enum CaseStatusType implements Encodable {
    第一階段("第一階段"),
    第二階段("第二階段");

    @NonNull
    private final String code;
}
