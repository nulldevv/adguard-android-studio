package com.fasterxml.jackson.databind;

/** JsonDeserializer.java */
public abstract class JsonDeserializer implements com.fasterxml.jackson.databind.deser.NullValueProvider {
    public JsonDeserializer() {}

    public abstract Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext);

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        deserializationContext.handleBadMerge(this);
        return this.deserialize(jsonParser, deserializationContext);
    }

    public Object deserializeWithType(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer) {
        return typeDeserializer.deserializeTypedFromAny(jsonParser, deserializationContext);
    }

    public Object deserializeWithType(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, Object object) {
        deserializationContext.handleBadMerge(this);
        return this.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty findBackReference(String text) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot handle managed/back reference \'");
        stringBuilder.append(text);
        stringBuilder.append("\': type: value deserializer of type ");
        Class type = this.getClass();
        String text2 = type.getName();
        stringBuilder.append(text2);
        stringBuilder.append(" does not support them");
        String text3 = stringBuilder.toString();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
        throw illegalArgumentException;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer getDelegatee() {
        return null;
    }

    public com.fasterxml.jackson.databind.util.AccessPattern getEmptyAccessPattern() {
        return com.fasterxml.jackson.databind.util.AccessPattern.DYNAMIC;
    }

    public Object getEmptyValue() {
        return this.getNullValue();
    }

    public Object getEmptyValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        return this.getNullValue(deserializationContext);
    }

    public java.util.Collection getKnownPropertyNames() {
        return null;
    }

    public com.fasterxml.jackson.databind.util.AccessPattern getNullAccessPattern() {
        return com.fasterxml.jackson.databind.util.AccessPattern.CONSTANT;
    }

    public Object getNullValue() {
        return null;
    }

    public Object getNullValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        return this.getNullValue();
    }

    public com.fasterxml.jackson.databind.deser.impl.ObjectIdReader getObjectIdReader() {
        return null;
    }

    public Class handledType() {
        return null;
    }

    public boolean isCachable() {
        return false;
    }

    public com.fasterxml.jackson.databind.type.LogicalType logicalType() {
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer replaceDelegatee(com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public Boolean supportsUpdate(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer unwrappingDeserializer(com.fasterxml.jackson.databind.util.NameTransformer nameTransformer) {
        return this;
    }
}
