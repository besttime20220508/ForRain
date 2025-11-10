package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 周一至周日
 *
 * @author MingYe
 */
@Getter
@RequiredArgsConstructor
public enum DayOfWeek implements Encodable {

    一("Mon", java.time.DayOfWeek.MONDAY),
    二("Tue", java.time.DayOfWeek.TUESDAY),
    三("Wed", java.time.DayOfWeek.WEDNESDAY),
    四("Thu", java.time.DayOfWeek.THURSDAY),
    五("Fri", java.time.DayOfWeek.FRIDAY),
    六("Sat", java.time.DayOfWeek.SATURDAY),
    日("Sun", java.time.DayOfWeek.SUNDAY);

    @NonNull
    private final String code;
    private final java.time.DayOfWeek javaDayOfWeek; // 對應標準 DayOfWeek

    // 建立對應表，方便查找
    private static final Map<java.time.DayOfWeek, DayOfWeek> JAVA_TO_CUSTOM_MAP =
            Arrays.stream(values()).collect(Collectors.toMap(DayOfWeek::getJavaDayOfWeek, e -> e));

    public static DayOfWeek fromJavaDayOfWeek(java.time.DayOfWeek javaDayOfWeek) {
        return JAVA_TO_CUSTOM_MAP.get(javaDayOfWeek);
    }
}
