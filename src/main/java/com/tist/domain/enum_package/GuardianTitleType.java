package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 監護人 - 稱謂
 *
 */
@Getter
@RequiredArgsConstructor
public enum GuardianTitleType implements Encodable {
    父親("父親"),
    母親("母親"),
    監護人("監護人");

    @NonNull
    private final String code;
}
