package com.fasterxml.jackson.annotation;

/** ObjectIdResolver.java */
public interface ObjectIdResolver {
    void bindItem(com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey idKey, Object object);

    boolean canUseFor(com.fasterxml.jackson.annotation.ObjectIdResolver objectIdResolver);

    com.fasterxml.jackson.annotation.ObjectIdResolver newForDeserialization(Object object);

    Object resolveId(com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey idKey);
}
