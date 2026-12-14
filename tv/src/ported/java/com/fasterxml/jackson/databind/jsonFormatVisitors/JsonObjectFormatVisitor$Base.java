package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonObjectFormatVisitor.java */
public class JsonObjectFormatVisitor$Base implements com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor {
    protected com.fasterxml.jackson.databind.SerializerProvider _provider;

    public JsonObjectFormatVisitor$Base() {}

    public JsonObjectFormatVisitor$Base(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        this._provider = serializerProvider;
    }

    public com.fasterxml.jackson.databind.SerializerProvider getProvider() {
        return this._provider;
    }

    public void optionalProperty(com.fasterxml.jackson.databind.BeanProperty beanProperty) {

    }

    public void optionalProperty(String text, com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable jsonFormatVisitable, com.fasterxml.jackson.databind.JavaType javaType) {

    }

    public void property(com.fasterxml.jackson.databind.BeanProperty beanProperty) {

    }

    public void property(String text, com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable jsonFormatVisitable, com.fasterxml.jackson.databind.JavaType javaType) {

    }

    public void setProvider(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        this._provider = serializerProvider;
    }
}
