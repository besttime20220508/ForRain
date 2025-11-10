package com.tist.jpa.convert;

import com.tist.domain.enum_package.ImportType;

import javax.persistence.Converter;

@Converter(autoApply = true)
public class ImportTypeConverter extends EncodableAttributeConverter<ImportType> {

    public ImportTypeConverter() {
        super(ImportType.class);
    }
}
