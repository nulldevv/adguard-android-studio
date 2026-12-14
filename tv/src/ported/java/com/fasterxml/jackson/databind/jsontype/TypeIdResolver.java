package com.fasterxml.jackson.databind.jsontype;

/** TypeIdResolver.java */
public interface TypeIdResolver {
    String getDescForKnownTypeIds();

    com.fasterxml.jackson.annotation.JsonTypeInfo$Id getMechanism();

    String idFromBaseType();

    String idFromValue(Object object);

    String idFromValueAndType(Object object, Class type);

    void init(com.fasterxml.jackson.databind.JavaType javaType);

    com.fasterxml.jackson.databind.JavaType typeFromId(com.fasterxml.jackson.databind.DatabindContext databindContext, String text);
}
