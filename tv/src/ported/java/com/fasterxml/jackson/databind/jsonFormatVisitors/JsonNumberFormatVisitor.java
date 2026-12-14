package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonNumberFormatVisitor.java */
public interface JsonNumberFormatVisitor extends com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor {
    void numberType(com.fasterxml.jackson.core.JsonParser$NumberType numberType);
}
