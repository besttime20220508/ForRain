package com.tist.util;

import org.apache.commons.lang3.StringUtils;

import java.time.*;
import java.time.chrono.MinguoChronology;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class DateUtils {
    public static final String EEEMMDD_SAY = "\\d{3}年\\d{1,2}月\\d{1,2}日";
    public static final String EEEMMDD_SAY_BR = "-\\d{3}年\\d{1,2}月\\d{1,2}日";
    public static final String EEEMMDD_KKMM_SAY = "\\d{3}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分";
    public static final String EEEMMDD_KKMM_SAY_BR = "-\\d{3}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分";
    public static final String YYYYMMDD_KKMMSS_SAY = "\\d{4}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分\\d{1,2}秒";
    public static final String YYYYMMDD_KKMM_SAY = "\\d{4}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分";
    public static final String YYYYMMDD_SAY = "\\d{4}年\\d{1,2}月\\d{1,2}日";
    public static final String YYYYMMDD_KKMMSS_ISO = "\\d{4}-\\d{1,2}-\\d{1,2}T\\d{1,2}:\\d{1,2}:\\d{1,2}";
    public static final String YYYYMMDD_KKMMSS_DASH = "\\d{4}-\\d{1,2}-\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}";
    public static final String EEEMMDD_KKMMSS_LONG = "\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}";
    public static final String EEEMMDD_KKMMSS_LONG_BR = "-\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}";
    public static final String EEEMMDDKKMMSS_LONG = "\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}:\\d{2}";
    public static final String EEEMMDDKKMMSS_LONG_BR = "-\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}:\\d{2}";
    public static final String EEEMMDD_KKMM_LONG = "\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}";
    public static final String EEEMMDD_KKMM_LONG_BR = "-\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}";
    public static final String YYYYMMDD_KKMM_LONG = "\\d{4}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}";
    public static final String YYYYMMDD_KKMM_DASH = "\\d{4}-\\d{1,2}-\\d{1,2} \\d{1,2}:\\d{1,2}";
    public static final String EEEMMDDKKMM_LONG = "\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}";
    public static final String EEEMMDDKKMM_LONG_BR = "-\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}";
    public static final String YYYYMMDD_LONG = "\\d{4}/\\d{1,2}/\\d{1,2}";
    public static final String YYYYMMDD_DASH = "\\d{4}-\\d{1,2}-\\d{1,2}";
    public static final String EEEMMDD_LONG = "\\d{3}/\\d{1,2}/\\d{1,2}";
    public static final String EEEMMDD_LONG_BR = "-\\d{3}/\\d{1,2}/\\d{1,2}";
    public static final String EEEMMDDKKMMSS_COLON = "\\d{9}:\\d{2}:\\d{2}";
    public static final String EEEMMDDKKMMSS_COLON_BR = "-\\d{9}:\\d{2}:\\d{2}";
    public static final String EEEMMDDKKMM_COLON = "\\d{9}:\\d{2}";
    public static final String EEEMMDDKKMM_COLON_BR = "-\\d{9}:\\d{2}";
    public static final String YYYYMMDDKKMMSS = "\\d{14}";
    public static final String EEEMMDDKKMMSS = "\\d{13}";
    public static final String EEEMMDDKKMMSS_BR = "-\\d{13}";
    public static final String EEEMMDDKKMM = "\\d{11}";
    public static final String EEEMMDDKKMM_BR = "-\\d{11}";
    public static final String YYYYMMDD = "\\d{8}";
    public static final String EEEMMDD = "\\d{7}";
    public static final String EEEMMDD_BR = "-\\d{7}";
    public static final String EEEMM = "\\d{5}";
    public static final String EEEMM_BR = "-\\d{5}";
    public static final String EEEMM_SAY = "\\d{3}年\\d{1,2}月";
    public static final String EEEMM_SAY_BR = "-\\d{3}年\\d{1,2}月";
    public static final String KKMM = "\\d{4}";
    public static final String KKMM_COLON = "\\d{1,2}:\\d{1,2}";
    public static final String EEE = "\\d{3}";
    public static final String EEE_BR = "-\\d{3}";
    public static final String DDMYY_SAY = "\\d{2}-\\d{1,2}月-\\d{2}";
    private static final Map<String, DateTimeFormatter> FORMATS = new HashMap();
    private static final Map<String, DateTimeFormatter> OUTPUT_FORMATS = new HashMap();

    private DateUtils() {
    }

    private static DateTimeFormatter createMinguoFormatter(String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern, Locale.TAIWAN);
        return formatter.withChronology(MinguoChronology.INSTANCE);
    }

    private static DateTimeFormatter createMinguoMidnightFormatter(String pattern) {
        DateTimeFormatterBuilder builder = new DateTimeFormatterBuilder();
        return builder.appendPattern(pattern).parseDefaulting(ChronoField.HOUR_OF_DAY, 0L).parseDefaulting(ChronoField.MINUTE_OF_HOUR, 0L).parseDefaulting(ChronoField.SECOND_OF_MINUTE, 0L).toFormatter(Locale.TAIWAN).withChronology(MinguoChronology.INSTANCE);
    }

    private static DateTimeFormatter createFormatter(String pattern) {
        return DateTimeFormatter.ofPattern(pattern, Locale.TAIWAN);
    }

    private static DateTimeFormatter createMidnightFormatter(String pattern) {
        DateTimeFormatterBuilder builder = new DateTimeFormatterBuilder();
        return builder.appendPattern(pattern).parseDefaulting(ChronoField.HOUR_OF_DAY, 0L).parseDefaulting(ChronoField.MINUTE_OF_HOUR, 0L).parseDefaulting(ChronoField.SECOND_OF_MINUTE, 0L).toFormatter(Locale.TAIWAN);
    }

    public static LocalDate parseRocDate(String rocDate) {
        if (StringUtils.isEmpty(rocDate)) return null;

        String[] parts = rocDate.split("/");
        int year = Integer.parseInt(parts[0]) + 1911;
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);

        return LocalDate.of(year, month, day);
    }

    
    public static LocalDate parseDate(String rocDate) {
        if (StringUtils.isEmpty(rocDate)) return null;

        String[] parts = rocDate.split("/");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);

        return LocalDate.of(year, month, day);
    }

    public static LocalDate parseLocalDate(String dateString) {
        LocalDate date = null;
        if (StringUtils.isEmpty(dateString)) {
            return date;
        } else {
            boolean isBR = dateString.startsWith("-");
            if (isBR) {
                dateString = dateString.substring(1);
            }

            for (String regexp : FORMATS.keySet()) {
                if (dateString.matches(regexp)) {
                    date = parseLocalDate(dateString, regexp);
                    break;
                }
            }

            if (isBR) {
                int offset = date.getYear() - 1911;
                date = date.withYear(1912 - offset);
            }

            return date;
        }
    }

    public static LocalDateTime parseLocalDateTime(String dateString) {
        LocalDateTime dateTime = null;
        if (StringUtils.isEmpty(dateString)) {
            return dateTime;
        } else {
            boolean isBR = dateString.startsWith("-");
            if (isBR) {
                dateString = dateString.substring(1);
            }

            for (String regexp : FORMATS.keySet()) {
                if (dateString.matches(regexp)) {
                    dateTime = parseLocalDateTime(dateString, regexp);
                    break;
                }
            }

            if (isBR) {
                int offset = dateTime.getYear() - 1911;
                dateTime = dateTime.withYear(1912 - offset);
            }

            return dateTime;
        }
    }

    public static LocalTime parseLocalTime(String timeString) {
        LocalTime time = null;
        if (StringUtils.isEmpty(timeString)) {
            return time;
        } else {
            for (String regexp : FORMATS.keySet()) {
                if (timeString.matches(regexp)) {
                    time = parseLocalTime(timeString, regexp);
                    break;
                }
            }

            return time;
        }
    }

    public static LocalDate parseLocalDate(String dateString, String format) {
        return LocalDate.parse(dateString, (DateTimeFormatter) FORMATS.get(format));
    }

    public static LocalDateTime parseLocalDateTime(String dateString, String format) {
        return (LocalDateTime) ((DateTimeFormatter) FORMATS.get(format)).parse(dateString, LocalDateTime::from);
    }

    public static LocalTime parseLocalTime(String timeString, String format) {
        return (LocalTime) ((DateTimeFormatter) FORMATS.get(format)).parse(timeString, LocalTime::from);
    }

    public static String format(Object obj, String format) {
        return null != obj && obj instanceof TemporalAccessor ? format((TemporalAccessor) obj, format) : "";
    }

    public static <T extends TemporalAccessor> String format(T t, String format) {
        DateTimeFormatter formatter = OUTPUT_FORMATS.containsKey(format) ? (DateTimeFormatter) OUTPUT_FORMATS.get(format) : (DateTimeFormatter) FORMATS.get(format);
        if (null == formatter) {
            throw new RuntimeException(String.format("Invalid format:%s", format));
        } else {
            return formatter.format(t);
        }
    }

    public static DateTimeFormatter getFormatter(String format) {
        return (DateTimeFormatter) FORMATS.get(format);
    }

    public static String format(LocalDate date) {
        return format((TemporalAccessor) date, "\\d{3}/\\d{1,2}/\\d{1,2}");
    }

    public static String format(LocalDateTime dateTime) {
        return format((TemporalAccessor) dateTime, "\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}");
    }

    public static String format(LocalTime time) {
        return format((TemporalAccessor) time, "\\d{1,2}:\\d{1,2}");
    }

    public static Date asDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
    }

    public static Date asDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    public static LocalDate asLocalDate(Date date) {
        return Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public static LocalDateTime asLocalDateTime(Date date) {
        return Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    static {
        FORMATS.put("\\d{4}/\\d{1,2}/\\d{1,2}", createMidnightFormatter("yyyy/M/d"));
        FORMATS.put("\\d{4}-\\d{1,2}-\\d{1,2}", createFormatter("yyyy-M-d"));
        FORMATS.put("\\d{8}", createMidnightFormatter("yyyyMMdd"));
        FORMATS.put("\\d{4}-\\d{1,2}-\\d{1,2}T\\d{1,2}:\\d{1,2}:\\d{1,2}", createFormatter("yyyy-M-d'T'k:m:s"));
        FORMATS.put("\\d{4}-\\d{1,2}-\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}", createFormatter("yyyy-M-d k:m:s"));
        FORMATS.put("\\d{4}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}", createFormatter("yyyy/M/d k:m"));
        FORMATS.put("\\d{4}-\\d{1,2}-\\d{1,2} \\d{1,2}:\\d{1,2}", createFormatter("yyyy-M-d k:m"));
        FORMATS.put("\\d{14}", createFormatter("yyyyMMddkkmmss"));
        FORMATS.put("\\d{4}年\\d{1,2}月\\d{1,2}日", createFormatter("yyyy年M月d日"));
        FORMATS.put("\\d{4}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分", createFormatter("yyyy年M月d日 k時m分"));
        FORMATS.put("\\d{4}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分\\d{1,2}秒", createFormatter("yyyy年M月d日 k時m分s秒"));
        FORMATS.put("\\d{3}/\\d{1,2}/\\d{1,2}", createMinguoMidnightFormatter("yyy/M/d"));
        FORMATS.put("-\\d{3}/\\d{1,2}/\\d{1,2}", createMinguoMidnightFormatter("yyy/M/d"));
        FORMATS.put("\\d{7}", createMinguoMidnightFormatter("yyyMMdd"));
        FORMATS.put("-\\d{7}", createMinguoMidnightFormatter("-yyyMMdd"));
        FORMATS.put("\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}", createMinguoFormatter("yyy/M/dkk:mm"));
        FORMATS.put("-\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}", createMinguoFormatter("-yyy/M/dkk:mm"));
        FORMATS.put("\\d{3}年\\d{1,2}月\\d{1,2}日", createMinguoMidnightFormatter("yyy年M月d日"));
        FORMATS.put("-\\d{3}年\\d{1,2}月\\d{1,2}日", createMinguoMidnightFormatter("-yyy年M月d日"));
        FORMATS.put("\\d{3}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分", createMinguoFormatter("yyy年M月d日 k時m分"));
        FORMATS.put("-\\d{3}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分", createMinguoFormatter("-yyy年M月d日 k時m分"));
        FORMATS.put("\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}", createMinguoFormatter("yyy/M/d k:m:s"));
        FORMATS.put("-\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}", createMinguoFormatter("-yyy/M/d k:m:s"));
        FORMATS.put("\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}:\\d{2}", createMinguoFormatter("yyy/M/dkk:mm:ss"));
        FORMATS.put("-\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}:\\d{2}", createMinguoFormatter("-yyy/M/dkk:mm:ss"));
        FORMATS.put("\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}", createMinguoFormatter("yyy/M/d k:m"));
        FORMATS.put("-\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}", createMinguoFormatter("-yyy/M/d k:m"));
        FORMATS.put("\\d{9}:\\d{2}:\\d{2}", createMinguoFormatter("yyyMMddkk:mm:ss"));
        FORMATS.put("-\\d{9}:\\d{2}:\\d{2}", createMinguoFormatter("-yyyMMddkk:mm:ss"));
        FORMATS.put("\\d{9}:\\d{2}", createMinguoFormatter("yyyMMddkk:mm"));
        FORMATS.put("-\\d{9}:\\d{2}", createMinguoFormatter("-yyyMMddkk:mm"));
        FORMATS.put("\\d{13}", createMinguoFormatter("yyyMMddkkmmss"));
        FORMATS.put("-\\d{13}", createMinguoFormatter("-yyyMMddkkmmss"));
        FORMATS.put("\\d{11}", createMinguoFormatter("yyyMMddkkmm"));
        FORMATS.put("-\\d{11}", createMinguoFormatter("-yyyMMddkkmm"));
        FORMATS.put("\\d{5}", createMinguoMidnightFormatter("yyyMM"));
        FORMATS.put("-\\d{5}", createMinguoMidnightFormatter("-yyyMM"));
        FORMATS.put("\\d{3}", createMinguoFormatter("yyy"));
        FORMATS.put("-\\d{3}", createMinguoFormatter("-yyy"));
        FORMATS.put("\\d{2}-\\d{1,2}月-\\d{2}", createFormatter("dd-M月-yy"));
        FORMATS.put("\\d{4}", createFormatter("kkmm"));
        FORMATS.put("\\d{1,2}:\\d{1,2}", createFormatter("k:m"));
        OUTPUT_FORMATS.put("\\d{4}-\\d{1,2}-\\d{1,2}T\\d{1,2}:\\d{1,2}:\\d{1,2}", createFormatter("yyyy-MM-dd'T'kk:mm:ss"));
        OUTPUT_FORMATS.put("\\d{4}-\\d{1,2}-\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}", createFormatter("yyyy-MM-dd kk:mm:ss"));
        OUTPUT_FORMATS.put("\\d{4}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}", createFormatter("yyyy/MM/dd kk:mm"));
        OUTPUT_FORMATS.put("\\d{4}-\\d{1,2}-\\d{1,2} \\d{1,2}:\\d{1,2}", createFormatter("yyyy-MM-dd kk:mm"));
        OUTPUT_FORMATS.put("\\d{4}/\\d{1,2}/\\d{1,2}", createMidnightFormatter("yyyy/MM/dd"));
        OUTPUT_FORMATS.put("\\d{4}-\\d{1,2}-\\d{1,2}", createFormatter("yyyy-MM-dd"));
        OUTPUT_FORMATS.put("\\d{4}年\\d{1,2}月\\d{1,2}日", createFormatter("yyyy年M月d日"));
        OUTPUT_FORMATS.put("\\d{4}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分", createFormatter("yyyy年M月d日 k時m分"));
        OUTPUT_FORMATS.put("\\d{4}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分\\d{1,2}秒", createFormatter("yyyy年M月d日 k時m分s秒"));
        OUTPUT_FORMATS.put("\\d{3}年\\d{1,2}月\\d{1,2}日", createMinguoMidnightFormatter("yyy年MM月dd日"));
        OUTPUT_FORMATS.put("-\\d{3}年\\d{1,2}月\\d{1,2}日", createMinguoMidnightFormatter("-yyy年MM月dd日"));
        OUTPUT_FORMATS.put("\\d{3}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分", createMinguoFormatter("yyy年MM月dd日 kk時mm分"));
        OUTPUT_FORMATS.put("-\\d{3}年\\d{1,2}月\\d{1,2}日 \\d{1,2}時\\d{1,2}分", createMinguoFormatter("-yyy年MM月dd日 kk時mm分"));
        OUTPUT_FORMATS.put("\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}", createMinguoFormatter("yyy/MM/dd kk:mm:ss"));
        OUTPUT_FORMATS.put("-\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}:\\d{1,2}", createMinguoFormatter("-yyy/MM/dd kk:mm:ss"));
        OUTPUT_FORMATS.put("\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}:\\d{2}", createMinguoFormatter("yyy/MM/ddkk:mm:ss"));
        OUTPUT_FORMATS.put("-\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}:\\d{2}", createMinguoFormatter("-yyy/MM/ddkk:mm:ss"));
        OUTPUT_FORMATS.put("\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}", createMinguoFormatter("yyy/MM/dd kk:mm"));
        OUTPUT_FORMATS.put("-\\d{3}/\\d{1,2}/\\d{1,2} \\d{1,2}:\\d{1,2}", createMinguoFormatter("-yyy/MM/dd kk:mm"));
        OUTPUT_FORMATS.put("\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}", createMinguoFormatter("yyy/MM/ddkk:mm"));
        OUTPUT_FORMATS.put("-\\d{3}/\\d{1,2}/\\d{1,2}\\d{2}:\\d{2}", createMinguoFormatter("-yyy/MM/ddkk:mm"));
        OUTPUT_FORMATS.put("\\d{3}年\\d{1,2}月", createMinguoMidnightFormatter("yyy年MM月"));
        OUTPUT_FORMATS.put("-\\d{3}年\\d{1,2}月", createMinguoMidnightFormatter("-yyy年MM月"));
        OUTPUT_FORMATS.put("\\d{3}/\\d{1,2}/\\d{1,2}", createMinguoMidnightFormatter("yyy/MM/dd"));
        OUTPUT_FORMATS.put("-\\d{3}/\\d{1,2}/\\d{1,2}", createMinguoMidnightFormatter("-yyy/MM/dd"));
        OUTPUT_FORMATS.put("\\d{1,2}:\\d{1,2}", createFormatter("kk:mm"));
    }
}
