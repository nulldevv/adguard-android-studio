package com.fasterxml.jackson.databind.ser.impl;

/** AttributePropertyWriter.java */
public class AttributePropertyWriter extends com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter {
    private static final long serialVersionUID = 1L;
    protected final String _attrName;

    public AttributePropertyWriter(com.fasterxml.jackson.databind.ser.impl.AttributePropertyWriter attributePropertyWriter) {
        super((com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter) attributePropertyWriter);
        String text = attributePropertyWriter._attrName;
        this._attrName = text;
    }

    public AttributePropertyWriter(String text, com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition, com.fasterxml.jackson.databind.util.Annotations annotations, com.fasterxml.jackson.databind.JavaType javaType) {
        this(text, beanPropertyDefinition, annotations, javaType, beanPropertyDefinition.findInclusion());
    }

    public AttributePropertyWriter(String text, com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition, com.fasterxml.jackson.databind.util.Annotations annotations, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.annotation.JsonInclude$Value value) {
        super(beanPropertyDefinition, annotations, javaType, (com.fasterxml.jackson.databind.JsonSerializer) null, (com.fasterxml.jackson.databind.jsontype.TypeSerializer) null, (com.fasterxml.jackson.databind.JavaType) null, value, (Class[]) null);
        this._attrName = text;
    }

    public static com.fasterxml.jackson.databind.ser.impl.AttributePropertyWriter construct(String text, com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition, com.fasterxml.jackson.databind.util.Annotations annotations, com.fasterxml.jackson.databind.JavaType javaType) {
        return new com.fasterxml.jackson.databind.ser.impl.AttributePropertyWriter(text, beanPropertyDefinition, annotations, javaType);
    }

    public Object value(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        String text = this._attrName;
        return serializerProvider.getAttribute((Object) text);
    }

    public com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter withConfig(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass, com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition, com.fasterxml.jackson.databind.JavaType javaType) {
        IllegalStateException illegalStateException = new IllegalStateException("Should not be called on this type");
        throw illegalStateException;
    }
}
