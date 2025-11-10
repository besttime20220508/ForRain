package com.tist.jpa.convert;

import com.tist.domain.enum_package.OperationMenu;

import javax.persistence.Converter;

@Converter(autoApply = true)
public class OperationMenuConverter extends EncodableAttributeConverter<OperationMenu> {

    public OperationMenuConverter() {
        super(OperationMenu.class);
    }
}