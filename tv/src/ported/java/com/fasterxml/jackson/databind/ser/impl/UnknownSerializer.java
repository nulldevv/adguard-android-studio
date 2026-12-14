package com.fasterxml.jackson.databind.ser.impl;

/** UnknownSerializer.java */
public class UnknownSerializer extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    public UnknownSerializer() {
        super(Object.class);
    }

    public UnknownSerializer(Class type) {
        super(type, false);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        jsonFormatVisitorWrapper.expectAnyFormat(javaType);
    }

    public void failForEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, Object object) {
        Class type = this.handledType();
        Class type2 = object.getClass();
        String text = type2.getName();
        Object[] array = new Object[] {text};
        String text2 = String.format("No serializer found for class %s and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)", array);
        ((com.fasterxml.jackson.databind.DatabindContext) serializerProvider).reportBadDefinition(type, text2);
    }

    public com.fasterxml.jackson.databind.JsonNode getSchema(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.lang.reflect.Type type) {
        return null;
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, Object object) {
        return true;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.SerializationFeature serializationFeature = com.fasterxml.jackson.databind.SerializationFeature.FAIL_ON_EMPTY_BEANS;
        boolean flag = serializerProvider.isEnabled(serializationFeature);
        if (!flag) {
            jsonGenerator.writeStartObject(object, 0);
            jsonGenerator.writeEndObject();
            return;
        }
        this.failForEmpty(serializerProvider, object);
        jsonGenerator.writeStartObject(object, 0);
        jsonGenerator.writeEndObject();
    }

    public final void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        com.fasterxml.jackson.databind.SerializationFeature serializationFeature = com.fasterxml.jackson.databind.SerializationFeature.FAIL_ON_EMPTY_BEANS;
        boolean flag = serializerProvider.isEnabled(serializationFeature);
        if (!flag) {
            com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_OBJECT;
            com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId(object, jsonToken);
            com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
            typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
            return;
        }
        this.failForEmpty(serializerProvider, object);
        com.fasterxml.jackson.core.JsonToken jsonToken2 = com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId3 = typeSerializer.typeId(object, jsonToken2);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId4 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId3);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId4);
    }
}
