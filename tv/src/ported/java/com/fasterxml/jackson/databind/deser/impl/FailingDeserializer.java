package com.fasterxml.jackson.databind.deser.impl;

/** FailingDeserializer.java */
public class FailingDeserializer extends com.fasterxml.jackson.databind.deser.std.StdDeserializer {
    private static final long serialVersionUID = 1L;
    protected final String _message;

    public FailingDeserializer(Class type, String text) {
        super(type);
        this._message = text;
    }

    public FailingDeserializer(String text) {
        this(Object.class, text);
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        String text = this._message;
        Object[] array = new Object[0];
        deserializationContext.reportInputMismatch((com.fasterxml.jackson.databind.JsonDeserializer) this, text, array);
        return null;
    }
}
