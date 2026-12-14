package com.fasterxml.jackson.databind.ser;

/** BeanSerializerModifier.java */
public abstract class BeanSerializerModifier {
    public BeanSerializerModifier() {}

    public java.util.List changeProperties(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, java.util.List list) {
        return list;
    }

    public com.fasterxml.jackson.databind.JsonSerializer modifyArraySerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.ArrayType arrayType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    public com.fasterxml.jackson.databind.JsonSerializer modifyCollectionLikeSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.CollectionLikeType collectionLikeType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    public com.fasterxml.jackson.databind.JsonSerializer modifyCollectionSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.CollectionType collectionType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    public com.fasterxml.jackson.databind.JsonSerializer modifyEnumSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    public com.fasterxml.jackson.databind.JsonSerializer modifyKeySerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    public com.fasterxml.jackson.databind.JsonSerializer modifyMapLikeSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.MapLikeType mapLikeType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    public com.fasterxml.jackson.databind.JsonSerializer modifyMapSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.MapType mapType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    public com.fasterxml.jackson.databind.JsonSerializer modifySerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    public java.util.List orderProperties(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, java.util.List list) {
        return list;
    }

    public com.fasterxml.jackson.databind.ser.BeanSerializerBuilder updateBuilder(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.ser.BeanSerializerBuilder beanSerializerBuilder) {
        return beanSerializerBuilder;
    }
}
