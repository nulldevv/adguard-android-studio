package com.fasterxml.jackson.datatype.jsr310.ser;

/** ZoneIdSerializer.java */
public class ZoneIdSerializer extends com.fasterxml.jackson.databind.ser.std.ToStringSerializerBase {
    private static final long serialVersionUID = 1L;

    public ZoneIdSerializer() {
        super(java.time.ZoneId.class);
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        Class type = java.time.ZoneId.class;
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId(object, type, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        this.serialize(object, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }

    public String valueToString(Object object) {
        return object.toString();
    }
}
