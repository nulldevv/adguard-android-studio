package com.fasterxml.jackson.databind.ser.impl;

/** FilteredBeanPropertyWriter.java */
final class FilteredBeanPropertyWriter$SingleView extends com.fasterxml.jackson.databind.ser.BeanPropertyWriter implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.ser.BeanPropertyWriter _delegate;
    protected final Class _view;

    public FilteredBeanPropertyWriter$SingleView(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter, Class type) {
        super(beanPropertyWriter);
        this._delegate = beanPropertyWriter;
        this._view = type;
    }

    public void assignNullSerializer(com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter = this._delegate;
        beanPropertyWriter.assignNullSerializer(jsonSerializer);
    }

    public void assignSerializer(com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter = this._delegate;
        beanPropertyWriter.assignSerializer(jsonSerializer);
    }

    public void depositSchemaProperty(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor jsonObjectFormatVisitor, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        Class type = serializerProvider.getActiveView();
        if (type == null) {
            super.depositSchemaProperty(jsonObjectFormatVisitor, serializerProvider);
            return;
        }
        Class type2 = this._view;
        boolean flag = type2.isAssignableFrom(type);
        if (!flag) {
            return;
        }
        super.depositSchemaProperty(jsonObjectFormatVisitor, serializerProvider);
    }

    public com.fasterxml.jackson.databind.ser.BeanPropertyWriter rename(com.fasterxml.jackson.databind.util.NameTransformer nameTransformer) {
        com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$SingleView singleView = this.renameTyped(nameTransformer);
        return singleView;
    }

    public com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$SingleView renameTyped(com.fasterxml.jackson.databind.util.NameTransformer nameTransformer) {
        com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter = this._delegate;
        com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter2 = beanPropertyWriter.rename(nameTransformer);
        Class type = this._view;
        return new com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$SingleView(beanPropertyWriter2, type);
    }

    public void serializeAsElement(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        Class type = serializerProvider.getActiveView();
        if (type == null) {
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter = this._delegate;
            beanPropertyWriter.serializeAsElement(object, jsonGenerator, serializerProvider);
            return;
        }
        Class type2 = this._view;
        boolean flag = type2.isAssignableFrom(type);
        if (!flag) {
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter2 = this._delegate;
            beanPropertyWriter2.serializeAsPlaceholder(object, jsonGenerator, serializerProvider);
            return;
        }
        com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter3 = this._delegate;
        beanPropertyWriter3.serializeAsElement(object, jsonGenerator, serializerProvider);
    }

    public void serializeAsField(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        Class type = serializerProvider.getActiveView();
        if (type == null) {
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter = this._delegate;
            beanPropertyWriter.serializeAsField(object, jsonGenerator, serializerProvider);
            return;
        }
        Class type2 = this._view;
        boolean flag = type2.isAssignableFrom(type);
        if (!flag) {
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter2 = this._delegate;
            beanPropertyWriter2.serializeAsOmittedField(object, jsonGenerator, serializerProvider);
            return;
        }
        com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter3 = this._delegate;
        beanPropertyWriter3.serializeAsField(object, jsonGenerator, serializerProvider);
    }
}
