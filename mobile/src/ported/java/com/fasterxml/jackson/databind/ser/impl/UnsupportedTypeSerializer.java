package com.fasterxml.jackson.databind.ser.impl;

/** UnsupportedTypeSerializer.java */
public class UnsupportedTypeSerializer extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    private static final long serialVersionUID = 1L;
    protected final String _message;
    protected final com.fasterxml.jackson.databind.JavaType _type;

    public UnsupportedTypeSerializer(com.fasterxml.jackson.databind.JavaType javaType, String text) {
        super(Object.class);
        this._type = javaType;
        this._message = text;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.JavaType javaType = this._type;
        String text = this._message;
        serializerProvider.reportBadDefinition(javaType, text);
    }
}
