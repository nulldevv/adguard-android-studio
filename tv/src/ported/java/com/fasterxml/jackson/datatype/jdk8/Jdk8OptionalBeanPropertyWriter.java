package com.fasterxml.jackson.datatype.jdk8;

/** Jdk8OptionalBeanPropertyWriter.java */
public class Jdk8OptionalBeanPropertyWriter extends com.fasterxml.jackson.databind.ser.BeanPropertyWriter {
    private static final long serialVersionUID = 1L;
    protected final Object _empty;

    public Jdk8OptionalBeanPropertyWriter(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter, Object object) {
        super(beanPropertyWriter);
        this._empty = object;
    }

    public Jdk8OptionalBeanPropertyWriter(com.fasterxml.jackson.datatype.jdk8.Jdk8OptionalBeanPropertyWriter jdk8OptionalBeanPropertyWriter, com.fasterxml.jackson.databind.PropertyName propertyName) {
        super((com.fasterxml.jackson.databind.ser.BeanPropertyWriter) jdk8OptionalBeanPropertyWriter, propertyName);
        Object object = jdk8OptionalBeanPropertyWriter._empty;
        this._empty = object;
    }

    public com.fasterxml.jackson.databind.ser.BeanPropertyWriter _new(com.fasterxml.jackson.databind.PropertyName propertyName) {
        com.fasterxml.jackson.datatype.jdk8.Jdk8OptionalBeanPropertyWriter jdk8OptionalBeanPropertyWriter = new com.fasterxml.jackson.datatype.jdk8.Jdk8OptionalBeanPropertyWriter(this, propertyName);
        return jdk8OptionalBeanPropertyWriter;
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

    public com.fasterxml.jackson.databind.ser.BeanPropertyWriter unwrappingWriter(com.fasterxml.jackson.databind.util.NameTransformer nameTransformer) {
        Object object = this._empty;
        com.fasterxml.jackson.datatype.jdk8.Jdk8UnwrappingOptionalBeanPropertyWriter jdk8UnwrappingOptionalBeanPropertyWriter = new com.fasterxml.jackson.datatype.jdk8.Jdk8UnwrappingOptionalBeanPropertyWriter((com.fasterxml.jackson.databind.ser.BeanPropertyWriter) this, nameTransformer, object);
        return jdk8UnwrappingOptionalBeanPropertyWriter;
    }
}
