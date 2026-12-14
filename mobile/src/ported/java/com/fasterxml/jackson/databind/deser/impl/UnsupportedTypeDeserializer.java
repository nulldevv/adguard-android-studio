package com.fasterxml.jackson.databind.deser.impl;

/** UnsupportedTypeDeserializer.java */
public class UnsupportedTypeDeserializer extends com.fasterxml.jackson.databind.deser.std.StdDeserializer {
    private static final long serialVersionUID = 1L;
    protected final String _message;
    protected final com.fasterxml.jackson.databind.JavaType _type;

    public UnsupportedTypeDeserializer(com.fasterxml.jackson.databind.JavaType javaType, String text) {
        super(javaType);
        this._type = javaType;
        this._message = text;
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JavaType javaType = this._type;
        String text = this._message;
        deserializationContext.reportBadDefinition(javaType, text);
        return null;
    }
}
