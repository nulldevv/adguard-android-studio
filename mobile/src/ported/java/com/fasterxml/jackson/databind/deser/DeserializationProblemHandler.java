package com.fasterxml.jackson.databind.deser;

/** DeserializationProblemHandler.java */
public abstract class DeserializationProblemHandler {
    public static final Object NOT_HANDLED;

    static {
        Object object = new Object();
        NOT_HANDLED = object;
    }

    public DeserializationProblemHandler() {}

    public Object handleInstantiationProblem(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Class type, Object object, Throwable throwable) {
        return com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
    }

    public Object handleMissingInstantiator(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Class type, com.fasterxml.jackson.core.JsonParser jsonParser, String text) {
        return com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
    }

    public Object handleMissingInstantiator(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Class type, com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator, com.fasterxml.jackson.core.JsonParser jsonParser, String text) {
        return this.handleMissingInstantiator(deserializationContext, type, jsonParser, text);
    }

    public com.fasterxml.jackson.databind.JavaType handleMissingTypeId(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver, String text) {
        return null;
    }

    public Object handleUnexpectedToken(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.core.JsonToken jsonToken, com.fasterxml.jackson.core.JsonParser jsonParser, String text) {
        Class type = javaType.getRawClass();
        return this.handleUnexpectedToken(deserializationContext, type, jsonToken, jsonParser, text);
    }

    public Object handleUnexpectedToken(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Class type, com.fasterxml.jackson.core.JsonToken jsonToken, com.fasterxml.jackson.core.JsonParser jsonParser, String text) {
        return com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
    }

    public boolean handleUnknownProperty(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer, Object object, String text) {
        return false;
    }

    public com.fasterxml.jackson.databind.JavaType handleUnknownTypeId(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.JavaType javaType, String text, com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver, String text2) {
        return null;
    }

    public Object handleWeirdKey(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Class type, String text, String text2) {
        return com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
    }

    public Object handleWeirdNativeValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.JavaType javaType, Object object, com.fasterxml.jackson.core.JsonParser jsonParser) {
        return com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
    }

    public Object handleWeirdNumberValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Class type, Number number, String text) {
        return com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
    }

    public Object handleWeirdStringValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Class type, String text, String text2) {
        return com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
    }
}
