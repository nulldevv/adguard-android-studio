package com.fasterxml.jackson.databind.ser.impl;

/** PropertySerializerMap.java */
public abstract class PropertySerializerMap {
    protected final boolean _resetWhenFull;

    public PropertySerializerMap(com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap) {
        boolean flag = propertySerializerMap._resetWhenFull;
        this._resetWhenFull = flag;
    }

    public PropertySerializerMap(boolean flag) {
        this._resetWhenFull = flag;
    }

    public static com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap emptyForProperties() {
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Empty empty = com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Empty.FOR_PROPERTIES;
        return empty;
    }

    public static com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap emptyForRootValues() {
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Empty empty = com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Empty.FOR_ROOT_VALUES;
        return empty;
    }

    public final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult addSerializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        Class type = javaType.getRawClass();
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = this.newWith(type, jsonSerializer);
        return new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult(jsonSerializer, propertySerializerMap);
    }

    public final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult addSerializer(Class type, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = this.newWith(type, jsonSerializer);
        return new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult(jsonSerializer, propertySerializerMap);
    }

    public final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult findAndAddKeySerializer(Class type, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = serializerProvider.findKeySerializer(type, beanProperty);
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = this.newWith(type, jsonSerializer);
        return new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult(jsonSerializer, propertySerializerMap);
    }

    public final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult findAndAddPrimarySerializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = serializerProvider.findPrimaryPropertySerializer(javaType, beanProperty);
        Class type = javaType.getRawClass();
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = this.newWith(type, jsonSerializer);
        return new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult(jsonSerializer, propertySerializerMap);
    }

    public final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult findAndAddPrimarySerializer(Class type, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = serializerProvider.findPrimaryPropertySerializer(type, beanProperty);
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = this.newWith(type, jsonSerializer);
        return new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult(jsonSerializer, propertySerializerMap);
    }

    public final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult findAndAddRootValueSerializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = serializerProvider.findTypedValueSerializer(javaType, false, (com.fasterxml.jackson.databind.BeanProperty) null);
        Class type = javaType.getRawClass();
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = this.newWith(type, jsonSerializer);
        return new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult(jsonSerializer, propertySerializerMap);
    }

    public final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult findAndAddRootValueSerializer(Class type, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = serializerProvider.findTypedValueSerializer(type, false, (com.fasterxml.jackson.databind.BeanProperty) null);
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = this.newWith(type, jsonSerializer);
        return new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult(jsonSerializer, propertySerializerMap);
    }

    public final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult findAndAddSecondarySerializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = serializerProvider.findContentValueSerializer(javaType, beanProperty);
        Class type = javaType.getRawClass();
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = this.newWith(type, jsonSerializer);
        return new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult(jsonSerializer, propertySerializerMap);
    }

    public final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult findAndAddSecondarySerializer(Class type, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = serializerProvider.findContentValueSerializer(type, beanProperty);
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = this.newWith(type, jsonSerializer);
        return new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult(jsonSerializer, propertySerializerMap);
    }

    public abstract com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap newWith(Class type, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer);

    public abstract com.fasterxml.jackson.databind.JsonSerializer serializerFor(Class type);
}
