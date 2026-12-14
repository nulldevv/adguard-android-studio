package com.fasterxml.jackson.annotation;

/** ObjectIdGenerators.java */
public final class ObjectIdGenerators$StringIdGenerator extends com.fasterxml.jackson.annotation.ObjectIdGenerators$Base {
    private static final long serialVersionUID = 1L;

    public ObjectIdGenerators$StringIdGenerator() {
        this(Object.class);
    }

    private ObjectIdGenerators$StringIdGenerator(Class type) {
        super(Object.class);
    }

    public boolean canUseFor(com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator) {
        return objectIdGenerator instanceof com.fasterxml.jackson.annotation.ObjectIdGenerators$StringIdGenerator;
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator forScope(Class type) {
        return this;
    }

    public Object generateId(Object object) {
        String text = this.generateIdTyped(object);
        return text;
    }

    public String generateIdTyped(Object object) {
        java.util.UUID uUID = java.util.UUID.randomUUID();
        return uUID.toString();
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey key(Object object) {
        if (object != null) {
            Class type = com.fasterxml.jackson.annotation.ObjectIdGenerators$StringIdGenerator.class;
            return new com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey(type, (Class) null, object);
        }
        return null;
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator newForSerialization(Object object) {
        return this;
    }
}
