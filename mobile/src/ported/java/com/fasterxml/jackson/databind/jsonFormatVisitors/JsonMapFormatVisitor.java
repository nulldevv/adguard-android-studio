package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonMapFormatVisitor.java */
public interface JsonMapFormatVisitor extends com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider {
    void keyFormat(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable jsonFormatVisitable, com.fasterxml.jackson.databind.JavaType javaType);

    void valueFormat(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable jsonFormatVisitable, com.fasterxml.jackson.databind.JavaType javaType);
}
