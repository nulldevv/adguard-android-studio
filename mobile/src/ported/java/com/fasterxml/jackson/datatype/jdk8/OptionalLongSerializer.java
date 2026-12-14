package com.fasterxml.jackson.datatype.jdk8;

/** OptionalLongSerializer.java */
final class OptionalLongSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {
    static final com.fasterxml.jackson.datatype.jdk8.OptionalLongSerializer INSTANCE;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.datatype.jdk8.OptionalLongSerializer optionalLongSerializer = new com.fasterxml.jackson.datatype.jdk8.OptionalLongSerializer();
        INSTANCE = optionalLongSerializer;
    }

    public OptionalLongSerializer() {
        super(java.util.OptionalLong.class);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor jsonIntegerFormatVisitor = jsonFormatVisitorWrapper.expectIntegerFormat(javaType);
        if (jsonIntegerFormatVisitor == null) {
            return;
        }
        com.fasterxml.jackson.core.JsonParser$NumberType numberType = com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
        jsonIntegerFormatVisitor.numberType(numberType);
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, Object object) {
        java.util.OptionalLong optionalLong = (java.util.OptionalLong) object;
        return this.isEmpty(serializerProvider, optionalLong);
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.util.OptionalLong optionalLong) {
        if (optionalLong == null) {
            return true;
        }
        boolean flag = optionalLong.isPresent();
        if (flag) {
            return false;
        }
        return true;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.util.OptionalLong optionalLong = (java.util.OptionalLong) object;
        this.serialize(optionalLong, jsonGenerator, serializerProvider);
    }

    public void serialize(java.util.OptionalLong optionalLong, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = optionalLong.isPresent();
        if (!flag) {
            jsonGenerator.writeNull();
            return;
        }
        long value = optionalLong.getAsLong();
        jsonGenerator.writeNumber(value);
    }
}
