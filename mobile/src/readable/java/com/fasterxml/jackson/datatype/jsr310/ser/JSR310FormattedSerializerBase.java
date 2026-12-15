package com.fasterxml.jackson.datatype.jsr310.ser;

import com.fasterxml.jackson.annotation.JsonFormat$Value;
import com.fasterxml.jackson.annotation.JsonFormat$Feature;
import com.fasterxml.jackson.annotation.JsonFormat$Shape;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonStringFormatVisitor;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import java.lang.reflect.Type;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

abstract class JSR310FormattedSerializerBase extends JSR310SerializerBase implements ContextualSerializer {
    private static final long serialVersionUID = 1L;
    protected final DateTimeFormatter _formatter;
    protected transient volatile JavaType _integerListType;
    protected final JsonFormat$Shape _shape;
    protected final Boolean _useNanoseconds;
    protected final Boolean _useTimestamp;

    public JSR310FormattedSerializerBase(JSR310FormattedSerializerBase jSR310FormattedSerializerBase, Boolean value, Boolean value2, DateTimeFormatter dateTimeFormatter, JsonFormat$Shape shape) {
        super(jSR310FormattedSerializerBase.handledType());
        this._useTimestamp = value;
        this._useNanoseconds = value2;
        this._formatter = dateTimeFormatter;
        this._shape = shape;
    }

    public JSR310FormattedSerializerBase(JSR310FormattedSerializerBase jSR310FormattedSerializerBase, Boolean value, DateTimeFormatter dateTimeFormatter, JsonFormat$Shape shape) {
        this(jSR310FormattedSerializerBase, value, null, dateTimeFormatter, shape);
    }

    public JSR310FormattedSerializerBase(Class type) {
        this(type, null);
    }

    public JSR310FormattedSerializerBase(Class type, DateTimeFormatter dateTimeFormatter) {
        super(type);
        this._useTimestamp = null;
        this._useNanoseconds = null;
        this._shape = null;
        this._formatter = dateTimeFormatter;
    }

    public void _acceptTimestampVisitor(JsonFormatVisitorWrapper jsonFormatVisitorWrapper, JavaType javaType) {
        JsonArrayFormatVisitor jsonArrayFormatVisitor = jsonFormatVisitorWrapper.expectArrayFormat(this._integerListType(jsonFormatVisitorWrapper.getProvider()));
        if (jsonArrayFormatVisitor != null) {
            jsonArrayFormatVisitor.itemsFormat(JsonFormatTypes.INTEGER);
        }
    }

    public JavaType _integerListType(SerializerProvider serializerProvider) {
        JavaType javaType = this._integerListType;
        Object typeFactory = javaType;
        if (javaType == null) {
            typeFactory = serializerProvider.getTypeFactory().constructCollectionType(List.class, Integer.class);
            this._integerListType = (JavaType)typeFactory;
        }

        return (JavaType)typeFactory;
    }

    public DateTimeFormatter _useDateTimeFormatter(SerializerProvider serializerProvider, JsonFormat$Value value) {
        String pattern = value.getPattern();
        Locale locale;
        if (value.hasLocale()) {
            locale = value.getLocale();
        } else {
            locale = serializerProvider.getLocale();
        }

        DateTimeFormatter dateTimeFormatter;
        if (locale == null) {
            dateTimeFormatter = DateTimeFormatter.ofPattern(pattern);
        } else {
            dateTimeFormatter = DateTimeFormatter.ofPattern(pattern, locale);
        }

        DateTimeFormatter dateTimeFormatter2 = dateTimeFormatter;
        if (value.hasTimeZone()) {
            dateTimeFormatter2 = dateTimeFormatter.withZone(value.getTimeZone().toZoneId());
        }

        return dateTimeFormatter2;
    }

    public boolean _useTimestampExplicitOnly(SerializerProvider serializerProvider) {
        Boolean value = this._useTimestamp;
        return value != null ? value : false;
    }

