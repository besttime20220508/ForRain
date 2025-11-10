package com.tist.jpa.convert;

import com.tist.domain.enum_package.ImportStatus;

import javax.persistence.Converter;

@Converter(autoApply = true)
public class ImportStatusConverter extends EncodableAttributeConverter<ImportStatus> {

    public ImportStatusConverter() {
        super(ImportStatus.class);
    }
}