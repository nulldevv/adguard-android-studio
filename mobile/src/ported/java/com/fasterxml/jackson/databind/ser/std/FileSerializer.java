package com.fasterxml.jackson.databind.ser.std;

/** FileSerializer.java */
public class FileSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {
    public FileSerializer() {
        super(java.io.File.class);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        this.visitStringFormat(jsonFormatVisitorWrapper, javaType);
    }

    public com.fasterxml.jackson.databind.JsonNode getSchema(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.lang.reflect.Type type) {
        com.fasterxml.jackson.databind.node.ObjectNode objectNode = this.createSchemaNode("string", true);
        return objectNode;
    }

    public void serialize(java.io.File file, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        String text = file.getAbsolutePath();
        jsonGenerator.writeString(text);
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.io.File file = (java.io.File) object;
        this.serialize(file, jsonGenerator, serializerProvider);
    }
}
