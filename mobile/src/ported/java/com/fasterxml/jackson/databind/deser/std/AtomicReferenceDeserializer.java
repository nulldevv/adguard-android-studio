package com.fasterxml.jackson.databind.deser.std;

/** AtomicReferenceDeserializer.java */
public class AtomicReferenceDeserializer extends com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer {
    private static final long serialVersionUID = 1L;

    public AtomicReferenceDeserializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        super(javaType, valueInstantiator, typeDeserializer, jsonDeserializer);
    }

    public Object getEmptyValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.getNullValueTyped(deserializationContext);
        return atomicReference;
    }

    public Object getNullValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.getNullValueTyped(deserializationContext);
        return atomicReference;
    }

    public java.util.concurrent.atomic.AtomicReference getNullValueTyped(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._valueDeserializer;
        Object object = jsonDeserializer.getNullValue(deserializationContext);
        return new java.util.concurrent.atomic.AtomicReference(object);
    }

    public Object getReferenced(Object object) {
        java.util.concurrent.atomic.AtomicReference atomicReference = (java.util.concurrent.atomic.AtomicReference) object;
        return this.getReferenced(atomicReference);
    }

    public Object getReferenced(java.util.concurrent.atomic.AtomicReference atomicReference) {
        return atomicReference.get();
    }

    public Object referenceValue(Object object) {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.referenceValueTyped(object);
        return atomicReference;
    }

    public java.util.concurrent.atomic.AtomicReference referenceValueTyped(Object object) {
        return new java.util.concurrent.atomic.AtomicReference(object);
    }

    public Boolean supportsUpdate(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    public Object updateReference(Object object, Object object2) {
        java.util.concurrent.atomic.AtomicReference atomicReference = (java.util.concurrent.atomic.AtomicReference) object;
        java.util.concurrent.atomic.AtomicReference atomicReference2 = this.updateReference(atomicReference, object2);
        return atomicReference2;
    }

    public java.util.concurrent.atomic.AtomicReference updateReference(java.util.concurrent.atomic.AtomicReference atomicReference, Object object) {
        atomicReference.set(object);
        return atomicReference;
    }

    public com.fasterxml.jackson.databind.deser.std.AtomicReferenceDeserializer withResolvedTyped(com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        com.fasterxml.jackson.databind.JavaType javaType = this._fullType;
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this._valueInstantiator;
        return new com.fasterxml.jackson.databind.deser.std.AtomicReferenceDeserializer(javaType, valueInstantiator, typeDeserializer, jsonDeserializer);
    }

    public com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer withResolved(com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        com.fasterxml.jackson.databind.deser.std.AtomicReferenceDeserializer atomicReferenceDeserializer = this.withResolvedTyped(typeDeserializer, jsonDeserializer);
        return atomicReferenceDeserializer;
    }
}
