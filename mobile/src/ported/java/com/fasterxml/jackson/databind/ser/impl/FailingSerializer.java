package com.fasterxml.jackson.databind.ser.impl;

/** FailingSerializer.java */
public class FailingSerializer extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    protected final String _msg;

    public FailingSerializer(String text) {
        super(Object.class);
        this._msg = text;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        String text = this._msg;
        Object[] array = new Object[0];
        serializerProvider.reportMappingProblem(text, array);
    }
}
