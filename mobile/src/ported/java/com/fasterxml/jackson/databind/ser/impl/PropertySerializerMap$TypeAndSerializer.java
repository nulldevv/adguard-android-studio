package com.fasterxml.jackson.databind.ser.impl;

/** PropertySerializerMap.java */
final class PropertySerializerMap$TypeAndSerializer {
    public final com.fasterxml.jackson.databind.JsonSerializer serializer;
    public final Class type;

    public PropertySerializerMap$TypeAndSerializer(Class type, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        this.type = type;
        this.serializer = jsonSerializer;
    }
}
