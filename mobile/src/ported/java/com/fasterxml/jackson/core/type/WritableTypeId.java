package com.fasterxml.jackson.core.type;

/** WritableTypeId.java */
public class WritableTypeId {
    public String asProperty;
    public Object extra;
    public Object forValue;
    public Class forValueType;
    public Object id;
    public com.fasterxml.jackson.core.type.WritableTypeId$Inclusion include;
    public com.fasterxml.jackson.core.JsonToken valueShape;
    public boolean wrapperWritten;

    public WritableTypeId() {}

    public WritableTypeId(Object object, com.fasterxml.jackson.core.JsonToken jsonToken) {
        this(object, jsonToken, (Object) null);
    }

    public WritableTypeId(Object object, com.fasterxml.jackson.core.JsonToken jsonToken, Object object2) {
        this.forValue = object;
        this.id = object2;
        this.valueShape = jsonToken;
    }

    public WritableTypeId(Object object, Class type, com.fasterxml.jackson.core.JsonToken jsonToken) {
        this(object, jsonToken, (Object) null);
        this.forValueType = type;
    }
}
