package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;

/**
 * 性別
 *
 * @author MingYe
 */
@Getter
@RequiredArgsConstructor
public enum Gender implements Encodable {

    男("M"),
    女("F"),
    其他("O");

    @NonNull
    private String code;

    public static Gender findGender(String source) {
        if (StringUtils.isEmpty(source)) {
            return null;
        } else {
            switch (source) {
                case "1":
                case "M":
                    return 男;
                case "2":
                case "F":
                    return 女;
                case "3":
                case "O":
                    return 其他;
                default:
                    return valueOf(source);
            }
        }
    }
}
