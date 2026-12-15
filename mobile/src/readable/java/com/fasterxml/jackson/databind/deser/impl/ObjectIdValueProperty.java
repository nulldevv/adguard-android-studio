package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import java.lang.annotation.Annotation;

public final class ObjectIdValueProperty extends SettableBeanProperty {
    private static final long serialVersionUID = 1L;
    protected final ObjectIdReader _objectIdReader;

    public ObjectIdValueProperty(ObjectIdReader objectIdReader, PropertyMetadata propertyMetadata) {
        super(objectIdReader.propertyName, objectIdReader.getIdType(), propertyMetadata, objectIdReader.getDeserializer());
        this._objectIdReader = objectIdReader;
    }

    public ObjectIdValueProperty(ObjectIdValueProperty objectIdValueProperty, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider) {
        super(objectIdValueProperty, jsonDeserializer, nullValueProvider);
        this._objectIdReader = objectIdValueProperty._objectIdReader;
    }

    public ObjectIdValueProperty(ObjectIdValueProperty objectIdValueProperty, PropertyName propertyName) {
        super(objectIdValueProperty, propertyName);
        this._objectIdReader = objectIdValueProperty._objectIdReader;
    }

    public void deserializeAndSet(JsonParser jsonParser, DeserializationContext deserializationContext, Object value) {
        this.deserializeSetAndReturn(jsonParser, deserializationContext, value);
    }

    public Object deserializeSetAndReturn(JsonParser jsonParser, DeserializationContext deserializationContext, Object value) {
        if (jsonParser.hasToken(JsonToken.VALUE_NULL)) {
            return null;
        } else {
            Object value2 = super._valueDeserializer.deserialize(jsonParser, deserializationContext);
            ObjectIdReader objectIdReader = this._objectIdReader;
            deserializationContext.findObjectId(value2, objectIdReader.generator, objectIdReader.resolver).bindItem(value);
            SettableBeanProperty settableBeanProperty = this._objectIdReader.idProperty;
            return settableBeanProperty != null ? settableBeanProperty.setAndReturn(value, value2) : value;
        }
    }

    public Annotation getAnnotation(Class type) {
        return null;
    }

    public AnnotatedMember getMember() {
        return null;
    }

    public void set(Object value, Object value2) {
        this.setAndReturn(value, value2);
    }

    public Object setAndReturn(Object value, Object value2) {
        SettableBeanProperty settableBeanProperty = this._objectIdReader.idProperty;
        if (settableBeanProperty != null) {
            return settableBeanProperty.setAndReturn(value, value2);
        } else {
            throw new UnsupportedOperationException("Should not call set() on ObjectIdProperty that has no SettableBeanProperty");
        }
    }

    public SettableBeanProperty withName(PropertyName propertyName) {
        return new ObjectIdValueProperty(this, propertyName);
    }

    public SettableBeanProperty withNullProvider(NullValueProvider nullValueProvider) {
        return new ObjectIdValueProperty(this, super._valueDeserializer, nullValueProvider);
    }

    public SettableBeanProperty withValueDeserializer(JsonDeserializer jsonDeserializer) {
        JsonDeserializer jsonDeserializer2 = super._valueDeserializer;
        if (jsonDeserializer2 == jsonDeserializer) {
            return this;
        } else {
            NullValueProvider nullValueProvider = super._nullProvider;
            Object value = nullValueProvider;
            if (jsonDeserializer2 == nullValueProvider) {
                value = jsonDeserializer;
            }

            return new ObjectIdValueProperty(this, jsonDeserializer, (NullValueProvider)value);
        }
    }
}
