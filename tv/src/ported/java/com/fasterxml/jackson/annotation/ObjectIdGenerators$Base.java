package com.fasterxml.jackson.annotation;

/** ObjectIdGenerators.java */
abstract class ObjectIdGenerators$Base extends com.fasterxml.jackson.annotation.ObjectIdGenerator {
    protected final Class _scope;

    public ObjectIdGenerators$Base(Class type) {
        super();
        this._scope = type;
    }

    public boolean canUseFor(com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator) {
        Class type = objectIdGenerator.getClass();
        Class type2 = this.getClass();
        if (type != type2) {
            return false;
        }
        Class type3 = objectIdGenerator.getScope();
        Class type4 = this._scope;
        if (type3 != type4) {
            return false;
        }
        return true;
    }

    public abstract Object generateId(Object object);

    public Class getScope() {
        return this._scope;
    }
}
