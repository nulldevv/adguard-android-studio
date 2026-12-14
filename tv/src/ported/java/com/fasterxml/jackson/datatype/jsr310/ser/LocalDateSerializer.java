package com.fasterxml.jackson.datatype.jsr310.ser;

/** LocalDateSerializer.java */
public class LocalDateSerializer extends com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase {
    public static final com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer INSTANCE;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer localDateSerializer = new com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer();
        INSTANCE = localDateSerializer;
    }

    public LocalDateSerializer() {
        super(java.time.LocalDate.class);
    }

    public LocalDateSerializer(com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer localDateSerializer, Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        super((com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) localDateSerializer, item, dateTimeFormatter, shape);
    }

    public LocalDateSerializer(java.time.format.DateTimeFormatter dateTimeFormatter) {
        super(java.time.LocalDate.class, dateTimeFormatter);
    }

    public void _serializeAsArrayContents(java.time.LocalDate localDate, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        int value = localDate.getYear();
        jsonGenerator.writeNumber(value);
        int value2 = localDate.getMonthValue();
        jsonGenerator.writeNumber(value2);
        int value3 = localDate.getDayOfMonth();
        jsonGenerator.writeNumber(value3);
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.SerializerProvider serializerProvider = ((com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) jsonFormatVisitorWrapper).getProvider();
        if (serializerProvider == null) {
            com.fasterxml.jackson.databind.jsonFormatVisitors.JsonStringFormatVisitor jsonStringFormatVisitor = jsonFormatVisitorWrapper.expectStringFormat(javaType);
            if (jsonStringFormatVisitor == null) {
                return;
            }
            com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat jsonValueFormat = com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.DATE;
            ((com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) jsonStringFormatVisitor).format(jsonValueFormat);
            return;
        }
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            com.fasterxml.jackson.databind.jsonFormatVisitors.JsonStringFormatVisitor jsonStringFormatVisitor2 = jsonFormatVisitorWrapper.expectStringFormat(javaType);
            if (jsonStringFormatVisitor2 == null) {
                return;
            }
            com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat jsonValueFormat2 = com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.DATE;
            ((com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) jsonStringFormatVisitor2).format(jsonValueFormat2);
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
        com.fasterxml.jackson.annotation.JsonFormat$Shape shape = this._shape;
        com.fasterxml.jackson.annotation.JsonFormat$Shape shape2 = com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER_INT;
        if (shape != shape2) {
            return com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        }
        return com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.time.LocalDate localDate = (java.time.LocalDate) object;
        this.serialize(localDate, jsonGenerator, serializerProvider);
    }

    public void serialize(java.time.LocalDate localDate, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.useTimestamp(serializerProvider);
        if (!flag) {
            java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
            if (dateTimeFormatter != null) {
                String text = localDate.format(dateTimeFormatter);
                jsonGenerator.writeString(text);
                return;
            }
            String text2 = localDate.toString();
            jsonGenerator.writeString(text2);
            return;
        }
        com.fasterxml.jackson.annotation.JsonFormat$Shape shape = this._shape;
        com.fasterxml.jackson.annotation.JsonFormat$Shape shape2 = com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER_INT;
        if (shape != shape2) {
            jsonGenerator.writeStartArray();
            this._serializeAsArrayContents(localDate, jsonGenerator, serializerProvider);
            jsonGenerator.writeEndArray();
            return;
        }
        long value = localDate.toEpochDay();
        jsonGenerator.writeNumber(value);
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        java.time.LocalDate localDate = (java.time.LocalDate) object;
        this.serializeWithType(localDate, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(java.time.LocalDate localDate, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        com.fasterxml.jackson.core.JsonToken jsonToken = this.serializationShape(serializerProvider);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId((Object) localDate, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        int[] array = com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
        com.fasterxml.jackson.core.JsonToken jsonToken2 = writableTypeId2.valueShape;
        int value = ((Enum) jsonToken2).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            this._serializeAsArrayContents(localDate, jsonGenerator, serializerProvider);
            typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
            return;
        }
        if (value2 == 2) {
            long value3 = localDate.toEpochDay();
            jsonGenerator.writeNumber(value3);
            typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
            return;
        }
        java.time.format.DateTimeFormatter dateTimeFormatter = this._formatter;
        if (dateTimeFormatter != null) {
            String text = localDate.format(dateTimeFormatter);
            jsonGenerator.writeString(text);
            typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
            return;
        }
        String text2 = localDate.toString();
        jsonGenerator.writeString(text2);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase withFormat(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer localDateSerializer = this.withFormatTyped(item, dateTimeFormatter, shape);
        return localDateSerializer;
    }

    public com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer withFormatTyped(Boolean item, java.time.format.DateTimeFormatter dateTimeFormatter, com.fasterxml.jackson.annotation.JsonFormat$Shape shape) {
        return new com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer(this, item, dateTimeFormatter, shape);
    }
}
