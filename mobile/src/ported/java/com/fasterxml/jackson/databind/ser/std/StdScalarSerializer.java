package com.fasterxml.jackson.databind.ser.std;

/** StdScalarSerializer.java */
public abstract class StdScalarSerializer extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    public StdScalarSerializer(com.fasterxml.jackson.databind.ser.std.StdScalarSerializer stdScalarSerializer) {
        super((com.fasterxml.jackson.databind.ser.std.StdSerializer) stdScalarSerializer);
    }

    public StdScalarSerializer(Class type) {
        super(type);
    }

    public StdScalarSerializer(Class type, boolean flag) {
        super(type);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        this.visitStringFormat(jsonFormatVisitorWrapper, javaType);
    }

    public com.fasterxml.jackson.databind.JsonNode getSchema(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.lang.reflect.Type type) {
        com.fasterxml.jackson.databind.node.ObjectNode objectNode = this.createSchemaNode("string", true);
        return objectNode;
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId(object, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        this.serialize(object, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }
}
