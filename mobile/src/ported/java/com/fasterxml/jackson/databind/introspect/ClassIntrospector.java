package com.fasterxml.jackson.databind.introspect;

/** ClassIntrospector.java */
public abstract class ClassIntrospector {
    public ClassIntrospector() {}

    public abstract com.fasterxml.jackson.databind.introspect.ClassIntrospector copy();

    public abstract com.fasterxml.jackson.databind.BeanDescription forClassAnnotations(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver);

    public abstract com.fasterxml.jackson.databind.BeanDescription forCreation(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver);

    public abstract com.fasterxml.jackson.databind.BeanDescription forDeserialization(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver);

    public abstract com.fasterxml.jackson.databind.BeanDescription forDeserializationWithBuilder(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver);

    public abstract com.fasterxml.jackson.databind.BeanDescription forDeserializationWithBuilder(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.BeanDescription forDirectClassAnnotations(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver);

    public abstract com.fasterxml.jackson.databind.BeanDescription forSerialization(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver);
}
