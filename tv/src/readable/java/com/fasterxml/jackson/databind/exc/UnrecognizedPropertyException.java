package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import java.util.Collection;

public class UnrecognizedPropertyException extends PropertyBindingException {
    private static final long serialVersionUID = 1L;

    public UnrecognizedPropertyException(JsonParser jsonParser, String text, JsonLocation jsonLocation, Class type, String text2, Collection collection) {
        super(jsonParser, text, jsonLocation, type, text2, collection);
    }

    public UnrecognizedPropertyException(String text, JsonLocation jsonLocation, Class type, String text2, Collection collection) {
        super(text, jsonLocation, type, text2, collection);
    }

    public static UnrecognizedPropertyException from(JsonParser jsonParser, Object value, String text, Collection collection) {
        Class type;
        if (value instanceof Class) {
            type = (Class)value;
        } else {
            type = value.getClass();
        }

        UnrecognizedPropertyException unrecognizedPropertyException = new UnrecognizedPropertyException(
            jsonParser,
            String.format("Unrecognized field \"%s\" (class %s), not marked as ignorable", text, type.getName()),
            jsonParser.getCurrentLocation(),
            type,
            text,
            collection
        );
        unrecognizedPropertyException.prependPath(value, text);
        return unrecognizedPropertyException;
    }
}
