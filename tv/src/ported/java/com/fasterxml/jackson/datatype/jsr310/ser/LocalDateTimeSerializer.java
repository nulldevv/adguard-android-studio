package com.fasterxml.jackson.datatype.jsr310.ser;

/** LocalDateTimeSerializer.java */
public class LocalDateTimeSerializer extends com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase {
    public static final com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer INSTANCE;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer localDateTimeSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer();
        INSTANCE = localDateTimeSerializer;
    }

    public LocalDateTimeSerializer() {
        this((java.time.format.DateTimeFormatter) null);
    }

    private LocalDateTimeSerializer(com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer localDateTimeSerializer, Boolean item, Boolean item2, java.time.format.DateTimeFormatter dateTimeFormatter) {
        super((com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) localDateTimeSerializer, item, item2, dateTimeFormatter, (com.fasterxml.jackson.annotation.JsonFormat$Shape) null);
    }

    public LocalDateTimeSerializer(java.time.format.DateTimeFormatter dateTimeFormatter) {
        super(java.time.LocalDateTime.class, dateTimeFormatter);
    }

    private final void _serializeAsArrayContents(java.time.LocalDateTime localDateTime, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        int value = localDateTime.getYear();
        jsonGenerator.writeNumber(value);
        int value2 = localDateTime.getMonthValue();
        jsonGenerator.writeNumber(value2);
        int value3 = localDateTime.getDayOfMonth();
        jsonGenerator.writeNumber(value3);
        int value4 = localDateTime.getHour();
        jsonGenerator.writeNumber(value4);
        int value5 = localDateTime.getMinute();
        jsonGenerator.writeNumber(value5);
        int value6 = localDateTime.getSecond();
        int value7 = localDateTime.getNano();
        if (value6 > 0) {
            jsonGenerator.writeNumber(value6);
            if (value7 <= 0) {
                return;
            }
            boolean flag = this.useNanoseconds(serializerProvider);
            if (!flag) {
                java.time.temporal.ChronoField chronoField = java.time.temporal.ChronoField.MILLI_OF_SECOND;
                int value8 = localDateTime.get((java.time.temporal.TemporalField) chronoField);
                jsonGenerator.writeNumber(value8);
                return;
            }
            jsonGenerator.writeNumber(value7);
            return;
        }
        if (value7 <= 0) {
            return;
        }
        jsonGenerator.writeNumber(value6);
        if (value7 <= 0) {
            return;
        }
        boolean flag2 = this.useNanoseconds(serializerProvider);
        if (!flag2) {
            java.time.temporal.ChronoField chronoField2 = java.time.temporal.ChronoField.MILLI_OF_SECOND;
            int value9 = localDateTime.get((java.time.temporal.TemporalField) chronoField2);
            jsonGenerator.writeNumber(value9);
            return;
        }
        jsonGenerator.writeNumber(value7);
    }

    public java.time.format.DateTimeFormatter _defaultFormatter() {
        return java.time.format.DateTimeFormatter.ISO_LOCAL_DATE_TIME;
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
        java.time.LocalDateTime localDateTime = (java.time.LocalDateTime) object;
        this.serialize(localDateTime, jsonGenerator, serializerProvider);
    }

    public void serialize(java.time.LocalDateTime localDateTime, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = localDateTime.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                return;
            }
            java.time.format.DateTimeFormatter dateTimeFormatter2 = this._defaultFormatter();
            String text2 = localDateTime.format(dateTimeFormatter2);
            jsonGenerator.writeString(text2);
            return;
        }
        jsonGenerator.writeStartArray();
        this._serializeAsArrayContents(localDateTime, jsonGenerator, serializerProvider);
        jsonGenerator.writeEndArray();
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        java.time.LocalDateTime localDateTime = (java.time.LocalDateTime) object;
        this.serializeWithType(localDateTime, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(java.time.LocalDateTime localDateTime, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        com.fasterxml.jackson.core.JsonToken jsonToken = this.serializationShape(serializerProvider);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId((Object) localDateTime, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        com.fasterxml.jackson.core.JsonToken jsonToken2 = writableTypeId2.valueShape;
        com.fasterxml.jackson.core.JsonToken jsonToken3 = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        if (jsonToken2 != jsonToken3) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = localDateTime.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
                return;
            }
            java.time.format.DateTimeFormatter dateTimeFormatter2 = this._defaultFormatter();
            String text2 = localDateTime.format(dateTimeFormatter2);
            jsonGenerator.writeString(text2);
            typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
            return;
        }
        this._serializeAsArrayContents(localDateTime, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase withFeatures(Boolean item, Boolean item2) {
        Boolean item3 = this._useTimestamp;
        java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
        com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer localDateTimeSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer(this, item3, item2, dateTimeFormatter);
        return localDateTimeSerializer;
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase withFormat(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        Boolean item2 = this._useNanoseconds;
        com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer localDateTimeSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer(this, item, item2, dateTimeFormatter);
        return localDateTimeSerializer;
    }
}
