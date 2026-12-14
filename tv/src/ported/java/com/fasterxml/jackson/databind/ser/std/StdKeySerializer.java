package com.fasterxml.jackson.databind.ser.std;

/** StdKeySerializer.java */
public class StdKeySerializer extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    public StdKeySerializer() {
        super(Object.class);
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        String text = object.toString();
        jsonGenerator.writeFieldName(text);
    }
}