    public void acceptJsonFormatVisitor(JsonFormatVisitorWrapper jsonFormatVisitorWrapper, JavaType javaType) {
        if (this.useTimestamp(jsonFormatVisitorWrapper.getProvider())) {
            this._acceptTimestampVisitor(jsonFormatVisitorWrapper, javaType);
        } else {
            JsonStringFormatVisitor jsonStringFormatVisitor = jsonFormatVisitorWrapper.expectStringFormat(javaType);
            if (jsonStringFormatVisitor != null) {
                jsonStringFormatVisitor.format(JsonValueFormat.DATE_TIME);
            }
        }
    }

    public JsonSerializer createContextual(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonFormat$Value value = this.findFormatOverrides(serializerProvider, beanProperty, this.handledType());
        if (value == null) {
            return this;
        } else {
            JsonFormat$Shape shape = value.getShape();
            Boolean value2;
            if (shape == JsonFormat$Shape.ARRAY || shape.isNumeric()) {
                value2 = Boolean.TRUE;
            } else if (shape == JsonFormat$Shape.STRING) {
                value2 = Boolean.FALSE;
            } else {
                value2 = null;
            }

            DateTimeFormatter dateTimeFormatter = this._formatter;
            if (value.hasPattern()) {
                dateTimeFormatter = this._useDateTimeFormatter(serializerProvider, value);
            }

            JSR310FormattedSerializerBase jSR310FormattedSerializerBase;
            if (shape == this._shape && value2 == this._useTimestamp && dateTimeFormatter == this._formatter) {
                jSR310FormattedSerializerBase = this;
            } else {
                jSR310FormattedSerializerBase = this.withFormat(value2, dateTimeFormatter, shape);
            }

            Boolean feature = value.getFeature(JsonFormat$Feature.WRITE_DATES_WITH_ZONE_ID);
            Boolean feature2 = value.getFeature(JsonFormat$Feature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS);
            return feature == null && feature2 == null ? jSR310FormattedSerializerBase : jSR310FormattedSerializerBase.withFeatures(feature, feature2);
        }
    }

    public JsonNode getSchema(SerializerProvider serializerProvider, Type type) {
        String text;
        if (serializerProvider.isEnabled(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)) {
            text = "array";
        } else {
            text = "string";
        }

        return this.createSchemaNode(text, true);
    }

    public SerializationFeature getTimestampsFeature() {
        return SerializationFeature.WRITE_DATES_AS_TIMESTAMPS;
    }

    public boolean useNanoseconds(SerializerProvider serializerProvider) {
        Boolean value = this._useNanoseconds;
        if (value != null) {
            return value;
        } else {
            JsonFormat$Shape shape = this._shape;
            boolean flag = true;
            if (shape != null) {
                if (shape == JsonFormat$Shape.NUMBER_INT) {
                    return false;
                }

                if (shape == JsonFormat$Shape.NUMBER_FLOAT) {
                    return true;
                }
            }

            if (serializerProvider == null || !serializerProvider.isEnabled(SerializationFeature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS)) {
                flag = false;
            }

            return flag;
        }
    }

    public boolean useTimestamp(SerializerProvider serializerProvider) {
        Boolean value = this._useTimestamp;
        if (value != null) {
            return value;
        } else {
            JsonFormat$Shape shape = this._shape;
            boolean flag = true;
            if (shape != null) {
                if (shape == JsonFormat$Shape.STRING) {
                    return false;
                }

                if (shape == JsonFormat$Shape.NUMBER_INT) {
                    return true;
                }
            }

            if (this._formatter != null || serializerProvider == null || !serializerProvider.isEnabled(this.getTimestampsFeature())) {
                flag = false;
            }

            return flag;
        }
    }

    public JSR310FormattedSerializerBase withFeatures(Boolean value) {
        return this;
    }

    public JSR310FormattedSerializerBase withFeatures(Boolean value, Boolean value2) {
        return this;
    }

    public abstract JSR310FormattedSerializerBase withFormat(Boolean value, DateTimeFormatter dateTimeFormatter, JsonFormat$Shape shape);
}
