package com.fasterxml.jackson.datatype.jsr310.ser;

/** YearSerializer.java */
public class YearSerializer extends com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase {
    public static final com.fasterxml.jackson.datatype.jsr310.ser.YearSerializer INSTANCE;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.datatype.jsr310.ser.YearSerializer yearSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.YearSerializer();
        INSTANCE = yearSerializer;
    }

    public YearSerializer() {
        this((java.time.format.DateTimeFormatter) null);
    }

    public YearSerializer(com.fasterxml.jackson.datatype.jsr310.ser.YearSerializer yearSerializer, Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter) {
        super((com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) yearSerializer, item, dateTimeFormatter, (com.fasterxml.jackson.annotation.JsonFormat$Shape) null);
    }

    public YearSerializer(java.time.format.DateTimeFormatter dateTimeFormatter) {
        super(java.time.Year.class, dateTimeFormatter);
    }

    public void _acceptTimestampVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor jsonIntegerFormatVisitor = jsonFormatVisitorWrapper.expectIntegerFormat(javaType);
        if (jsonIntegerFormatVisitor == null) {
            return;
        }
        com.fasterxml.jackson.core.JsonParser$NumberType numberType = com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
        jsonIntegerFormatVisitor.numberType(numberType);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        super.acceptJsonFormatVisitor(jsonFormatVisitorWrapper, javaType);
    }

    public com.fasterxml.jackson.databind.JsonSerializer createContextual(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        return super.createContextual(serializerProvider, beanProperty);
    }

    public com.fasterxml.jackson.databind.JsonNode getSchema(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.lang.reflect.Type type) {
        return super.getSchema(serializerProvider, type);
    }

    public com.fasterxml.jackson.core.JsonToken serializationShape(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            return com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        }
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
        return jsonToken;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.time.Year year = (java.time.Year) object;
        this.serialize(year, jsonGenerator, serializerProvider);
    }

    public void serialize(java.time.Year year, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = year.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                return;
            }
            String text2 = year.toString();
            jsonGenerator.writeString(text2);
            return;
        }
        int value = year.getValue();
        jsonGenerator.writeNumber(value);
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase withFormat(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        com.fasterxml.jackson.datatype.jsr310.ser.YearSerializer yearSerializer = this.withFormatTyped(item, dateTimeFormatter, shape);
        return yearSerializer;
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.YearSerializer withFormatTyped(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        return new com.fasterxml.jackson.datatype.jsr310.ser.YearSerializer(this, item, dateTimeFormatter);
    }
}
