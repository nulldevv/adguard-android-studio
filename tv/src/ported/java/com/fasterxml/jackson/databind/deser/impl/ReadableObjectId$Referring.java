package com.fasterxml.jackson.databind.deser.impl;

/** ReadableObjectId.java */
public abstract class ReadableObjectId$Referring {
    private final Class _beanType;
    private final com.fasterxml.jackson.databind.deser.UnresolvedForwardReference _reference;

    public ReadableObjectId$Referring(com.fasterxml.jackson.databind.deser.UnresolvedForwardReference unresolvedForwardReference, com.fasterxml.jackson.databind.JavaType javaType) {
        this._reference = unresolvedForwardReference;
        Class type = javaType.getRawClass();
        this._beanType = type;
    }

    public ReadableObjectId$Referring(com.fasterxml.jackson.databind.deser.UnresolvedForwardReference unresolvedForwardReference, Class type) {
        this._reference = unresolvedForwardReference;
        this._beanType = type;
    }

    public Class getBeanType() {
        return this._beanType;
    }

    public com.fasterxml.jackson.core.JsonLocation getLocation() {
        com.fasterxml.jackson.databind.deser.UnresolvedForwardReference unresolvedForwardReference = this._reference;
        return ((com.fasterxml.jackson.core.JsonProcessingException) unresolvedForwardReference).getLocation();
    }

    public abstract void handleResolvedForwardReference(Object object, Object object2);

    public boolean hasId(Object object) {
        com.fasterxml.jackson.databind.deser.UnresolvedForwardReference unresolvedForwardReference = this._reference;
        Object object2 = unresolvedForwardReference.getUnresolvedId();
        return object.equals(object2);
    }
}
