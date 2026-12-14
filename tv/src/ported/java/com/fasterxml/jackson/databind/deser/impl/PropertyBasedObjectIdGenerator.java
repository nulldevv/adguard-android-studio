package com.fasterxml.jackson.databind.deser.impl;

/** PropertyBasedObjectIdGenerator.java */
public class PropertyBasedObjectIdGenerator extends com.fasterxml.jackson.annotation.ObjectIdGenerators$PropertyGenerator {
    private static final long serialVersionUID = 1L;

    public PropertyBasedObjectIdGenerator(Class type) {
        super(type);
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator forScope(Class type) {
        Class type2 = this._scope;
        if (type != type2) {
            com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator propertyBasedObjectIdGenerator = new com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator(type);
            return propertyBasedObjectIdGenerator;
        }
        return this;
    }

    public Object generateId(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey key(Object object) {
        if (object != null) {
            Class type = this.getClass();
            Class type2 = this._scope;
            return new com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey(type, type2, object);
        }
        return null;
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator newForSerialization(Object object) {
        return this;
    }
}
