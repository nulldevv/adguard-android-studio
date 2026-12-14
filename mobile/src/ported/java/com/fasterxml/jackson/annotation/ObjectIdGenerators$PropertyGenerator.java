package com.fasterxml.jackson.annotation;

/** ObjectIdGenerators.java */
public abstract class ObjectIdGenerators$PropertyGenerator extends com.fasterxml.jackson.annotation.ObjectIdGenerators$Base {
    private static final long serialVersionUID = 1L;

    public ObjectIdGenerators$PropertyGenerator(Class type) {
        super(type);
    }

    public boolean canUseFor(com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator) {
        return super.canUseFor(objectIdGenerator);
    }

    public Class getScope() {
        return super.getScope();
    }
}
