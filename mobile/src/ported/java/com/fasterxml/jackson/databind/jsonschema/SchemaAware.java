package com.fasterxml.jackson.databind.jsonschema;

/** SchemaAware.java */
public interface SchemaAware {
    com.fasterxml.jackson.databind.JsonNode getSchema(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.lang.reflect.Type type);

    com.fasterxml.jackson.databind.JsonNode getSchema(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.lang.reflect.Type type, boolean flag);
}
