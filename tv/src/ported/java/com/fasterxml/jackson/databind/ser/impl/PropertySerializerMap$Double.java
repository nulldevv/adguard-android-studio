package com.fasterxml.jackson.databind.ser.impl;

/** PropertySerializerMap.java */
final class PropertySerializerMap$Double extends com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap {
    private final com.fasterxml.jackson.databind.JsonSerializer _serializer1;
    private final com.fasterxml.jackson.databind.JsonSerializer _serializer2;
    private final Class _type1;
    private final Class _type2;

    public PropertySerializerMap$Double(com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap, Class type, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer, Class type2, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2) {
        super(propertySerializerMap);
        this._type1 = type;
        this._serializer1 = jsonSerializer;
        this._type2 = type2;
        this._serializer2 = jsonSerializer2;
    }

    public com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap newWith(Class type, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        Class type2 = this._type1;
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2 = this._serializer1;
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer(type2, jsonSerializer2);
        Class type3 = this._type2;
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer3 = this._serializer2;
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer2 = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer(type3, jsonSerializer3);
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer3 = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer(type, jsonSerializer);
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer[] array = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer[] {typeAndSerializer, typeAndSerializer2, typeAndSerializer3};
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Multi multi = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Multi((com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) this, array);
        return multi;
    }

    public com.fasterxml.jackson.databind.JsonSerializer serializerFor(Class type) {
        Class type2 = this._type1;
        if (type != type2) {
            Class type3 = this._type2;
            if (type != type3) {
                return null;
            }
            return this._serializer2;
        }
        return this._serializer1;
    }
}
