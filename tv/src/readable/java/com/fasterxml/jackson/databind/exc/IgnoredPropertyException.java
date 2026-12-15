package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import java.util.Collection;

public class IgnoredPropertyException extends PropertyBindingException {
    private static final long serialVersionUID = 1L;

    public IgnoredPropertyException(JsonParser jsonParser, String text, JsonLocation jsonLocation, Class type, String text2, Collection collection) {
        super(jsonParser, text, jsonLocation, type, text2, collection);
    }

    public IgnoredPropertyException(String text, JsonLocation jsonLocation, Class type, String text2, Collection collection) {
        super(text, jsonLocation, type, text2, collection);
    }

    public static IgnoredPropertyException from(JsonParser jsonParser, Object value, String text, Collection collection) {
        Class type;
        if (value instanceof Class) {
            type = (Class)value;
        } else {
            type = value.getClass();
        }

        IgnoredPropertyException ignoredPropertyException = new IgnoredPropertyException(
            jsonParser,
            String.format("Ignored field \"%s\" (class %s) encountered; mapper configured not to allow this", text, type.getName()),
            jsonParser.getCurrentLocation(),
            type,
            text,
            collection
        );
        ignoredPropertyException.prependPath(value, text);
        return ignoredPropertyException;
    }
}
