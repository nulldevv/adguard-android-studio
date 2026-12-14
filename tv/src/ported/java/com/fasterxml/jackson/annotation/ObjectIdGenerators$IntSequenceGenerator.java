package com.fasterxml.jackson.annotation;

/** ObjectIdGenerators.java */
public final class ObjectIdGenerators$IntSequenceGenerator extends com.fasterxml.jackson.annotation.ObjectIdGenerators$Base {
    private static final long serialVersionUID = 1L;
    protected transient int _nextValue;

    public ObjectIdGenerators$IntSequenceGenerator() {
        this(Object.class, -1);
    }

    public ObjectIdGenerators$IntSequenceGenerator(Class type, int value) {
        super(type);
        this._nextValue = value;
    }

    public boolean canUseFor(com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator) {
        return super.canUseFor(objectIdGenerator);
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator forScope(Class type) {
        Class type2 = this._scope;
        if (type2 != type) {
            int value = this._nextValue;
            com.fasterxml.jackson.annotation.ObjectIdGenerators$IntSequenceGenerator intSequenceGenerator = new com.fasterxml.jackson.annotation.ObjectIdGenerators$IntSequenceGenerator(type, value);
            return intSequenceGenerator;
        }
        return this;
    }

    public Integer generateIdTyped(Object object) {
        if (object != null) {
            int value = this._nextValue;
            int value2 = (value + 1);
            this._nextValue = value2;
            return Integer.valueOf(value);
        }
        return null;
    }

    public Object generateId(Object object) {
        Integer integer = this.generateIdTyped(object);
        return integer;
    }

    public int initialValue() {
        return 1;
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey key(Object object) {
        if (object != null) {
            Class type = com.fasterxml.jackson.annotation.ObjectIdGenerators$IntSequenceGenerator.class;
            Class type2 = this._scope;
            return new com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey(type, type2, object);
        }
        return null;
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator newForSerialization(Object object) {
        Class type = this._scope;
        int value = this.initialValue();
        com.fasterxml.jackson.annotation.ObjectIdGenerators$IntSequenceGenerator intSequenceGenerator = new com.fasterxml.jackson.annotation.ObjectIdGenerators$IntSequenceGenerator(type, value);
        return intSequenceGenerator;
    }
}
