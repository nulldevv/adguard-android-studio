package com.fasterxml.jackson.databind.ser.std;

/** StdArraySerializers.java */
public abstract class StdArraySerializers$TypedPrimitiveArraySerializer extends com.fasterxml.jackson.databind.ser.std.ArraySerializerBase {
    public StdArraySerializers$TypedPrimitiveArraySerializer(com.fasterxml.jackson.databind.ser.std.StdArraySerializers$TypedPrimitiveArraySerializer typedPrimitiveArraySerializer, com.fasterxml.jackson.databind.BeanProperty beanProperty, Boolean item) {
        super((com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) typedPrimitiveArraySerializer, beanProperty, item);
    }

    public StdArraySerializers$TypedPrimitiveArraySerializer(Class type) {
        super(type);
    }

    public final com.fasterxml.jackson.databind.ser.ContainerSerializer _withValueTypeSerializer(com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        return this;
    }
}
