package com.fasterxml.jackson.databind.exc;

/** InvalidTypeIdException.java */
public class InvalidTypeIdException extends com.fasterxml.jackson.databind.exc.MismatchedInputException {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.JavaType _baseType;
    protected final String _typeId;

    public InvalidTypeIdException(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.JavaType javaType, String text2) {
        super(jsonParser, text);
        this._baseType = javaType;
        this._typeId = text2;
    }

    public static com.fasterxml.jackson.databind.exc.InvalidTypeIdException from(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.JavaType javaType, String text2) {
        return new com.fasterxml.jackson.databind.exc.InvalidTypeIdException(jsonParser, text, javaType, text2);
    }

    public com.fasterxml.jackson.databind.JavaType getBaseType() {
        return this._baseType;
    }

    public String getTypeId() {
        return this._typeId;
    }
}
