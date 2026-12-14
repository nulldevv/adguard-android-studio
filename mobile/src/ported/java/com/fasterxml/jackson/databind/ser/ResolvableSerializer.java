package com.fasterxml.jackson.databind.ser;

/** ResolvableSerializer.java */
public interface ResolvableSerializer {
    void resolve(com.fasterxml.jackson.databind.SerializerProvider serializerProvider);
}
