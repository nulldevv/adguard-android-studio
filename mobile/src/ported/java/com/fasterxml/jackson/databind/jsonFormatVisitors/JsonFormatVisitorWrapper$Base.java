package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonFormatVisitorWrapper.java */
public class JsonFormatVisitorWrapper$Base implements com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper {
    protected com.fasterxml.jackson.databind.SerializerProvider _provider;

    public JsonFormatVisitorWrapper$Base() {}

    public JsonFormatVisitorWrapper$Base(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        this._provider = serializerProvider;
    }

    public com.fasterxml.jackson.databind.jsonFormatVisitors.JsonAnyFormatVisitor expectAnyFormat(com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor expectArrayFormat(com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsonFormatVisitors.JsonBooleanFormatVisitor expectBooleanFormat(com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor expectIntegerFormat(com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsonFormatVisitors.JsonMapFormatVisitor expectMapFormat(com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsonFormatVisitors.JsonNullFormatVisitor expectNullFormat(com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsonFormatVisitors.JsonNumberFormatVisitor expectNumberFormat(com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor expectObjectFormat(com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsonFormatVisitors.JsonStringFormatVisitor expectStringFormat(com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.SerializerProvider getProvider() {
        return this._provider;
    }

    public void setProvider(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        this._provider = serializerProvider;
    }
}
