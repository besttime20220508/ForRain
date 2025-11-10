package com.tist.jpa.convert;

import com.tist.domain.enum_package.MonthType;

import javax.persistence.Converter;

@Converter(autoApply = true)
public class MonthTypeConverter extends EncodableAttributeConverter<MonthType> {

    public MonthTypeConverter() {
        super(MonthType.class);
    }
}