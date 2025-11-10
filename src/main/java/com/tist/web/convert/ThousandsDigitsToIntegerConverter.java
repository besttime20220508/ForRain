package com.tist.web.convert;

import org.apache.commons.lang3.StringUtils;
import org.springframework.core.convert.converter.Converter;

public class ThousandsDigitsToIntegerConverter implements Converter<String, Integer> {

    public Integer convert(String input) {
        if (StringUtils.isBlank(input)) {
            return null;
        }
        String cleanedValue = input.replaceAll(",", "");
        return Integer.parseInt(cleanedValue);
    }

}
