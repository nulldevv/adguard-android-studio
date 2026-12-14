package com.fasterxml.jackson.databind.ser.std;

/** StdKeySerializers.java */
public class StdKeySerializers$StringKeySerializer extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    public StdKeySerializers$StringKeySerializer() {
        super(String.class, false);
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        String text = (String) object;
        jsonGenerator.writeFieldName(text);
    }
}
