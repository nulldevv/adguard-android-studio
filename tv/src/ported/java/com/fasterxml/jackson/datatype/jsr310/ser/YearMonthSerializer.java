package com.fasterxml.jackson.datatype.jsr310.ser;

/** YearMonthSerializer.java */
public class YearMonthSerializer extends com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase {
    public static final com.fasterxml.jackson.datatype.jsr310.ser.YearMonthSerializer INSTANCE;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.datatype.jsr310.ser.YearMonthSerializer yearMonthSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.YearMonthSerializer();
        INSTANCE = yearMonthSerializer;
    }

    private YearMonthSerializer() {
        this((java.time.format.DateTimeFormatter) null);
    }

    private YearMonthSerializer(com.fasterxml.jackson.datatype.jsr310.ser.YearMonthSerializer yearMonthSerializer, Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter) {
        super((com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) yearMonthSerializer, item, dateTimeFormatter, (com.fasterxml.jackson.annotation.JsonFormat$Shape) null);
    }

    public YearMonthSerializer(java.time.format.DateTimeFormatter dateTimeFormatter) {
        super(java.time.YearMonth.class, dateTimeFormatter);
    }

    public void _acceptTimestampVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.SerializerProvider serializerProvider = ((com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) jsonFormatVisitorWrapper).getProvider();
        if (serializerProvider == null) {
            com.fasterxml.jackson.databind.jsonFormatVisitors.JsonStringFormatVisitor jsonStringFormatVisitor = jsonFormatVisitorWrapper.expectStringFormat(javaType);
            if (jsonStringFormatVisitor == null) {
                return;
            }
            com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat jsonValueFormat = com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.DATE_TIME;
            ((com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) jsonStringFormatVisitor).format(jsonValueFormat);
            return;
        }
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            com.fasterxml.jackson.databind.jsonFormatVisitors.JsonStringFormatVisitor jsonStringFormatVisitor2 = jsonFormatVisitorWrapper.expectStringFormat(javaType);
            if (jsonStringFormatVisitor2 == null) {
                return;
            }
            com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat jsonValueFormat2 = com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.DATE_TIME;
            ((com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) jsonStringFormatVisitor2).format(jsonValueFormat2);
            return;
        }
        super._acceptTimestampVisitor(jsonFormatVisitorWrapper, javaType);
    }

    public void _serializeAsArrayContents(java.time.YearMonth yearMonth, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        int value = yearMonth.getYear();
        jsonGenerator.writeNumber(value);
        int value2 = yearMonth.getMonthValue();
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
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            return com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        }
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        return jsonToken;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.time.YearMonth yearMonth = (java.time.YearMonth) object;
        this.serialize(yearMonth, jsonGenerator, serializerProvider);
    }

    public void serialize(java.time.YearMonth yearMonth, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = yearMonth.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                return;
            }
            String text2 = yearMonth.toString();
            jsonGenerator.writeString(text2);
            return;
        }
        jsonGenerator.writeStartArray();
        this._serializeAsArrayContents(yearMonth, jsonGenerator, serializerProvider);
        jsonGenerator.writeEndArray();
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        java.time.YearMonth yearMonth = (java.time.YearMonth) object;
        this.serializeWithType(yearMonth, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(java.time.YearMonth yearMonth, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        com.fasterxml.jackson.core.JsonToken jsonToken = this.serializationShape(serializerProvider);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId((Object) yearMonth, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        com.fasterxml.jackson.core.JsonToken jsonToken2 = writableTypeId2.valueShape;
        com.fasterxml.jackson.core.JsonToken jsonToken3 = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        if (jsonToken2 != jsonToken3) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = yearMonth.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
                return;
            }
            String text2 = yearMonth.toString();
            jsonGenerator.writeString(text2);
            typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
            return;
        }
        this._serializeAsArrayContents(yearMonth, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase withFormat(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        com.fasterxml.jackson.datatype.jsr310.ser.YearMonthSerializer yearMonthSerializer = this.withFormatTyped(item, dateTimeFormatter, shape);
        return yearMonthSerializer;
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.YearMonthSerializer withFormatTyped(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        return new com.fasterxml.jackson.datatype.jsr310.ser.YearMonthSerializer(this, item, dateTimeFormatter);
    }
}
