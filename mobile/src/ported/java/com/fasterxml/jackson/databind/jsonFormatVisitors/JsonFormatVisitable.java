package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonFormatVisitable.java */
public interface JsonFormatVisitable {
    void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType);
}
