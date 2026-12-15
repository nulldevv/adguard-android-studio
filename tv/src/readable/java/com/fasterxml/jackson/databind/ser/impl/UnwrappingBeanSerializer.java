package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Serializable;
import java.util.Set;

public class UnwrappingBeanSerializer extends BeanSerializerBase implements Serializable {
    private static final long serialVersionUID = 1L;
    protected final NameTransformer _nameTransformer;

    public UnwrappingBeanSerializer(UnwrappingBeanSerializer unwrappingBeanSerializer, ObjectIdWriter objectIdWriter) {
        super(unwrappingBeanSerializer, objectIdWriter);
        this._nameTransformer = unwrappingBeanSerializer._nameTransformer;
    }

    public UnwrappingBeanSerializer(UnwrappingBeanSerializer unwrappingBeanSerializer, ObjectIdWriter objectIdWriter, Object value) {
        super(unwrappingBeanSerializer, objectIdWriter, value);
        this._nameTransformer = unwrappingBeanSerializer._nameTransformer;
    }

    public UnwrappingBeanSerializer(UnwrappingBeanSerializer unwrappingBeanSerializer, Set set) {
        this(unwrappingBeanSerializer, set, null);
    }

    public UnwrappingBeanSerializer(UnwrappingBeanSerializer unwrappingBeanSerializer, Set set, Set set2) {
        super(unwrappingBeanSerializer, set, set2);
        this._nameTransformer = unwrappingBeanSerializer._nameTransformer;
    }

    public UnwrappingBeanSerializer(UnwrappingBeanSerializer unwrappingBeanSerializer, BeanPropertyWriter[] values, BeanPropertyWriter[] values2) {
        super(unwrappingBeanSerializer, values, values2);
        this._nameTransformer = unwrappingBeanSerializer._nameTransformer;
    }

    public UnwrappingBeanSerializer(BeanSerializerBase beanSerializerBase, NameTransformer nameTransformer) {
        super(beanSerializerBase, nameTransformer);
        this._nameTransformer = nameTransformer;
    }

    public BeanSerializerBase asArraySerializer() {
        return this;
    }

    public boolean isUnwrappingSerializer() {
        return true;
    }

    public final void serialize(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.setCurrentValue(value);
        if (super._objectIdWriter != null) {
            this._serializeWithObjectId(value, jsonGenerator, serializerProvider, false);
        } else {
            if (super._propertyFilterId != null) {
                this.serializeFieldsFiltered(value, jsonGenerator, serializerProvider);
            } else {
                this.serializeFields(value, jsonGenerator, serializerProvider);
            }
        }
    }

    public void serializeWithType(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        if (serializerProvider.isEnabled(SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS)) {
            serializerProvider.reportBadDefinition(
                this.handledType(),
                "Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`"
            );
        }

        jsonGenerator.setCurrentValue(value);
        if (super._objectIdWriter != null) {
            this._serializeWithObjectId(value, jsonGenerator, serializerProvider, typeSerializer);
        } else {
            if (super._propertyFilterId != null) {
                this.serializeFieldsFiltered(value, jsonGenerator, serializerProvider);
            } else {
                this.serializeFields(value, jsonGenerator, serializerProvider);
            }
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("UnwrappingBeanSerializer for ");
        builder.append(this.handledType().getName());
        return builder.toString();
    }

    public JsonSerializer unwrappingSerializer(NameTransformer nameTransformer) {
        return new UnwrappingBeanSerializer(this, nameTransformer);
    }

    public BeanSerializerBase withByNameInclusion(Set set, Set set2) {
        return new UnwrappingBeanSerializer(this, set, set2);
    }

    public BeanSerializerBase withFilterId(Object value) {
        return new UnwrappingBeanSerializer(this, super._objectIdWriter, value);
    }

    public BeanSerializerBase withObjectIdWriter(ObjectIdWriter objectIdWriter) {
        return new UnwrappingBeanSerializer(this, objectIdWriter);
    }

    public BeanSerializerBase withProperties(BeanPropertyWriter[] values, BeanPropertyWriter[] values2) {
        return new UnwrappingBeanSerializer(this, values, values2);
    }
}
