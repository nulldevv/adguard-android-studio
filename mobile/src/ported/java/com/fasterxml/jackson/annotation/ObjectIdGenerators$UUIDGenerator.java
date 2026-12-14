package com.fasterxml.jackson.annotation;

/** ObjectIdGenerators.java */
public final class ObjectIdGenerators$UUIDGenerator extends com.fasterxml.jackson.annotation.ObjectIdGenerators$Base {
    private static final long serialVersionUID = 1L;

    public ObjectIdGenerators$UUIDGenerator() {
        this(Object.class);
    }

    private ObjectIdGenerators$UUIDGenerator(Class type) {
        super(Object.class);
    }

    public boolean canUseFor(com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator) {
        Class type = objectIdGenerator.getClass();
        Class type2 = com.fasterxml.jackson.annotation.ObjectIdGenerators$UUIDGenerator.class;
        if (type != type2) {
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator forScope(Class type) {
        return this;
    }

    public Object generateId(Object object) {
        java.util.UUID uUID = this.generateIdTyped(object);
        return uUID;
    }

    public java.util.UUID generateIdTyped(Object object) {
        return java.util.UUID.randomUUID();
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey key(Object object) {
        if (object != null) {
            Class type = com.fasterxml.jackson.annotation.ObjectIdGenerators$UUIDGenerator.class;
            return new com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey(type, (Class) null, object);
        }
        return null;
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator newForSerialization(Object object) {
        return this;
    }
}
