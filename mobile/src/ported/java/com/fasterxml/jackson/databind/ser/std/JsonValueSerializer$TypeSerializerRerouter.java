package com.fasterxml.jackson.databind.ser.std;

/** JsonValueSerializer.java */
class JsonValueSerializer$TypeSerializerRerouter extends com.fasterxml.jackson.databind.jsontype.TypeSerializer {
    protected final Object _forObject;
    protected final com.fasterxml.jackson.databind.jsontype.TypeSerializer _typeSerializer;

    public JsonValueSerializer$TypeSerializerRerouter(com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, Object object) {
        super();
        this._typeSerializer = typeSerializer;
        this._forObject = object;
    }

    public com.fasterxml.jackson.databind.jsontype.TypeSerializer forProperty(com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public String getPropertyName() {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        return typeSerializer.getPropertyName();
    }

    public com.fasterxml.jackson.databind.jsontype.TypeIdResolver getTypeIdResolver() {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        return typeSerializer.getTypeIdResolver();
    }

    public com.fasterxml.jackson.annotation.JsonTypeInfo$As getTypeInclusion() {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        return typeSerializer.getTypeInclusion();
    }

    public void writeCustomTypePrefixForArray(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeCustomTypePrefixForArray(object2, jsonGenerator, text);
    }

    public void writeCustomTypePrefixForObject(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeCustomTypePrefixForObject(object2, jsonGenerator, text);
    }

    public void writeCustomTypePrefixForScalar(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeCustomTypePrefixForScalar(object2, jsonGenerator, text);
    }

    public void writeCustomTypeSuffixForArray(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeCustomTypeSuffixForArray(object2, jsonGenerator, text);
    }

    public void writeCustomTypeSuffixForObject(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeCustomTypeSuffixForObject(object2, jsonGenerator, text);
    }

    public void writeCustomTypeSuffixForScalar(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeCustomTypeSuffixForScalar(object2, jsonGenerator, text);
    }

    public com.fasterxml.jackson.core.type.WritableTypeId writeTypePrefix(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.core.type.WritableTypeId writableTypeId) {
        Object object = this._forObject;
        writableTypeId.forValue = object;
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        return typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
    }

    public void writeTypePrefixForArray(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeTypePrefixForArray(object2, jsonGenerator);
    }

    public void writeTypePrefixForArray(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, Class type) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeTypePrefixForArray(object2, jsonGenerator, type);
    }

    public void writeTypePrefixForObject(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeTypePrefixForObject(object2, jsonGenerator);
    }

    public void writeTypePrefixForObject(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, Class type) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeTypePrefixForObject(object2, jsonGenerator, type);
    }

    public void writeTypePrefixForScalar(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeTypePrefixForScalar(object2, jsonGenerator);
    }

    public void writeTypePrefixForScalar(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, Class type) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeTypePrefixForScalar(object2, jsonGenerator, type);
    }

    public com.fasterxml.jackson.core.type.WritableTypeId writeTypeSuffix(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.core.type.WritableTypeId writableTypeId) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        return typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId);
    }

    public void writeTypeSuffixForArray(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeTypeSuffixForArray(object2, jsonGenerator);
    }

    public void writeTypeSuffixForObject(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeTypeSuffixForObject(object2, jsonGenerator);
    }

    public void writeTypeSuffixForScalar(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        Object object2 = this._forObject;
        typeSerializer.writeTypeSuffixForScalar(object2, jsonGenerator);
    }
}
