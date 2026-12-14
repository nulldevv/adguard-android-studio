package com.fasterxml.jackson.datatype.jdk8;

/** OptionalDoubleSerializer.java */
public class OptionalDoubleSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {
    static final com.fasterxml.jackson.datatype.jdk8.OptionalDoubleSerializer INSTANCE;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.datatype.jdk8.OptionalDoubleSerializer optionalDoubleSerializer = new com.fasterxml.jackson.datatype.jdk8.OptionalDoubleSerializer();
        INSTANCE = optionalDoubleSerializer;
    }

    public OptionalDoubleSerializer() {
        super(java.util.OptionalDouble.class);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.jsonFormatVisitors.JsonNumberFormatVisitor jsonNumberFormatVisitor = jsonFormatVisitorWrapper.expectNumberFormat(javaType);
        if (jsonNumberFormatVisitor == null) {
            return;
        }
        com.fasterxml.jackson.core.JsonParser$NumberType numberType = com.fasterxml.jackson.core.JsonParser$NumberType.DOUBLE;
        jsonNumberFormatVisitor.numberType(numberType);
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, Object object) {
        java.util.OptionalDouble optionalDouble = (java.util.OptionalDouble) object;
        return this.isEmpty(serializerProvider, optionalDouble);
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.util.OptionalDouble optionalDouble) {
        if (optionalDouble == null) {
            return true;
        }
        boolean flag = optionalDouble.isPresent();
        if (flag) {
            return false;
        }
        return true;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.util.OptionalDouble optionalDouble = (java.util.OptionalDouble) object;
        this.serialize(optionalDouble, jsonGenerator, serializerProvider);
    }

    public void serialize(java.util.OptionalDouble optionalDouble, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = optionalDouble.isPresent();
        if (!flag) {
            jsonGenerator.writeNull();
            return;
        }
        double value = optionalDouble.getAsDouble();
        jsonGenerator.writeNumber(value);
    }
}
