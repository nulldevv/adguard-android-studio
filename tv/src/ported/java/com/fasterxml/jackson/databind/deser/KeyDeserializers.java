package com.fasterxml.jackson.databind.deser;

/** KeyDeserializers.java */
public interface KeyDeserializers {
    com.fasterxml.jackson.databind.KeyDeserializer findKeyDeserializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription);
}
