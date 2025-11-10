package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 處理情形
 *
 * @author Noel_Chen
 */
@Getter
@RequiredArgsConstructor
public enum ImportStatus implements Encodable {
    匯入中("process"),
    匯入完成("finish");

    @NonNull
    private String code;
}
