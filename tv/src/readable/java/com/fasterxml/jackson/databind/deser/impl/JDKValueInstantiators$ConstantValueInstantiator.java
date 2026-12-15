package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.ValueInstantiator$Base;
import java.io.Serializable;

/** JDKValueInstantiators.java */
class JDKValueInstantiators$ConstantValueInstantiator extends ValueInstantiator$Base implements Serializable {
    private static final long serialVersionUID = 2L;
    protected final Object _value;

    public JDKValueInstantiators$ConstantValueInstantiator(Object value) {
        super(value.getClass());
        this._value = value;
    }

    public boolean canCreateUsingDefault() {
        return true;
    }

    public boolean canInstantiate() {
        return true;
    }

    public Object createUsingDefault(DeserializationContext deserializationContext) {
        return this._value;
    }
}
