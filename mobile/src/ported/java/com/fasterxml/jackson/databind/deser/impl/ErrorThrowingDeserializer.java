package com.fasterxml.jackson.databind.deser.impl;

/** ErrorThrowingDeserializer.java */
public class ErrorThrowingDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer {
    private final Error _cause;

    public ErrorThrowingDeserializer(NoClassDefFoundError noClassDefFoundError) {
        super();
        this._cause = noClassDefFoundError;
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        Error error = this._cause;
        throw error;
    }
}
