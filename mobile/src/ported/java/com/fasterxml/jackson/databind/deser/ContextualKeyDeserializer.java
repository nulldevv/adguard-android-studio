package com.fasterxml.jackson.databind.deser;

/** ContextualKeyDeserializer.java */
public interface ContextualKeyDeserializer {
    com.fasterxml.jackson.databind.KeyDeserializer createContextual(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanProperty beanProperty);
}
