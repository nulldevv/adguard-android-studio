package com.fasterxml.jackson.databind.jsontype.impl;

/** AsArrayTypeSerializer.java */
public class AsArrayTypeSerializer extends com.fasterxml.jackson.databind.jsontype.impl.TypeSerializerBase {
    public AsArrayTypeSerializer(com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        super(typeIdResolver, beanProperty);
    }

    public com.fasterxml.jackson.databind.jsontype.TypeSerializer forProperty(com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeSerializer asArrayTypeSerializer = this.forPropertyTyped(beanProperty);
        return asArrayTypeSerializer;
    }

    public com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeSerializer forPropertyTyped(com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.BeanProperty beanProperty2 = this._property;
        if (beanProperty2 != beanProperty) {
            com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver = this._idResolver;
            return new com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeSerializer(typeIdResolver, beanProperty);
        }
        return this;
    }

    public com.fasterxml.jackson.annotation.JsonTypeInfo$As getTypeInclusion() {
        return com.fasterxml.jackson.annotation.JsonTypeInfo$As.WRAPPER_ARRAY;
    }
}
