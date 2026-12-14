package com.fasterxml.jackson.databind.jsontype.impl;

/** AsExternalTypeDeserializer.java */
public class AsExternalTypeDeserializer extends com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer {
    private static final long serialVersionUID = 1L;

    public AsExternalTypeDeserializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver, String text, boolean flag, com.fasterxml.jackson.databind.JavaType javaType2) {
        super(javaType, typeIdResolver, text, flag, javaType2);
    }

    public AsExternalTypeDeserializer(com.fasterxml.jackson.databind.jsontype.impl.AsExternalTypeDeserializer asExternalTypeDeserializer, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        super((com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer) asExternalTypeDeserializer, beanProperty);
    }

    public boolean _usesExternalId() {
        return true;
    }

    public com.fasterxml.jackson.databind.jsontype.TypeDeserializer forProperty(com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.BeanProperty beanProperty2 = this._property;
        if (beanProperty != beanProperty2) {
            com.fasterxml.jackson.databind.jsontype.impl.AsExternalTypeDeserializer asExternalTypeDeserializer = new com.fasterxml.jackson.databind.jsontype.impl.AsExternalTypeDeserializer(this, beanProperty);
            return asExternalTypeDeserializer;
        }
        return this;
    }

    public com.fasterxml.jackson.annotation.JsonTypeInfo$As getTypeInclusion() {
        return com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXTERNAL_PROPERTY;
    }
}
