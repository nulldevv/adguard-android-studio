package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Serializable;

/** FilteredBeanPropertyWriter.java */
final class FilteredBeanPropertyWriter$MultiView extends BeanPropertyWriter implements Serializable {
    private static final long serialVersionUID = 1L;
    protected final BeanPropertyWriter _delegate;
    protected final Class[] _views;

    public FilteredBeanPropertyWriter$MultiView(BeanPropertyWriter beanPropertyWriter, Class[] values) {
        super(beanPropertyWriter);
        this._delegate = beanPropertyWriter;
        this._views = values;
    }

    private final boolean _inView(Class type) {
        if (type == null) {
            return true;
        } else {
            int number = this._views.length;

            for (int index = 0; index < number; index++) {
                if (this._views[index].isAssignableFrom(type)) {
                    return true;
                }
            }

            return false;
        }
    }

    public void assignNullSerializer(JsonSerializer jsonSerializer) {
        this._delegate.assignNullSerializer(jsonSerializer);
    }

    public void assignSerializer(JsonSerializer jsonSerializer) {
        this._delegate.assignSerializer(jsonSerializer);
    }

    public void depositSchemaProperty(JsonObjectFormatVisitor jsonObjectFormatVisitor, SerializerProvider serializerProvider) {
        if (this._inView(serializerProvider.getActiveView())) {
            super.depositSchemaProperty(jsonObjectFormatVisitor, serializerProvider);
        }
    }

    public FilteredBeanPropertyWriter$MultiView rename(NameTransformer nameTransformer) {
        return new FilteredBeanPropertyWriter$MultiView(this._delegate.rename(nameTransformer), this._views);
    }

    public void serializeAsElement(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (this._inView(serializerProvider.getActiveView())) {
            this._delegate.serializeAsElement(value, jsonGenerator, serializerProvider);
        } else {
            this._delegate.serializeAsPlaceholder(value, jsonGenerator, serializerProvider);
        }
    }

    public void serializeAsField(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (this._inView(serializerProvider.getActiveView())) {
            this._delegate.serializeAsField(value, jsonGenerator, serializerProvider);
        } else {
            this._delegate.serializeAsOmittedField(value, jsonGenerator, serializerProvider);
        }
    }
}
