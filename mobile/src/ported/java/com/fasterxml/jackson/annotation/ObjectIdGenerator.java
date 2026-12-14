package com.fasterxml.jackson.annotation;

/** ObjectIdGenerator.java */
public abstract class ObjectIdGenerator implements java.io.Serializable {
    public ObjectIdGenerator() {}

    public abstract boolean canUseFor(com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator);

    public abstract com.fasterxml.jackson.annotation.ObjectIdGenerator forScope(Class type);

    public abstract Object generateId(Object object);

    public abstract Class getScope();

    public boolean isValidReferencePropertyName(String text, Object object) {
        return false;
    }

    public abstract com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey key(Object object);

    public boolean maySerializeAsObject() {
        return false;
    }

    public abstract com.fasterxml.jackson.annotation.ObjectIdGenerator newForSerialization(Object object);
}
