package com.fasterxml.jackson.databind.ser;

/** Serializers.java */
public interface Serializers {
    com.fasterxml.jackson.databind.JsonSerializer findArraySerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.ArrayType arrayType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer);

    com.fasterxml.jackson.databind.JsonSerializer findCollectionLikeSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.CollectionLikeType collectionLikeType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer);

    com.fasterxml.jackson.databind.JsonSerializer findCollectionSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.CollectionType collectionType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer);

    com.fasterxml.jackson.databind.JsonSerializer findMapLikeSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.MapLikeType mapLikeType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2);

    com.fasterxml.jackson.databind.JsonSerializer findMapSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.MapType mapType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2);

    com.fasterxml.jackson.databind.JsonSerializer findReferenceSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.ReferenceType referenceType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer);

    com.fasterxml.jackson.databind.JsonSerializer findSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.BeanDescription beanDescription);
}
