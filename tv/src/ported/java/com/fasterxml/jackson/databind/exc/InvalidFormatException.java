package com.fasterxml.jackson.databind.exc;

/** InvalidFormatException.java */
public class InvalidFormatException extends com.fasterxml.jackson.databind.exc.MismatchedInputException {
    private static final long serialVersionUID = 1L;
    protected final Object _value;

    public InvalidFormatException(com.fasterxml.jackson.core.JsonParser jsonParser, String text, Object object, Class type) {
        super(jsonParser, text, type);
        this._value = object;
    }

    public InvalidFormatException(String text, com.fasterxml.jackson.core.JsonLocation jsonLocation, Object object, Class type) {
        super((com.fasterxml.jackson.core.JsonParser) null, text, jsonLocation);
        this._value = object;
        this._targetType = type;
    }

    public InvalidFormatException(String text, Object object, Class type) {
        super((com.fasterxml.jackson.core.JsonParser) null, text);
        this._value = object;
        this._targetType = type;
    }

    public static com.fasterxml.jackson.databind.exc.InvalidFormatException from(com.fasterxml.jackson.core.JsonParser jsonParser, String text, Object object, Class type) {
        return new com.fasterxml.jackson.databind.exc.InvalidFormatException(jsonParser, text, object, type);
    }

    public Object getValue() {
        return this._value;
    }
}
