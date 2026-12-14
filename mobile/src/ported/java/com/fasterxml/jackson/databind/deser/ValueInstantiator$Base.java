package com.fasterxml.jackson.databind.deser;

/** ValueInstantiator.java */
public class ValueInstantiator$Base extends com.fasterxml.jackson.databind.deser.ValueInstantiator implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final Class _valueType;

    public ValueInstantiator$Base(com.fasterxml.jackson.databind.JavaType javaType) {
        super();
        Class type = javaType.getRawClass();
        this._valueType = type;
    }

    public ValueInstantiator$Base(Class type) {
        super();
        this._valueType = type;
    }

    public Class getValueClass() {
        return this._valueType;
    }

    public String getValueTypeDesc() {
        Class type = this._valueType;
        return type.getName();
    }
}
