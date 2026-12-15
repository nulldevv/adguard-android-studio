package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat$Feature;
import com.fasterxml.jackson.annotation.JsonFormat$Value;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import java.util.Objects;

public abstract class ArraySerializerBase extends ContainerSerializer implements ContextualSerializer {
    protected final BeanProperty _property;
    protected final Boolean _unwrapSingle;

    public ArraySerializerBase(ArraySerializerBase arraySerializerBase) {
        super(arraySerializerBase._handledType, false);
        this._property = arraySerializerBase._property;
        this._unwrapSingle = arraySerializerBase._unwrapSingle;
    }

    public ArraySerializerBase(ArraySerializerBase arraySerializerBase, BeanProperty beanProperty) {
        super(arraySerializerBase._handledType, false);
        this._property = beanProperty;
        this._unwrapSingle = arraySerializerBase._unwrapSingle;
    }

    public ArraySerializerBase(ArraySerializerBase arraySerializerBase, BeanProperty beanProperty, Boolean value) {
        super(arraySerializerBase._handledType, false);
        this._property = beanProperty;
        this._unwrapSingle = value;
    }

    public ArraySerializerBase(Class type) {
        super(type);
        this._property = null;
        this._unwrapSingle = null;
    }

    public ArraySerializerBase(Class type, BeanProperty beanProperty) {
        super(type);
        this._property = beanProperty;
        this._unwrapSingle = null;
    }

    public final boolean _shouldUnwrapSingle(SerializerProvider serializerProvider) {
        Boolean value = this._unwrapSingle;
        return value == null ? serializerProvider.isEnabled(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) : value;
    }

    public abstract JsonSerializer _withResolved(BeanProperty beanProperty, Boolean value);

    public JsonSerializer createContextual(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        if (beanProperty != null) {
            JsonFormat$Value value = this.findFormatOverrides(serializerProvider, beanProperty, this.handledType());
            if (value != null) {
                Boolean feature = value.getFeature(JsonFormat$Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED);
                if (!Objects.equals(feature, this._unwrapSingle)) {
                    return this._withResolved(beanProperty, feature);
                }
            }
        }

        return this;
    }

    public void serialize(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (this._shouldUnwrapSingle(serializerProvider) && this.hasSingleElement(value)) {
            this.serializeContents(value, jsonGenerator, serializerProvider);
        } else {
            jsonGenerator.writeStartArray(value);
            this.serializeContents(value, jsonGenerator, serializerProvider);
            jsonGenerator.writeEndArray();
        }
    }

    public abstract void serializeContents(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    public final void serializeWithType(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        WritableTypeId writableTypeId = typeSerializer.writeTypePrefix(jsonGenerator, typeSerializer.typeId(value, JsonToken.START_ARRAY));
        jsonGenerator.setCurrentValue(value);
        this.serializeContents(value, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId);
    }
}
