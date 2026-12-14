package com.fasterxml.jackson.datatype.jsr310.ser;

/** LocalTimeSerializer.java */
public class LocalTimeSerializer extends com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase {
    public static final com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer INSTANCE;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer localTimeSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer();
        INSTANCE = localTimeSerializer;
    }

    public LocalTimeSerializer() {
        this((java.time.format.DateTimeFormatter) null);
    }

    public LocalTimeSerializer(com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer localTimeSerializer, Boolean item, Boolean item2, java.time.format.DateTimeFormatter dateTimeFormatter) {
        super((com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) localTimeSerializer, item, item2, dateTimeFormatter, (com.fasterxml.jackson.annotation.JsonFormat$Shape) null);
    }

    public LocalTimeSerializer(com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer localTimeSerializer, Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter) {
        this(localTimeSerializer, item, (Boolean) null, dateTimeFormatter);
    }

    public LocalTimeSerializer(java.time.format.DateTimeFormatter dateTimeFormatter) {
        super(java.time.LocalTime.class, dateTimeFormatter);
    }

    private final void _serializeAsArrayContents(java.time.LocalTime localTime, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        int value = localTime.getHour();
        jsonGenerator.writeNumber(value);
        int value2 = localTime.getMinute();
        jsonGenerator.writeNumber(value2);
        int value3 = localTime.getSecond();
        int value4 = localTime.getNano();
        if (value3 > 0) {
            jsonGenerator.writeNumber(value3);
            if (value4 <= 0) {
                return;
            }
            boolean flag = this.useNanoseconds(serializerProvider);
            if (!flag) {
                java.time.temporal.ChronoField chronoField = java.time.temporal.ChronoField.MILLI_OF_SECOND;
                int value5 = localTime.get((java.time.temporal.TemporalField) chronoField);
                jsonGenerator.writeNumber(value5);
                return;
            }
            jsonGenerator.writeNumber(value4);
            return;
        }
        if (value4 <= 0) {
            return;
        }
        jsonGenerator.writeNumber(value3);
        if (value4 <= 0) {
            return;
        }
        boolean flag2 = this.useNanoseconds(serializerProvider);
        if (!flag2) {
            java.time.temporal.ChronoField chronoField2 = java.time.temporal.ChronoField.MILLI_OF_SECOND;
            int value6 = localTime.get((java.time.temporal.TemporalField) chronoField2);
            jsonGenerator.writeNumber(value6);
            return;
        }
        jsonGenerator.writeNumber(value4);
    }

    public java.time.format.DateTimeFormatter _defaultFormatter() {
        return java.time.format.DateTimeFormatter.ISO_LOCAL_TIME;
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.SerializerProvider serializerProvider = ((com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) jsonFormatVisitorWrapper).getProvider();
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            com.fasterxml.jackson.databind.jsonFormatVisitors.JsonStringFormatVisitor jsonStringFormatVisitor = jsonFormatVisitorWrapper.expectStringFormat(javaType);
            if (jsonStringFormatVisitor == null) {
                return;
            }
            com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat jsonValueFormat = com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.TIME;
            ((com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) jsonStringFormatVisitor).format(jsonValueFormat);
            return;
        }
        this._acceptTimestampVisitor(jsonFormatVisitorWrapper, javaType);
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
        java.time.LocalTime localTime = (java.time.LocalTime) object;
        this.serialize(localTime, jsonGenerator, serializerProvider);
    }

    public void serialize(java.time.LocalTime localTime, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = localTime.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                return;
            }
            java.time.format.DateTimeFormatter dateTimeFormatter2 = this._defaultFormatter();
            String text2 = localTime.format(dateTimeFormatter2);
            jsonGenerator.writeString(text2);
            return;
        }
        jsonGenerator.writeStartArray();
        this._serializeAsArrayContents(localTime, jsonGenerator, serializerProvider);
        jsonGenerator.writeEndArray();
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        java.time.LocalTime localTime = (java.time.LocalTime) object;
        this.serializeWithType(localTime, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(java.time.LocalTime localTime, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        com.fasterxml.jackson.core.JsonToken jsonToken = this.serializationShape(serializerProvider);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId((Object) localTime, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        com.fasterxml.jackson.core.JsonToken jsonToken2 = writableTypeId2.valueShape;
        com.fasterxml.jackson.core.JsonToken jsonToken3 = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        if (jsonToken2 != jsonToken3) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = localTime.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
                return;
            }
            java.time.format.DateTimeFormatter dateTimeFormatter2 = this._defaultFormatter();
            String text2 = localTime.format(dateTimeFormatter2);
            jsonGenerator.writeString(text2);
            typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
            return;
        }
        this._serializeAsArrayContents(localTime, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase withFeatures(Boolean item, Boolean item2) {
        Boolean item3 = this._useTimestamp;
        java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
        com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer localTimeSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer(this, item3, item2, dateTimeFormatter);
        return localTimeSerializer;
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase withFormat(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer localTimeSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer(this, item, dateTimeFormatter);
        return localTimeSerializer;
    }
}
