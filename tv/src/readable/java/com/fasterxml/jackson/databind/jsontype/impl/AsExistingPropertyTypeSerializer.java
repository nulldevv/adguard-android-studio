package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo$As;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

public class AsExistingPropertyTypeSerializer extends AsPropertyTypeSerializer {
    public AsExistingPropertyTypeSerializer(TypeIdResolver typeIdResolver, BeanProperty beanProperty, String text) {
        super(typeIdResolver, beanProperty, text);
    }

    public AsExistingPropertyTypeSerializer forProperty(BeanProperty beanProperty) {
        AsExistingPropertyTypeSerializer asExistingPropertyTypeSerializer;
        if (super._property == beanProperty) {
            asExistingPropertyTypeSerializer = this;
        } else {
            asExistingPropertyTypeSerializer = new AsExistingPropertyTypeSerializer(super._idResolver, beanProperty, super._typePropertyName);
        }

        return asExistingPropertyTypeSerializer;
    }

    public JsonTypeInfo$As getTypeInclusion() {
        return JsonTypeInfo$As.EXISTING_PROPERTY;
    }
}
