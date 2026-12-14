package com.fasterxml.jackson.databind.ser.std;

/** ClassSerializer.java */
public class ClassSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {
    public ClassSerializer() {
        super(Class.class, false);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        this.visitStringFormat(jsonFormatVisitorWrapper, javaType);
    }

    public com.fasterxml.jackson.databind.JsonNode getSchema(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.lang.reflect.Type type) {
        com.fasterxml.jackson.databind.node.ObjectNode objectNode = this.createSchemaNode("string", true);
        return objectNode;
    }

    public void serialize(Class type, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        String text = type.getName();
        jsonGenerator.writeString(text);
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        Class type = (Class) object;
        this.serialize(type, jsonGenerator, serializerProvider);
    }
}
