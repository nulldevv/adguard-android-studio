package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonArrayFormatVisitor.java */
public class JsonArrayFormatVisitor$Base implements com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor {
    protected com.fasterxml.jackson.databind.SerializerProvider _provider;

    public JsonArrayFormatVisitor$Base() {}

    public JsonArrayFormatVisitor$Base(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        this._provider = serializerProvider;
    }

    public com.fasterxml.jackson.databind.SerializerProvider getProvider() {
        return this._provider;
    }

    public void itemsFormat(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes jsonFormatTypes) {

    }

    public void itemsFormat(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable jsonFormatVisitable, com.fasterxml.jackson.databind.JavaType javaType) {

    }

    public void setProvider(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        this._provider = serializerProvider;
    }
}
