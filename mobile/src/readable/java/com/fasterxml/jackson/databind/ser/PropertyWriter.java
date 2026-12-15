package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.Serializable;
import java.lang.annotation.Annotation;

public abstract class PropertyWriter extends ConcreteBeanPropertyBase implements Serializable {
    private static final long serialVersionUID = 1L;

    public PropertyWriter(PropertyMetadata propertyMetadata) {
        super(propertyMetadata);
    }

    public PropertyWriter(BeanPropertyDefinition beanPropertyDefinition) {
        super(beanPropertyDefinition.getMetadata());
    }

    public PropertyWriter(PropertyWriter propertyWriter) {
        super(propertyWriter);
    }

    public abstract void depositSchemaProperty(JsonObjectFormatVisitor jsonObjectFormatVisitor, SerializerProvider serializerProvider);

    public abstract void depositSchemaProperty(ObjectNode objectNode, SerializerProvider serializerProvider);

    public Annotation findAnnotation(Class type) {
        Annotation annotation = this.getAnnotation(type);
        Annotation contextAnnotation = annotation;
        if (annotation == null) {
            contextAnnotation = this.getContextAnnotation(type);
        }

        return contextAnnotation;
    }

    public abstract Annotation getAnnotation(Class type);

    public abstract Annotation getContextAnnotation(Class type);

    public abstract PropertyName getFullName();

    public abstract String getName();

    public abstract void serializeAsElement(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    public abstract void serializeAsField(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    public abstract void serializeAsOmittedField(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    public abstract void serializeAsPlaceholder(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);
}
