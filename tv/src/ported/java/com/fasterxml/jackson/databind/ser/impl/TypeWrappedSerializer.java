package com.fasterxml.jackson.databind.ser.impl;

/** TypeWrappedSerializer.java */
public final class TypeWrappedSerializer extends com.fasterxml.jackson.databind.JsonSerializer implements com.fasterxml.jackson.databind.ser.ContextualSerializer {
    protected final com.fasterxml.jackson.databind.JsonSerializer _serializer;
    protected final com.fasterxml.jackson.databind.jsontype.TypeSerializer _typeSerializer;

    public TypeWrappedSerializer(com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        super();
        this._typeSerializer = typeSerializer;
        this._serializer = jsonSerializer;
    }

    public com.fasterxml.jackson.databind.JsonSerializer createContextual(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = this._serializer;
        boolean flag = jsonSerializer instanceof com.fasterxml.jackson.databind.ser.ContextualSerializer;
        if (!flag) {
            com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2 = this._serializer;
            if (jsonSerializer != jsonSerializer2) {
                com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
                com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer typeWrappedSerializer = new com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer(typeSerializer, jsonSerializer);
                return typeWrappedSerializer;
            }
            return this;
        }
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer3 = serializerProvider.handleSecondaryContextualization(jsonSerializer, beanProperty);
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer4 = this._serializer;
        if (jsonSerializer3 != jsonSerializer4) {
            com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer2 = this._typeSerializer;
            com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer typeWrappedSerializer2 = new com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer(typeSerializer2, jsonSerializer3);
            return typeWrappedSerializer2;
        }
        return this;
    }

    public Class handledType() {
        return Object.class;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = this._serializer;
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._typeSerializer;
        jsonSerializer.serializeWithType(object, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = this._serializer;
        jsonSerializer.serializeWithType(object, jsonGenerator, serializerProvider, typeSerializer);
    }

    public com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer() {
        return this._typeSerializer;
    }

    public com.fasterxml.jackson.databind.JsonSerializer valueSerializer() {
        return this._serializer;
    }
}
