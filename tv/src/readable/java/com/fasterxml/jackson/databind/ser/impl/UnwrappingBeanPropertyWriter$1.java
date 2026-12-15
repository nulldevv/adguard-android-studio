package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper$Base;

/** UnwrappingBeanPropertyWriter.java */
class UnwrappingBeanPropertyWriter$1 extends JsonFormatVisitorWrapper$Base {
    final UnwrappingBeanPropertyWriter this$0;
    final JsonObjectFormatVisitor val$visitor;

    public UnwrappingBeanPropertyWriter$1(UnwrappingBeanPropertyWriter this$0, SerializerProvider serializerProvider, JsonObjectFormatVisitor val$visitor) {
        super(serializerProvider);
        this.this$0 = this$0;
        this.val$visitor = val$visitor;
    }

    public JsonObjectFormatVisitor expectObjectFormat(JavaType javaType) {
        return this.val$visitor;
    }
}
