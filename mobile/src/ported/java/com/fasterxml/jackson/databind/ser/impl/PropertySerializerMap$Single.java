package com.fasterxml.jackson.databind.ser.impl;

/** PropertySerializerMap.java */
final class PropertySerializerMap$Single extends com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap {
    private final com.fasterxml.jackson.databind.JsonSerializer _serializer;
    private final Class _type;

    public PropertySerializerMap$Single(com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap, Class type, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        super(propertySerializerMap);
        this._type = type;
        this._serializer = jsonSerializer;
    }

    public com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap newWith(Class type, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        Class type2 = this._type;
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2 = this._serializer;
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Double item = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Double((com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) this, type2, jsonSerializer2, type, jsonSerializer);
        return item;
    }

    public com.fasterxml.jackson.databind.JsonSerializer serializerFor(Class type) {
        Class type2 = this._type;
        if (type != type2) {
            return null;
        }
        return this._serializer;
    }
}
