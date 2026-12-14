package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonArrayFormatVisitor.java */
public interface JsonArrayFormatVisitor extends com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider {
    void itemsFormat(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes jsonFormatTypes);

    void itemsFormat(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable jsonFormatVisitable, com.fasterxml.jackson.databind.JavaType javaType);
}
