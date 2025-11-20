package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 匯入處室類型
 *
 * @author Adair
 */
@Getter
@RequiredArgsConstructor
public enum ImportUnitType implements Encodable {

    教育處("教育處"),
    社會處("社會處");

    @NonNull
    private String code;
}
