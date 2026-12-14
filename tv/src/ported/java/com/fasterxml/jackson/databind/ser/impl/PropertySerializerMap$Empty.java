package com.fasterxml.jackson.databind.ser.impl;

/** PropertySerializerMap.java */
final class PropertySerializerMap$Empty extends com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap {
    public static final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Empty FOR_PROPERTIES;
    public static final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Empty FOR_ROOT_VALUES;

    static {
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Empty empty = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Empty(false);
        FOR_PROPERTIES = empty;
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Empty empty2 = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Empty(true);
        FOR_ROOT_VALUES = empty2;
    }

    public PropertySerializerMap$Empty(boolean flag) {
        super(flag);
    }

    public com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap newWith(Class type, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Single single = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Single((com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) this, type, jsonSerializer);
        return single;
    }

    public com.fasterxml.jackson.databind.JsonSerializer serializerFor(Class type) {
        return null;
    }
}
