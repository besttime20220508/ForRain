package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 申請審核
 *
 */
@Getter
@RequiredArgsConstructor
public enum ReviewType implements Encodable {
    核准("核准"),
    退件("退件");

    @NonNull
    private final String code;
}
