package com.fasterxml.jackson.datatype.jdk8;

/** OptionalIntSerializer.java */
final class OptionalIntSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {
    static final com.fasterxml.jackson.datatype.jdk8.OptionalIntSerializer INSTANCE;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.datatype.jdk8.OptionalIntSerializer optionalIntSerializer = new com.fasterxml.jackson.datatype.jdk8.OptionalIntSerializer();
        INSTANCE = optionalIntSerializer;
    }

    public OptionalIntSerializer() {
        super(java.util.OptionalInt.class);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor jsonIntegerFormatVisitor = jsonFormatVisitorWrapper.expectIntegerFormat(javaType);
        if (jsonIntegerFormatVisitor == null) {
            return;
        }
        com.fasterxml.jackson.core.JsonParser$NumberType numberType = com.fasterxml.jackson.core.JsonParser$NumberType.INT;
        jsonIntegerFormatVisitor.numberType(numberType);
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, Object object) {
        java.util.OptionalInt optionalInt = (java.util.OptionalInt) object;
        return this.isEmpty(serializerProvider, optionalInt);
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.util.OptionalInt optionalInt) {
        if (optionalInt == null) {
            return true;
        }
        boolean flag = optionalInt.isPresent();
        if (flag) {
            return false;
        }
        return true;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.util.OptionalInt optionalInt = (java.util.OptionalInt) object;
        this.serialize(optionalInt, jsonGenerator, serializerProvider);
    }

    public void serialize(java.util.OptionalInt optionalInt, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = optionalInt.isPresent();
        if (!flag) {
            jsonGenerator.writeNull();
            return;
        }
        int value = optionalInt.getAsInt();
        jsonGenerator.writeNumber(value);
    }
}
