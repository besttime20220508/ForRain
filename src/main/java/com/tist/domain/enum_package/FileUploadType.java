package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * @author 柯伯昌
 */
@Getter
@RequiredArgsConstructor
public enum FileUploadType implements Encodable {

    ;

    @NonNull
    private final String code;
}
