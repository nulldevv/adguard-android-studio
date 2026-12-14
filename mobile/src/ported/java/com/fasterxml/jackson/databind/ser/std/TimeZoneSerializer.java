package com.fasterxml.jackson.databind.ser.std;

/** TimeZoneSerializer.java */
public class TimeZoneSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {
    public TimeZoneSerializer() {
        super(java.util.TimeZone.class);
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.util.TimeZone timeZone = (java.util.TimeZone) object;
        this.serialize(timeZone, jsonGenerator, serializerProvider);
    }

    public void serialize(java.util.TimeZone timeZone, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        String text = timeZone.getID();
        jsonGenerator.writeString(text);
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        java.util.TimeZone timeZone = (java.util.TimeZone) object;
        this.serializeWithType(timeZone, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(java.util.TimeZone timeZone, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        Class type = java.util.TimeZone.class;
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId((Object) timeZone, type, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        this.serialize(timeZone, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }
}
