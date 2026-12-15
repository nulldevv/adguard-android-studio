package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.AccessPattern;
import java.util.Collection;

public abstract class DelegatingDeserializer extends StdDeserializer implements ContextualDeserializer, ResolvableDeserializer {
    private static final long serialVersionUID = 1L;
    protected final JsonDeserializer _delegatee;

    public DelegatingDeserializer(JsonDeserializer jsonDeserializer) {
        super(jsonDeserializer.handledType());
        this._delegatee = jsonDeserializer;
    }

    public JsonDeserializer createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        JavaType javaType = deserializationContext.constructType(this._delegatee.handledType());
        JsonDeserializer jsonDeserializer = deserializationContext.handleSecondaryContextualization(this._delegatee, beanProperty, javaType);
        return (JsonDeserializer)(jsonDeserializer == this._delegatee ? this : this.newDelegatingInstance(jsonDeserializer));
    }

    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return this._delegatee.deserialize(jsonParser, deserializationContext);
    }

    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object value) {
        return this._delegatee.deserialize(jsonParser, deserializationContext, value);
    }

    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return this._delegatee.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
    }

    public SettableBeanProperty findBackReference(String text) {
        return this._delegatee.findBackReference(text);
    }

    public JsonDeserializer getDelegatee() {
        return this._delegatee;
    }

    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return this._delegatee.getEmptyValue(deserializationContext);
    }

    public Collection getKnownPropertyNames() {
        return this._delegatee.getKnownPropertyNames();
    }

    public AccessPattern getNullAccessPattern() {
        return this._delegatee.getNullAccessPattern();
    }

    public Object getNullValue(DeserializationContext deserializationContext) {
        return this._delegatee.getNullValue(deserializationContext);
    }

    public ObjectIdReader getObjectIdReader() {
        return this._delegatee.getObjectIdReader();
    }

    public boolean isCachable() {
        return this._delegatee.isCachable();
    }

    public LogicalType logicalType() {
        return this._delegatee.logicalType();
    }

    public abstract JsonDeserializer newDelegatingInstance(JsonDeserializer jsonDeserializer);

    public JsonDeserializer replaceDelegatee(JsonDeserializer jsonDeserializer) {
        return (JsonDeserializer)(jsonDeserializer == this._delegatee ? this : this.newDelegatingInstance(jsonDeserializer));
    }

    public void resolve(DeserializationContext deserializationContext) {
        JsonDeserializer jsonDeserializer = this._delegatee;
        if (jsonDeserializer instanceof ResolvableDeserializer) {
            ((ResolvableDeserializer)jsonDeserializer).resolve(deserializationContext);
        }
    }

    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return this._delegatee.supportsUpdate(deserializationConfig);
    }
}
