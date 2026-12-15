package com.fasterxml.jackson.datatype.jsr310.ser;

import com.fasterxml.jackson.annotation.JsonFormat$Value;
import com.fasterxml.jackson.annotation.JsonFormat$Shape;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.JsonParser$NumberType;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat;
import com.fasterxml.jackson.datatype.jsr310.DecimalUtils;
import com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class DurationSerializer extends JSR310FormattedSerializerBase {
    public static final DurationSerializer INSTANCE = new DurationSerializer();
    private static final long serialVersionUID = 1L;
    private DurationUnitConverter _durationUnitConverter;

    private DurationSerializer() {
        super(Duration.class);
    }

    public DurationSerializer(DurationSerializer durationSerializer, DurationUnitConverter durationUnitConverter) {
        super(durationSerializer, durationSerializer._useTimestamp, durationSerializer._useNanoseconds, durationSerializer._formatter, durationSerializer._shape);
        this._durationUnitConverter = durationUnitConverter;
    }

    public DurationSerializer(DurationSerializer durationSerializer, Boolean value, Boolean value2, DateTimeFormatter dateTimeFormatter) {
        super(durationSerializer, value, value2, dateTimeFormatter, null);
    }

    public DurationSerializer(DurationSerializer durationSerializer, Boolean value, DateTimeFormatter dateTimeFormatter) {
        super(durationSerializer, value, dateTimeFormatter, null);
    }

    private BigDecimal _toNanos(Duration duration) {
        BigDecimal bigDecimal;
        if (duration.isNegative()) {
            duration = duration.abs();
            bigDecimal = DecimalUtils.toBigDecimal(duration.getSeconds(), duration.getNano()).negate();
        } else {
            bigDecimal = DecimalUtils.toBigDecimal(duration.getSeconds(), duration.getNano());
        }

        return bigDecimal;
    }

    public void _acceptTimestampVisitor(JsonFormatVisitorWrapper jsonFormatVisitorWrapper, JavaType javaType) {
        JsonIntegerFormatVisitor jsonIntegerFormatVisitor = jsonFormatVisitorWrapper.expectIntegerFormat(javaType);
        if (jsonIntegerFormatVisitor != null) {
            jsonIntegerFormatVisitor.numberType(JsonParser$NumberType.LONG);
            SerializerProvider provider = jsonFormatVisitorWrapper.getProvider();
            if (provider == null || !this.useNanoseconds(provider)) {
                jsonIntegerFormatVisitor.format(JsonValueFormat.UTC_MILLISEC);
            }
        }
    }

    public DateTimeFormatter _useDateTimeFormatter(SerializerProvider serializerProvider, JsonFormat$Value value) {
        return null;
    }

    public void acceptJsonFormatVisitor(JsonFormatVisitorWrapper jsonFormatVisitorWrapper, JavaType javaType) {
        super.acceptJsonFormatVisitor(jsonFormatVisitorWrapper, javaType);
    }

    public JsonSerializer createContextual(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        DurationSerializer durationSerializer = (DurationSerializer)super.createContextual(serializerProvider, beanProperty);
        JsonFormat$Value value = this.findFormatOverrides(serializerProvider, beanProperty, this.handledType());
        DurationSerializer durationSerializer2 = durationSerializer;
        if (value != null) {
            durationSerializer2 = durationSerializer;
            if (value.hasPattern()) {
                String pattern = value.getPattern();
                DurationUnitConverter durationUnitConverter = DurationUnitConverter.from(pattern);
                if (durationUnitConverter == null) {
                    serializerProvider.reportBadDefinition(
                        this.handledType(),
                        String.format("Bad 'pattern' definition (\"%s\") for `Duration`: expected one of [%s]", pattern, DurationUnitConverter.descForAllowed())
                    );
                }

                durationSerializer2 = durationSerializer.withConverter(durationUnitConverter);
            }
        }

        return durationSerializer2;
    }

    public JsonNode getSchema(SerializerProvider serializerProvider, Type type) {
        return super.getSchema(serializerProvider, type);
    }

    public SerializationFeature getTimestampsFeature() {
        return SerializationFeature.WRITE_DURATIONS_AS_TIMESTAMPS;
    }

    public JsonToken serializationShape(SerializerProvider serializerProvider) {
        if (this.useTimestamp(serializerProvider)) {
            return this.useNanoseconds(serializerProvider) ? JsonToken.VALUE_NUMBER_FLOAT : JsonToken.VALUE_NUMBER_INT;
        } else {
            return JsonToken.VALUE_STRING;
        }
    }

    public void serialize(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        this.serialize((Duration)value, jsonGenerator, serializerProvider);
    }

    public void serialize(Duration duration, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (this.useTimestamp(serializerProvider)) {
            if (this.useNanoseconds(serializerProvider)) {
                jsonGenerator.writeNumber(this._toNanos(duration));
            } else {
                DurationUnitConverter durationUnitConverter = this._durationUnitConverter;
                if (durationUnitConverter != null) {
                    jsonGenerator.writeNumber(durationUnitConverter.convert(duration));
                } else {
                    jsonGenerator.writeNumber(duration.toMillis());
                }
            }
        } else {
            jsonGenerator.writeString(duration.toString());
        }
    }

    public DurationSerializer withConverter(DurationUnitConverter durationUnitConverter) {
        return new DurationSerializer(this, durationUnitConverter);
    }

    public JSR310FormattedSerializerBase withFeatures(Boolean value, Boolean value2) {
        return new DurationSerializer(this, super._useTimestamp, value2, super._formatter);
    }

    public DurationSerializer withFormat(Boolean value, DateTimeFormatter dateTimeFormatter, JsonFormat$Shape shape) {
        return new DurationSerializer(this, value, dateTimeFormatter);
    }

}
