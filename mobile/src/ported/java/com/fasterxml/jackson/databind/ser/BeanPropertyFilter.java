package com.fasterxml.jackson.databind.ser;

/** BeanPropertyFilter.java */
public interface BeanPropertyFilter {
    void depositSchemaProperty(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter, com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor jsonObjectFormatVisitor, com.fasterxml.jackson.databind.SerializerProvider serializerProvider);

    void depositSchemaProperty(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter, com.fasterxml.jackson.databind.node.ObjectNode objectNode, com.fasterxml.jackson.databind.SerializerProvider serializerProvider);

    void serializeAsField(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter);
}
