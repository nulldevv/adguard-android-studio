package com.fasterxml.jackson.datatype.jsr310.ser;

/** MonthDaySerializer.java */
public class MonthDaySerializer extends com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase {
    public static final com.fasterxml.jackson.datatype.jsr310.ser.MonthDaySerializer INSTANCE;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.datatype.jsr310.ser.MonthDaySerializer monthDaySerializer = new com.fasterxml.jackson.datatype.jsr310.ser.MonthDaySerializer();
        INSTANCE = monthDaySerializer;
    }

    private MonthDaySerializer() {
        this((java.time.format.DateTimeFormatter) null);
    }

    private MonthDaySerializer(com.fasterxml.jackson.datatype.jsr310.ser.MonthDaySerializer monthDaySerializer, Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter) {
        super((com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) monthDaySerializer, item, dateTimeFormatter, (com.fasterxml.jackson.annotation.JsonFormat$Shape) null);
    }

    public MonthDaySerializer(java.time.format.DateTimeFormatter dateTimeFormatter) {
        super(java.time.MonthDay.class, dateTimeFormatter);
    }

    public void _serializeAsArrayContents(java.time.MonthDay monthDay, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        int value = monthDay.getMonthValue();
        jsonGenerator.writeNumber(value);
        int value2 = monthDay.getDayOfMonth();
        jsonGenerator.writeNumber(value2);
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
        boolean flag = this._useTimestampExplicitOnly(serializerProvider);
        if (!flag) {
            return com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        }
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        return jsonToken;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.time.MonthDay monthDay = (java.time.MonthDay) object;
        this.serialize(monthDay, jsonGenerator, serializerProvider);
    }

    public void serialize(java.time.MonthDay monthDay, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this._useTimestampExplicitOnly(serializerProvider);
        if (!flag) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = monthDay.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                return;
            }
            String text2 = monthDay.toString();
            jsonGenerator.writeString(text2);
            return;
        }
        jsonGenerator.writeStartArray();
        this._serializeAsArrayContents(monthDay, jsonGenerator, serializerProvider);
        jsonGenerator.writeEndArray();
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        java.time.MonthDay monthDay = (java.time.MonthDay) object;
        this.serializeWithType(monthDay, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(java.time.MonthDay monthDay, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        com.fasterxml.jackson.core.JsonToken jsonToken = this.serializationShape(serializerProvider);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId((Object) monthDay, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        com.fasterxml.jackson.core.JsonToken jsonToken2 = writableTypeId2.valueShape;
        com.fasterxml.jackson.core.JsonToken jsonToken3 = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        if (jsonToken2 != jsonToken3) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = monthDay.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
                return;
            }
            String text2 = monthDay.toString();
            jsonGenerator.writeString(text2);
            typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
            return;
        }
        this._serializeAsArrayContents(monthDay, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase withFormat(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        com.fasterxml.jackson.datatype.jsr310.ser.MonthDaySerializer monthDaySerializer = this.withFormatTyped(item, dateTimeFormatter, shape);
        return monthDaySerializer;
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.MonthDaySerializer withFormatTyped(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        return new com.fasterxml.jackson.datatype.jsr310.ser.MonthDaySerializer(this, item, dateTimeFormatter);
    }
}
