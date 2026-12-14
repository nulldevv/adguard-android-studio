package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonObjectFormatVisitor.java */
public interface JsonObjectFormatVisitor extends com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider {
    void optionalProperty(com.fasterxml.jackson.databind.BeanProperty beanProperty);

    void optionalProperty(String text, com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable jsonFormatVisitable, com.fasterxml.jackson.databind.JavaType javaType);

    void property(com.fasterxml.jackson.databind.BeanProperty beanProperty);

    void property(String text, com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable jsonFormatVisitable, com.fasterxml.jackson.databind.JavaType javaType);
}
