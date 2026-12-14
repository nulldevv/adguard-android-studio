package com.fasterxml.jackson.databind.jsontype;

/** TypeResolverBuilder.java */
public interface TypeResolverBuilder {
    com.fasterxml.jackson.databind.jsontype.TypeDeserializer buildTypeDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType, java.util.Collection collection);

    com.fasterxml.jackson.databind.jsontype.TypeSerializer buildTypeSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.JavaType javaType, java.util.Collection collection);

    com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder defaultImpl(Class type);

    Class getDefaultImpl();

    com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder inclusion(com.fasterxml.jackson.annotation.JsonTypeInfo$As item);

    com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder init(com.fasterxml.jackson.annotation.JsonTypeInfo$Id item, com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver);

    com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeIdVisibility(boolean flag);

    com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeProperty(String text);
}
