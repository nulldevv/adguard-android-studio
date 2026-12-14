package com.fasterxml.jackson.databind.ser.impl;

/** SimpleBeanPropertyFilter.java */
final class SimpleBeanPropertyFilter$1 implements com.fasterxml.jackson.databind.ser.PropertyFilter {
    final com.fasterxml.jackson.databind.ser.BeanPropertyFilter val$src;

    public SimpleBeanPropertyFilter$1(com.fasterxml.jackson.databind.ser.BeanPropertyFilter beanPropertyFilter) {
        this.val$src = beanPropertyFilter;
    }

    public void depositSchemaProperty(com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter, com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor jsonObjectFormatVisitor, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.ser.BeanPropertyFilter beanPropertyFilter = this.val$src;
        com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter = (com.fasterxml.jackson.databind.ser.BeanPropertyWriter) propertyWriter;
        beanPropertyFilter.depositSchemaProperty(beanPropertyWriter, jsonObjectFormatVisitor, serializerProvider);
    }

    public void depositSchemaProperty(com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter, com.fasterxml.jackson.databind.node.ObjectNode objectNode, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.ser.BeanPropertyFilter beanPropertyFilter = this.val$src;
        com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter = (com.fasterxml.jackson.databind.ser.BeanPropertyWriter) propertyWriter;
        beanPropertyFilter.depositSchemaProperty(beanPropertyWriter, objectNode, serializerProvider);
    }

    public void serializeAsElement(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void serializeAsField(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter) {
        com.fasterxml.jackson.databind.ser.BeanPropertyFilter beanPropertyFilter = this.val$src;
        com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter = (com.fasterxml.jackson.databind.ser.BeanPropertyWriter) propertyWriter;
        beanPropertyFilter.serializeAsField(object, jsonGenerator, serializerProvider, beanPropertyWriter);
    }
}
