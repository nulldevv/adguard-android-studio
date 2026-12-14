package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonFormatVisitorWithSerializerProvider.java */
public interface JsonFormatVisitorWithSerializerProvider {
    com.fasterxml.jackson.databind.SerializerProvider getProvider();

    void setProvider(com.fasterxml.jackson.databind.SerializerProvider serializerProvider);
}
