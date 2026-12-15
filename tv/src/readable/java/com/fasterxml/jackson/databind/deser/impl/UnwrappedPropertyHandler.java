package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.util.NameTransformer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.util.ArrayList;
import java.util.List;

public class UnwrappedPropertyHandler {
    protected final List _properties;

    public UnwrappedPropertyHandler() {
        this._properties = new ArrayList();
    }

    public UnwrappedPropertyHandler(List list) {
        this._properties = list;
    }

    public void addProperty(SettableBeanProperty settableBeanProperty) {
        this._properties.add(settableBeanProperty);
    }

    public Object processUnwrapped(JsonParser jsonParser, DeserializationContext deserializationContext, Object value, TokenBuffer tokenBuffer) {
        int number = this._properties.size();

        for (int index = 0; index < number; index++) {
            SettableBeanProperty settableBeanProperty = (SettableBeanProperty)this._properties.get(index);
            jsonParser = tokenBuffer.asParser();
            jsonParser.nextToken();
            settableBeanProperty.deserializeAndSet(jsonParser, deserializationContext, value);
        }

        return value;
    }

    public UnwrappedPropertyHandler renameAll(NameTransformer nameTransformer) {
        ArrayList arrayList = new ArrayList(this._properties.size());

        for (Object elementOfvar2 : this._properties) {
            SettableBeanProperty settableBeanProperty = (SettableBeanProperty) elementOfvar2;
            SettableBeanProperty settableBeanProperty2 = settableBeanProperty.withSimpleName(nameTransformer.transform(settableBeanProperty.getName()));
            JsonDeserializer valueDeserializer = settableBeanProperty2.getValueDeserializer();
            settableBeanProperty = settableBeanProperty2;
            if (valueDeserializer != null) {
                JsonDeserializer jsonDeserializer = valueDeserializer.unwrappingDeserializer(nameTransformer);
                settableBeanProperty = settableBeanProperty2;
                if (jsonDeserializer != valueDeserializer) {
                    settableBeanProperty = settableBeanProperty2.withValueDeserializer(jsonDeserializer);
                }
            }

            arrayList.add(settableBeanProperty);
        }

        return new UnwrappedPropertyHandler(arrayList);
    }
}
