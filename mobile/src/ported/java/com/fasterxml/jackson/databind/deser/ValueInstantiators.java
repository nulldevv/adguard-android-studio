package com.fasterxml.jackson.databind.deser;

/** ValueInstantiators.java */
public interface ValueInstantiators {
    com.fasterxml.jackson.databind.deser.ValueInstantiator findValueInstantiator(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator);
}
