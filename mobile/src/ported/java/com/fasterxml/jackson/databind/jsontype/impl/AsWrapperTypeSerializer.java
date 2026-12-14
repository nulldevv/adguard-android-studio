package com.fasterxml.jackson.databind.jsontype.impl;

/** AsWrapperTypeSerializer.java */
public class AsWrapperTypeSerializer extends com.fasterxml.jackson.databind.jsontype.impl.TypeSerializerBase {
    public AsWrapperTypeSerializer(com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        super(typeIdResolver, beanProperty);
    }

    public String _validTypeId(String text) {
        return com.fasterxml.jackson.databind.util.ClassUtil.nonNullString(text);
    }

    public final void _writeTypeId(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        if (text == null) {
            return;
        }
        jsonGenerator.writeTypeId((Object) text);
    }

    public com.fasterxml.jackson.databind.jsontype.TypeSerializer forProperty(com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeSerializer asWrapperTypeSerializer = this.forPropertyTyped(beanProperty);
        return asWrapperTypeSerializer;
    }

    public com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeSerializer forPropertyTyped(com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.BeanProperty beanProperty2 = this._property;
        if (beanProperty2 != beanProperty) {
            com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver = this._idResolver;
            return new com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeSerializer(typeIdResolver, beanProperty);
        }
        return this;
    }

    public com.fasterxml.jackson.annotation.JsonTypeInfo$As getTypeInclusion() {
        return com.fasterxml.jackson.annotation.JsonTypeInfo$As.WRAPPER_OBJECT;
    }
}
