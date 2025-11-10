package com.tist.web.convert;

import org.apache.commons.lang3.StringUtils;
import org.springframework.core.convert.converter.Converter;

public class ThousandsDigitsToLongConverter implements Converter<String, Long> {

    public Long convert(String input) {
        if (StringUtils.isBlank(input)) {
            return null;
        }
        String cleanedValue = input.replaceAll(",", "");
        return Long.parseLong(cleanedValue);
    }

}
