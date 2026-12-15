package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

public abstract class ContainerSerializer extends StdSerializer {
    public ContainerSerializer(JavaType javaType) {
        super(javaType);
    }

    public ContainerSerializer(ContainerSerializer containerSerializer) {
        super(containerSerializer._handledType, false);
    }

    public ContainerSerializer(Class type) {
        super(type);
    }

    public ContainerSerializer(Class type, boolean flag) {
        super(type, flag);
    }

    public abstract ContainerSerializer _withValueTypeSerializer(TypeSerializer typeSerializer);

    public abstract JsonSerializer getContentSerializer();

    public abstract JavaType getContentType();

    public boolean hasContentTypeAnnotation(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        return false;
    }

    public abstract boolean hasSingleElement(Object value);

    public ContainerSerializer withValueTypeSerializer(TypeSerializer typeSerializer) {
        return typeSerializer == null ? this : this._withValueTypeSerializer(typeSerializer);
    }
}
