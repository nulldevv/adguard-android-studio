package com.fasterxml.jackson.databind.deser.impl;

/** NullsAsEmptyProvider.java */
public class NullsAsEmptyProvider implements com.fasterxml.jackson.databind.deser.NullValueProvider, java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.JsonDeserializer _deserializer;

    public NullsAsEmptyProvider(com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        this._deserializer = jsonDeserializer;
    }

    public com.fasterxml.jackson.databind.util.AccessPattern getNullAccessPattern() {
        return com.fasterxml.jackson.databind.util.AccessPattern.DYNAMIC;
    }

    public Object getNullValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        return jsonDeserializer.getEmptyValue(deserializationContext);
    }
}
