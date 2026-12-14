package com.fasterxml.jackson.datatype.jdk8;

/** Jdk8UnwrappingOptionalBeanPropertyWriter.java */
public class Jdk8UnwrappingOptionalBeanPropertyWriter extends com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter {
    private static final long serialVersionUID = 1L;
    protected final Object _empty;

    public Jdk8UnwrappingOptionalBeanPropertyWriter(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter, com.fasterxml.jackson.databind.util.NameTransformer nameTransformer, Object object) {
        super(beanPropertyWriter, nameTransformer);
        this._empty = object;
    }

    public Jdk8UnwrappingOptionalBeanPropertyWriter(com.fasterxml.jackson.datatype.jdk8.Jdk8UnwrappingOptionalBeanPropertyWriter jdk8UnwrappingOptionalBeanPropertyWriter, com.fasterxml.jackson.databind.util.NameTransformer nameTransformer, com.fasterxml.jackson.core.io.SerializedString serializedString) {
        super((com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) jdk8UnwrappingOptionalBeanPropertyWriter, nameTransformer, serializedString);
        Object object = jdk8UnwrappingOptionalBeanPropertyWriter._empty;
        this._empty = object;
    }

    public com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter _new(com.fasterxml.jackson.databind.util.NameTransformer nameTransformer, com.fasterxml.jackson.core.io.SerializedString serializedString) {
        com.fasterxml.jackson.datatype.jdk8.Jdk8UnwrappingOptionalBeanPropertyWriter jdk8UnwrappingOptionalBeanPropertyWriter = new com.fasterxml.jackson.datatype.jdk8.Jdk8UnwrappingOptionalBeanPropertyWriter(this, nameTransformer, serializedString);
        return jdk8UnwrappingOptionalBeanPropertyWriter;
    }

    public void serializeAsField(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = this._nullSerializer;
        if (jsonSerializer != null) {
            super.serializeAsField(object, jsonGenerator, serializerProvider);
            return;
        }
        Object object2 = this.get(object);
        if (object2 == null) {
            return;
        }
        Object object3 = this._empty;
        boolean flag = object2.equals(object3);
        if (!flag) {
            super.serializeAsField(object, jsonGenerator, serializerProvider);
            return;
        }
    }
}
