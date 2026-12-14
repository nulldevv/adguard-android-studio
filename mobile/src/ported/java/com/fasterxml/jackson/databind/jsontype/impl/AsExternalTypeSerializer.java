package com.fasterxml.jackson.databind.jsontype.impl;

/** AsExternalTypeSerializer.java */
public class AsExternalTypeSerializer extends com.fasterxml.jackson.databind.jsontype.impl.TypeSerializerBase {
    protected final String _typePropertyName;

    public AsExternalTypeSerializer(com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver, com.fasterxml.jackson.databind.BeanProperty beanProperty, String text) {
        super(typeIdResolver, beanProperty);
        this._typePropertyName = text;
    }

    public final void _writeArrayPrefix(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        jsonGenerator.writeStartArray();
    }

    public final void _writeArraySuffix(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        jsonGenerator.writeEndArray();
        if (text == null) {
            return;
        }
        String text2 = this._typePropertyName;
        jsonGenerator.writeStringField(text2, text);
    }

    public final void _writeObjectPrefix(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        jsonGenerator.writeStartObject();
    }

    public final void _writeObjectSuffix(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        jsonGenerator.writeEndObject();
        if (text == null) {
            return;
        }
        String text2 = this._typePropertyName;
        jsonGenerator.writeStringField(text2, text);
    }

    public final void _writeScalarPrefix(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {

    }

    public final void _writeScalarSuffix(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        if (text == null) {
            return;
        }
        String text2 = this._typePropertyName;
        jsonGenerator.writeStringField(text2, text);
    }

    public com.fasterxml.jackson.databind.jsontype.TypeSerializer forProperty(com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.jsontype.impl.AsExternalTypeSerializer asExternalTypeSerializer = this.forPropertyTyped(beanProperty);
        return asExternalTypeSerializer;
    }

    public com.fasterxml.jackson.databind.jsontype.impl.AsExternalTypeSerializer forPropertyTyped(com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.BeanProperty beanProperty2 = this._property;
        if (beanProperty2 != beanProperty) {
            com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver = this._idResolver;
            String text = this._typePropertyName;
            return new com.fasterxml.jackson.databind.jsontype.impl.AsExternalTypeSerializer(typeIdResolver, beanProperty, text);
        }
        return this;
    }

    public String getPropertyName() {
        return this._typePropertyName;
    }

    public com.fasterxml.jackson.annotation.JsonTypeInfo$As getTypeInclusion() {
        return com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXTERNAL_PROPERTY;
    }
}
