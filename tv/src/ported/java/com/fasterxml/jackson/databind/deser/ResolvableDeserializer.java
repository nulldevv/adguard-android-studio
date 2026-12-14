package com.fasterxml.jackson.databind.deser;

/** ResolvableDeserializer.java */
public interface ResolvableDeserializer {
    void resolve(com.fasterxml.jackson.databind.DeserializationContext deserializationContext);
}
