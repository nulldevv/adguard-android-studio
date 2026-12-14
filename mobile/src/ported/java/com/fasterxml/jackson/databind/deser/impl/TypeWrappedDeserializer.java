package com.fasterxml.jackson.databind.deser.impl;

/** TypeWrappedDeserializer.java */
public final class TypeWrappedDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.JsonDeserializer _deserializer;
    protected final com.fasterxml.jackson.databind.jsontype.TypeDeserializer _typeDeserializer;

    public TypeWrappedDeserializer(com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        super();
        this._typeDeserializer = typeDeserializer;
        this._deserializer = jsonDeserializer;
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer = this._typeDeserializer;
        return jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        return jsonDeserializer.deserialize(jsonParser, deserializationContext, object);
    }

    public Object deserializeWithType(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer) {
        IllegalStateException illegalStateException = new IllegalStateException("Type-wrapped deserializer\'s deserializeWithType should never get called");
        throw illegalStateException;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer getDelegatee() {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        return jsonDeserializer.getDelegatee();
    }

    public Object getEmptyValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        return jsonDeserializer.getEmptyValue(deserializationContext);
    }

    public java.util.Collection getKnownPropertyNames() {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        return jsonDeserializer.getKnownPropertyNames();
    }

    public Object getNullValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        return jsonDeserializer.getNullValue(deserializationContext);
    }

    public Class handledType() {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        return jsonDeserializer.handledType();
    }

    public com.fasterxml.jackson.databind.type.LogicalType logicalType() {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        return jsonDeserializer.logicalType();
    }

    public Boolean supportsUpdate(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        return jsonDeserializer.supportsUpdate(deserializationConfig);
    }
}
