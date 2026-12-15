package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo$As;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

public class AsPropertyTypeSerializer extends AsArrayTypeSerializer {
    protected final String _typePropertyName;

    public AsPropertyTypeSerializer(TypeIdResolver typeIdResolver, BeanProperty beanProperty, String text) {
        super(typeIdResolver, beanProperty);
        this._typePropertyName = text;
    }

    public AsPropertyTypeSerializer forProperty(BeanProperty beanProperty) {
        AsPropertyTypeSerializer asPropertyTypeSerializer;
        if (super._property == beanProperty) {
            asPropertyTypeSerializer = this;
        } else {
            asPropertyTypeSerializer = new AsPropertyTypeSerializer(super._idResolver, beanProperty, this._typePropertyName);
        }

        return asPropertyTypeSerializer;
    }

    public String getPropertyName() {
        return this._typePropertyName;
    }

    public JsonTypeInfo$As getTypeInclusion() {
        return JsonTypeInfo$As.PROPERTY;
    }
}
