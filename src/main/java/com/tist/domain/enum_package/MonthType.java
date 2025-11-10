package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 月份
 *
 * @author MingYe
 */
@Getter
@RequiredArgsConstructor
public enum MonthType implements Encodable {

    一月("1月"),
    二月("2月"),
    三月("3月"),
    四月("4月"),
    五月("5月"),
    六月("6月"),
    七月("7月"),
    八月("8月"),
    九月("9月"),
    十月("10月"),
    十一月("11月"),
    十二月("12月");

    @NonNull
    private final String code;

    /**
     * 取得對應的數字月份 (1-12)
     */
    public int getValue() {
        return ordinal() + 1; // `ordinal()` 會回傳 0-11，因此 +1 變成 1-12
    }

    /**
     * start 0 end 11
     */
    public static MonthType getMonthTypeByInt(int value) {
        return MonthType.values()[value];
    }

    public static MonthType fromCode(String code) {
        for (MonthType month : MonthType.values()) {
            if (month.code.equals(code)) {
                return month;
            }
        }
        return null;
    }
}
