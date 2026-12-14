package com.fasterxml.jackson.databind.ext;

/** NioPathSerializer.java */
public class NioPathSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {
    private static final long serialVersionUID = 1L;

    public NioPathSerializer() {
        super(java.nio.file.Path.class);
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.nio.file.Path path = (java.nio.file.Path) object;
        this.serialize(path, jsonGenerator, serializerProvider);
    }

    public void serialize(java.nio.file.Path path, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.net.URI uRI = path.toUri();
        String text = uRI.toString();
        jsonGenerator.writeString(text);
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        java.nio.file.Path path = (java.nio.file.Path) object;
        this.serializeWithType(path, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(java.nio.file.Path path, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        Class type = java.nio.file.Path.class;
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId((Object) path, type, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        this.serialize(path, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }
}
