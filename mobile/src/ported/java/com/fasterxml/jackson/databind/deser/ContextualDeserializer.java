package com.fasterxml.jackson.databind.deser;

/** ContextualDeserializer.java */
public interface ContextualDeserializer {
    com.fasterxml.jackson.databind.JsonDeserializer createContextual(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanProperty beanProperty);
}
