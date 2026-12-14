package com.fasterxml.jackson.databind.ser;

/** PropertyFilter.java */
public interface PropertyFilter {
    void depositSchemaProperty(com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter, com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor jsonObjectFormatVisitor, com.fasterxml.jackson.databind.SerializerProvider serializerProvider);

    void depositSchemaProperty(com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter, com.fasterxml.jackson.databind.node.ObjectNode objectNode, com.fasterxml.jackson.databind.SerializerProvider serializerProvider);

    void serializeAsElement(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter);

    void serializeAsField(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter);
}
