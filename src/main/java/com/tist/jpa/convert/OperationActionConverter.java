package com.tist.jpa.convert;

import com.tist.domain.enum_package.OperationAction;

import javax.persistence.Converter;

@Converter(autoApply = true)
public class OperationActionConverter extends EncodableAttributeConverter<OperationAction> {

    public OperationActionConverter() {
        super(OperationAction.class);
    }
}