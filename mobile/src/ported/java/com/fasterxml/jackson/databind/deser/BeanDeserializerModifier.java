package com.fasterxml.jackson.databind.deser;

/** BeanDeserializerModifier.java */
public abstract class BeanDeserializerModifier {
    public BeanDeserializerModifier() {}

    public com.fasterxml.jackson.databind.JsonDeserializer modifyArrayDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.type.ArrayType arrayType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer modifyCollectionDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.type.CollectionType collectionType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer modifyCollectionLikeDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.type.CollectionLikeType collectionLikeType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer modifyDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer modifyEnumDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    public com.fasterxml.jackson.databind.KeyDeserializer modifyKeyDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.KeyDeserializer keyDeserializer) {
        return keyDeserializer;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer modifyMapDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.type.MapType mapType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer modifyMapLikeDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.type.MapLikeType mapLikeType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer modifyReferenceDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.type.ReferenceType referenceType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    public com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder updateBuilder(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder beanDeserializerBuilder) {
        return beanDeserializerBuilder;
    }

    public java.util.List updateProperties(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, java.util.List list) {
        return list;
    }
}
