package com.fasterxml.jackson.datatype.jsr310.ser;

/** OffsetTimeSerializer.java */
public class OffsetTimeSerializer extends com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase {
    public static final com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer INSTANCE;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer offsetTimeSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer();
        INSTANCE = offsetTimeSerializer;
    }

    public OffsetTimeSerializer() {
        super(java.time.OffsetTime.class);
    }

    public OffsetTimeSerializer(com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer offsetTimeSerializer, Boolean item, Boolean item2, java.time.format.DateTimeFormatter dateTimeFormatter) {
        super((com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) offsetTimeSerializer, item, item2, dateTimeFormatter, (com.fasterxml.jackson.annotation.JsonFormat$Shape) null);
    }

    public OffsetTimeSerializer(com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer offsetTimeSerializer, Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter) {
        this(offsetTimeSerializer, item, (Boolean) null, dateTimeFormatter);
    }

    private final void _serializeAsArrayContents(java.time.OffsetTime offsetTime, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        int value = offsetTime.getHour();
        jsonGenerator.writeNumber(value);
        int value2 = offsetTime.getMinute();
        jsonGenerator.writeNumber(value2);
        int value3 = offsetTime.getSecond();
        int value4 = offsetTime.getNano();
        if (value3 > 0) {
            jsonGenerator.writeNumber(value3);
            if (value4 <= 0) {
                java.time.ZoneOffset zoneOffset = offsetTime.getOffset();
                String text = zoneOffset.toString();
                jsonGenerator.writeString(text);
                return;
            }
            boolean flag = this.useNanoseconds(serializerProvider);
            if (!flag) {
                java.time.temporal.ChronoField chronoField = java.time.temporal.ChronoField.MILLI_OF_SECOND;
                int value5 = offsetTime.get((java.time.temporal.TemporalField) chronoField);
                jsonGenerator.writeNumber(value5);
                java.time.ZoneOffset zoneOffset2 = offsetTime.getOffset();
                String text2 = zoneOffset2.toString();
                jsonGenerator.writeString(text2);
                return;
            }
            jsonGenerator.writeNumber(value4);
            java.time.ZoneOffset zoneOffset3 = offsetTime.getOffset();
            String text3 = zoneOffset3.toString();
            jsonGenerator.writeString(text3);
            return;
        }
        if (value4 <= 0) {
            java.time.ZoneOffset zoneOffset4 = offsetTime.getOffset();
            String text4 = zoneOffset4.toString();
            jsonGenerator.writeString(text4);
            return;
        }
        jsonGenerator.writeNumber(value3);
        if (value4 <= 0) {
            java.time.ZoneOffset zoneOffset5 = offsetTime.getOffset();
            String text5 = zoneOffset5.toString();
            jsonGenerator.writeString(text5);
            return;
        }
        boolean flag2 = this.useNanoseconds(serializerProvider);
        if (!flag2) {
            java.time.temporal.ChronoField chronoField2 = java.time.temporal.ChronoField.MILLI_OF_SECOND;
            int value6 = offsetTime.get((java.time.temporal.TemporalField) chronoField2);
            jsonGenerator.writeNumber(value6);
            java.time.ZoneOffset zoneOffset6 = offsetTime.getOffset();
            String text6 = zoneOffset6.toString();
            jsonGenerator.writeString(text6);
            return;
        }
        jsonGenerator.writeNumber(value4);
        java.time.ZoneOffset zoneOffset7 = offsetTime.getOffset();
        String text7 = zoneOffset7.toString();
        jsonGenerator.writeString(text7);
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
        java.time.OffsetTime offsetTime = (java.time.OffsetTime) object;
        this.serialize(offsetTime, jsonGenerator, serializerProvider);
    }

    public void serialize(java.time.OffsetTime offsetTime, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = offsetTime.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                return;
            }
            String text2 = offsetTime.toString();
            jsonGenerator.writeString(text2);
            return;
        }
        jsonGenerator.writeStartArray();
        this._serializeAsArrayContents(offsetTime, jsonGenerator, serializerProvider);
        jsonGenerator.writeEndArray();
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        java.time.OffsetTime offsetTime = (java.time.OffsetTime) object;
        this.serializeWithType(offsetTime, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(java.time.OffsetTime offsetTime, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        com.fasterxml.jackson.core.JsonToken jsonToken = this.serializationShape(serializerProvider);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId((Object) offsetTime, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        com.fasterxml.jackson.core.JsonToken jsonToken2 = writableTypeId2.valueShape;
        com.fasterxml.jackson.core.JsonToken jsonToken3 = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        if (jsonToken2 != jsonToken3) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = offsetTime.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
                return;
            }
            String text2 = offsetTime.toString();
            jsonGenerator.writeString(text2);
            typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
            return;
        }
        this._serializeAsArrayContents(offsetTime, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase withFeatures(Boolean item, Boolean item2) {
        Boolean item3 = this._useTimestamp;
        java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
        com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer offsetTimeSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer(this, item3, item2, dateTimeFormatter);
        return offsetTimeSerializer;
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase withFormat(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer offsetTimeSerializer = this.withFormatTyped(item, dateTimeFormatter, shape);
        return offsetTimeSerializer;
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer withFormatTyped(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        return new com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer(this, item, dateTimeFormatter);
    }
}
