package com.fasterxml.jackson.databind.jsontype.impl;

/** TypeSerializerBase.java */
public abstract class TypeSerializerBase extends com.fasterxml.jackson.databind.jsontype.TypeSerializer {
    protected final com.fasterxml.jackson.databind.jsontype.TypeIdResolver _idResolver;
    protected final com.fasterxml.jackson.databind.BeanProperty _property;

    public TypeSerializerBase(com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        super();
        this._idResolver = typeIdResolver;
        this._property = beanProperty;
    }

    public void _generateTypeId(com.fasterxml.jackson.core.type.WritableTypeId writableTypeId) {
        Object object = writableTypeId.id;
        if (object != null) {
            return;
        }
        Object object2 = writableTypeId.forValue;
        Class type = writableTypeId.forValueType;
        if (type != null) {
            String text = this.idFromValueAndType(object2, type);
            writableTypeId.id = text;
            return;
        }
        String text2 = this.idFromValue(object2);
        writableTypeId.id = text2;
    }

    public String getPropertyName() {
        return null;
    }

    public com.fasterxml.jackson.databind.jsontype.TypeIdResolver getTypeIdResolver() {
        return this._idResolver;
    }

    public abstract com.fasterxml.jackson.annotation.JsonTypeInfo$As getTypeInclusion();

    public void handleMissingId(Object object) {

    }

    public String idFromValue(Object object) {
        com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver = this._idResolver;
        String text = typeIdResolver.idFromValue(object);
        if (text != null) {
            return text;
        }
        this.handleMissingId(object);
        return text;
    }

    public String idFromValueAndType(Object object, Class type) {
        com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver = this._idResolver;
        String text = typeIdResolver.idFromValueAndType(object, type);
        if (text != null) {
            return text;
        }
        this.handleMissingId(object);
        return text;
    }

    public com.fasterxml.jackson.core.type.WritableTypeId writeTypePrefix(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.core.type.WritableTypeId writableTypeId) {
        this._generateTypeId(writableTypeId);
        return jsonGenerator.writeTypePrefix(writableTypeId);
    }

    public com.fasterxml.jackson.core.type.WritableTypeId writeTypeSuffix(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.core.type.WritableTypeId writableTypeId) {
        return jsonGenerator.writeTypeSuffix(writableTypeId);
    }
}
