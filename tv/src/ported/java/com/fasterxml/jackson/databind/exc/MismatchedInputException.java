package com.fasterxml.jackson.databind.exc;

/** MismatchedInputException.java */
public class MismatchedInputException extends com.fasterxml.jackson.databind.JsonMappingException {
    protected Class _targetType;

    public MismatchedInputException(com.fasterxml.jackson.core.JsonParser jsonParser, String text) {
        this(jsonParser, text, (com.fasterxml.jackson.databind.JavaType) null);
    }

    public MismatchedInputException(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.core.JsonLocation jsonLocation) {
        super((java.io.Closeable) jsonParser, text, jsonLocation);
    }

    public MismatchedInputException(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.JavaType javaType) {
        super((java.io.Closeable) jsonParser, text);
        Class type = com.fasterxml.jackson.databind.util.ClassUtil.rawClass(javaType);
        this._targetType = type;
    }

    public MismatchedInputException(com.fasterxml.jackson.core.JsonParser jsonParser, String text, Class type) {
        super((java.io.Closeable) jsonParser, text);
        this._targetType = type;
    }

    public static com.fasterxml.jackson.databind.exc.MismatchedInputException from(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.JavaType javaType, String text) {
        return new com.fasterxml.jackson.databind.exc.MismatchedInputException(jsonParser, text, javaType);
    }

    public static com.fasterxml.jackson.databind.exc.MismatchedInputException from(com.fasterxml.jackson.core.JsonParser jsonParser, Class type, String text) {
        return new com.fasterxml.jackson.databind.exc.MismatchedInputException(jsonParser, text, type);
    }

    public static com.fasterxml.jackson.databind.exc.MismatchedInputException from(com.fasterxml.jackson.core.JsonParser jsonParser, String text) {
        return com.fasterxml.jackson.databind.exc.MismatchedInputException.from(jsonParser, (Class) null, text);
    }

    public Class getTargetType() {
        return this._targetType;
    }

    public com.fasterxml.jackson.databind.exc.MismatchedInputException setTargetType(com.fasterxml.jackson.databind.JavaType javaType) {
        Class type = javaType.getRawClass();
        this._targetType = type;
        return this;
    }
}
