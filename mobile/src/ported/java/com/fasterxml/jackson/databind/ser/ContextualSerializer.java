package com.fasterxml.jackson.databind.ser;

/** ContextualSerializer.java */
public interface ContextualSerializer {
    com.fasterxml.jackson.databind.JsonSerializer createContextual(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty);
}
