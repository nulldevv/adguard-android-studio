package com.fasterxml.jackson.databind.deser;

/** Deserializers.java */
public abstract class Deserializers$Base implements com.fasterxml.jackson.databind.deser.Deserializers {
    public Deserializers$Base() {}

    public com.fasterxml.jackson.databind.JsonDeserializer findArrayDeserializer(com.fasterxml.jackson.databind.type.ArrayType arrayType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer findBeanDeserializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer findCollectionDeserializer(com.fasterxml.jackson.databind.type.CollectionType collectionType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer findCollectionLikeDeserializer(com.fasterxml.jackson.databind.type.CollectionLikeType collectionLikeType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer findEnumDeserializer(Class type, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer findMapDeserializer(com.fasterxml.jackson.databind.type.MapType mapType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.KeyDeserializer keyDeserializer, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer findMapLikeDeserializer(com.fasterxml.jackson.databind.type.MapLikeType mapLikeType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.KeyDeserializer keyDeserializer, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer findReferenceDeserializer(com.fasterxml.jackson.databind.type.ReferenceType referenceType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer findTreeNodeDeserializer(Class type, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        return null;
    }

    public boolean hasDeserializerFor(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, Class type) {
        return false;
    }
}
