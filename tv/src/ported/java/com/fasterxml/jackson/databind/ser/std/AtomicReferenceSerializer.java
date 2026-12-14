package com.fasterxml.jackson.databind.ser.std;

/** AtomicReferenceSerializer.java */
public class AtomicReferenceSerializer extends com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer {
    private static final long serialVersionUID = 1L;

    public AtomicReferenceSerializer(com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer atomicReferenceSerializer, com.fasterxml.jackson.databind.BeanProperty beanProperty, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer, com.fasterxml.jackson.databind.util.NameTransformer nameTransformer, Object object, boolean flag) {
        super((com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) atomicReferenceSerializer, beanProperty, typeSerializer, jsonSerializer, nameTransformer, object, flag);
    }

    public AtomicReferenceSerializer(com.fasterxml.jackson.databind.type.ReferenceType referenceType, boolean flag, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        super(referenceType, flag, typeSerializer, jsonSerializer);
    }

    public Object _getReferenced(Object object) {
        java.util.concurrent.atomic.AtomicReference atomicReference = (java.util.concurrent.atomic.AtomicReference) object;
        return this._getReferenced(atomicReference);
    }

    public Object _getReferenced(java.util.concurrent.atomic.AtomicReference atomicReference) {
        return atomicReference.get();
    }

    public Object _getReferencedIfPresent(Object object) {
        java.util.concurrent.atomic.AtomicReference atomicReference = (java.util.concurrent.atomic.AtomicReference) object;
        return this._getReferencedIfPresent(atomicReference);
    }

    public Object _getReferencedIfPresent(java.util.concurrent.atomic.AtomicReference atomicReference) {
        return atomicReference.get();
    }

    public boolean _isValuePresent(Object object) {
        java.util.concurrent.atomic.AtomicReference atomicReference = (java.util.concurrent.atomic.AtomicReference) object;
        return this._isValuePresent(atomicReference);
    }

    public boolean _isValuePresent(java.util.concurrent.atomic.AtomicReference atomicReference) {
        Object object = atomicReference.get();
        if (object == null) {
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer withContentInclusion(Object object, boolean flag) {
        com.fasterxml.jackson.databind.BeanProperty beanProperty = this._property;
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._valueTypeSerializer;
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = this._valueSerializer;
        com.fasterxml.jackson.databind.util.NameTransformer nameTransformer = this._unwrapper;
        com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer atomicReferenceSerializer = new com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer(this, beanProperty, typeSerializer, jsonSerializer, nameTransformer, object, flag);
        return atomicReferenceSerializer;
    }

    public com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer withResolved(com.fasterxml.jackson.databind.BeanProperty beanProperty, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer, com.fasterxml.jackson.databind.util.NameTransformer nameTransformer) {
        Object object = this._suppressableValue;
        boolean flag = this._suppressNulls;
        com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer atomicReferenceSerializer = new com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer(this, beanProperty, typeSerializer, jsonSerializer, nameTransformer, object, flag);
        return atomicReferenceSerializer;
    }
}
