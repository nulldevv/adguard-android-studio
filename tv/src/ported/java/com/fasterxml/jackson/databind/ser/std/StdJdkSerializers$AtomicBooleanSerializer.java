package com.fasterxml.jackson.databind.ser.std;

/** StdJdkSerializers.java */
public class StdJdkSerializers$AtomicBooleanSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {
    public StdJdkSerializers$AtomicBooleanSerializer() {
        super(java.util.concurrent.atomic.AtomicBoolean.class, false);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        jsonFormatVisitorWrapper.expectBooleanFormat(javaType);
    }

    public com.fasterxml.jackson.databind.JsonNode getSchema(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.lang.reflect.Type type) {
        com.fasterxml.jackson.databind.node.ObjectNode objectNode = this.createSchemaNode("boolean", true);
        return objectNode;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = (java.util.concurrent.atomic.AtomicBoolean) object;
        this.serialize(atomicBoolean, jsonGenerator, serializerProvider);
    }

    public void serialize(java.util.concurrent.atomic.AtomicBoolean atomicBoolean, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = atomicBoolean.get();
        jsonGenerator.writeBoolean(flag);
    }
}
