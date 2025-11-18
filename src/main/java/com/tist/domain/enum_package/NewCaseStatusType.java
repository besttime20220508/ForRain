package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 申請階段
 *
 */
@Getter
@RequiredArgsConstructor
public enum NewCaseStatusType implements Encodable {
    申請("申請"),
    完成初審("完成初審"),
    完成審核("完成審核"),
    補件("補件"),
    退件("退件");

    @NonNull
    private final String code;
}
