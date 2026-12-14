package com.fasterxml.jackson.databind.ser.std;

/** StdJdkSerializers.java */
public class StdJdkSerializers$AtomicLongSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {
    public StdJdkSerializers$AtomicLongSerializer() {
        super(java.util.concurrent.atomic.AtomicLong.class, false);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.core.JsonParser$NumberType numberType = com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
        this.visitIntFormat(jsonFormatVisitorWrapper, javaType, numberType);
    }

    public com.fasterxml.jackson.databind.JsonNode getSchema(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.lang.reflect.Type type) {
        com.fasterxml.jackson.databind.node.ObjectNode objectNode = this.createSchemaNode("integer", true);
        return objectNode;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.util.concurrent.atomic.AtomicLong atomicLong = (java.util.concurrent.atomic.AtomicLong) object;
        this.serialize(atomicLong, jsonGenerator, serializerProvider);
    }

    public void serialize(java.util.concurrent.atomic.AtomicLong atomicLong, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        long value = atomicLong.get();
        jsonGenerator.writeNumber(value);
    }
}
