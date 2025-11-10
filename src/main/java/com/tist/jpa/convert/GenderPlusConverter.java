package com.tist.jpa.convert;

import com.tist.domain.enum_package.Gender;

import javax.persistence.Converter;

@Converter(autoApply = true)
public class GenderPlusConverter extends EncodableAttributeConverter<Gender> {
    public GenderPlusConverter() {
        super(Gender.class);
    }
}
