package com.fasterxml.jackson.databind.exc;

/** ValueInstantiationException.java */
public class ValueInstantiationException extends com.fasterxml.jackson.databind.JsonMappingException {
    protected final com.fasterxml.jackson.databind.JavaType _type;

    public ValueInstantiationException(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.JavaType javaType) {
        super((java.io.Closeable) jsonParser, text);
        this._type = javaType;
    }

    public ValueInstantiationException(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.JavaType javaType, Throwable throwable) {
        super((java.io.Closeable) jsonParser, text, throwable);
        this._type = javaType;
    }

    public static com.fasterxml.jackson.databind.exc.ValueInstantiationException from(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.JavaType javaType) {
        return new com.fasterxml.jackson.databind.exc.ValueInstantiationException(jsonParser, text, javaType);
    }

    public static com.fasterxml.jackson.databind.exc.ValueInstantiationException from(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.JavaType javaType, Throwable throwable) {
        return new com.fasterxml.jackson.databind.exc.ValueInstantiationException(jsonParser, text, javaType, throwable);
    }

    public com.fasterxml.jackson.databind.JavaType getType() {
        return this._type;
    }
}
