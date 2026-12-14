package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonMapFormatVisitor.java */
public class JsonMapFormatVisitor$Base implements com.fasterxml.jackson.databind.jsonFormatVisitors.JsonMapFormatVisitor {
    protected com.fasterxml.jackson.databind.SerializerProvider _provider;

    public JsonMapFormatVisitor$Base() {}

    public JsonMapFormatVisitor$Base(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        this._provider = serializerProvider;
    }

    public com.fasterxml.jackson.databind.SerializerProvider getProvider() {
        return this._provider;
    }

    public void keyFormat(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable jsonFormatVisitable, com.fasterxml.jackson.databind.JavaType javaType) {

    }

    public void setProvider(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        this._provider = serializerProvider;
    }

    public void valueFormat(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable jsonFormatVisitable, com.fasterxml.jackson.databind.JavaType javaType) {

    }
}
