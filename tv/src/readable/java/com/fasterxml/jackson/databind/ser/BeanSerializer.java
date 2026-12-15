package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer;
import com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter;
import com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.util.Set;

public class BeanSerializer extends BeanSerializerBase {
    private static final long serialVersionUID = 29L;

    public BeanSerializer(JavaType javaType, BeanSerializerBuilder beanSerializerBuilder, BeanPropertyWriter[] values, BeanPropertyWriter[] values2) {
        super(javaType, beanSerializerBuilder, values, values2);
    }

    public BeanSerializer(BeanSerializerBase beanSerializerBase) {
        super(beanSerializerBase);
    }

    public BeanSerializer(BeanSerializerBase beanSerializerBase, ObjectIdWriter objectIdWriter) {
        super(beanSerializerBase, objectIdWriter);
    }

    public BeanSerializer(BeanSerializerBase beanSerializerBase, ObjectIdWriter objectIdWriter, Object value) {
        super(beanSerializerBase, objectIdWriter, value);
    }

    public BeanSerializer(BeanSerializerBase beanSerializerBase, Set set, Set set2) {
        super(beanSerializerBase, set, set2);
    }

    public BeanSerializer(BeanSerializerBase beanSerializerBase, BeanPropertyWriter[] values, BeanPropertyWriter[] values2) {
        super(beanSerializerBase, values, values2);
    }

    public static BeanSerializer createDummy(JavaType javaType) {
        return new BeanSerializer(javaType, null, BeanSerializerBase.NO_PROPS, null);
    }

    public static BeanSerializer createDummy(JavaType javaType, BeanSerializerBuilder beanSerializerBuilder) {
        return new BeanSerializer(javaType, beanSerializerBuilder, BeanSerializerBase.NO_PROPS, null);
    }

    public BeanSerializerBase asArraySerializer() {
        return (BeanSerializerBase)(super._objectIdWriter == null && super._anyGetterWriter == null && super._propertyFilterId == null
            ? new BeanAsArraySerializer(this)
            : this);
    }

    public final void serialize(Object value, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (super._objectIdWriter != null) {
            jsonGenerator.setCurrentValue(value);
            this._serializeWithObjectId(value, jsonGenerator, serializerProvider, true);
        } else {
            jsonGenerator.writeStartObject(value);
            if (super._propertyFilterId != null) {
                this.serializeFieldsFiltered(value, jsonGenerator, serializerProvider);
            } else {
                this.serializeFields(value, jsonGenerator, serializerProvider);
            }

            jsonGenerator.writeEndObject();
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("BeanSerializer for ");
        builder.append(this.handledType().getName());
        return builder.toString();
    }

    public JsonSerializer unwrappingSerializer(NameTransformer nameTransformer) {
        return new UnwrappingBeanSerializer(this, nameTransformer);
    }

    public BeanSerializerBase withByNameInclusion(Set set, Set set2) {
        return new BeanSerializer(this, set, set2);
    }

    public BeanSerializerBase withFilterId(Object value) {
        return new BeanSerializer(this, super._objectIdWriter, value);
    }

    public BeanSerializerBase withObjectIdWriter(ObjectIdWriter objectIdWriter) {
        return new BeanSerializer(this, objectIdWriter, super._propertyFilterId);
    }

    public BeanSerializerBase withProperties(BeanPropertyWriter[] values, BeanPropertyWriter[] values2) {
        return new BeanSerializer(this, values, values2);
    }
}
