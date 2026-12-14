package com.fasterxml.jackson.datatype.jdk8;

/** OptionalSerializer.java */
public class OptionalSerializer extends com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer {
    private static final long serialVersionUID = 1L;

    public OptionalSerializer(com.fasterxml.jackson.databind.type.ReferenceType referenceType, boolean flag, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        super(referenceType, flag, typeSerializer, jsonSerializer);
    }

    public OptionalSerializer(com.fasterxml.jackson.datatype.jdk8.OptionalSerializer optionalSerializer, com.fasterxml.jackson.databind.BeanProperty beanProperty, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer, com.fasterxml.jackson.databind.util.NameTransformer nameTransformer, Object object, boolean flag) {
        super((com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) optionalSerializer, beanProperty, typeSerializer, jsonSerializer, nameTransformer, object, flag);
    }

    public Object _getReferenced(Object object) {
        java.util.Optional optional = (java.util.Optional) object;
        return this._getReferenced(optional);
    }

    public Object _getReferenced(java.util.Optional optional) {
        return optional.get();
    }

    public Object _getReferencedIfPresent(Object object) {
        java.util.Optional optional = (java.util.Optional) object;
        return this._getReferencedIfPresent(optional);
    }

    public Object _getReferencedIfPresent(java.util.Optional optional) {
        boolean flag = optional.isPresent();
        if (!flag) {
            return null;
        }
        Object object = optional.get();
        return object;
    }

    public boolean _isValuePresent(Object object) {
        java.util.Optional optional = (java.util.Optional) object;
        return this._isValuePresent(optional);
    }

    public boolean _isValuePresent(java.util.Optional optional) {
        return optional.isPresent();
    }

    public com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer withContentInclusion(Object object, boolean flag) {
        com.fasterxml.jackson.databind.BeanProperty beanProperty = this._property;
        com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer = this._valueTypeSerializer;
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = this._valueSerializer;
        com.fasterxml.jackson.databind.util.NameTransformer nameTransformer = this._unwrapper;
        com.fasterxml.jackson.datatype.jdk8.OptionalSerializer optionalSerializer = new com.fasterxml.jackson.datatype.jdk8.OptionalSerializer(this, beanProperty, typeSerializer, jsonSerializer, nameTransformer, object, flag);
        return optionalSerializer;
    }

    public com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer withResolved(com.fasterxml.jackson.databind.BeanProperty beanProperty, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer, com.fasterxml.jackson.databind.util.NameTransformer nameTransformer) {
        Object object = this._suppressableValue;
        boolean flag = this._suppressNulls;
        com.fasterxml.jackson.datatype.jdk8.OptionalSerializer optionalSerializer = new com.fasterxml.jackson.datatype.jdk8.OptionalSerializer(this, beanProperty, typeSerializer, jsonSerializer, nameTransformer, object, flag);
        return optionalSerializer;
    }
}
