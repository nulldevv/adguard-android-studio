package com.fasterxml.jackson.databind.deser.impl;

/** JDKValueInstantiators.java */
class JDKValueInstantiators$ArrayListInstantiator extends com.fasterxml.jackson.databind.deser.ValueInstantiator$Base implements java.io.Serializable {
    public static final com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ArrayListInstantiator INSTANCE;
    private static final long serialVersionUID = 2L;

    static {
        com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ArrayListInstantiator arrayListInstantiator = new com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ArrayListInstantiator();
        INSTANCE = arrayListInstantiator;
    }

    public JDKValueInstantiators$ArrayListInstantiator() {
        super(java.util.ArrayList.class);
    }

    public boolean canCreateUsingDefault() {
        return true;
    }

    public boolean canInstantiate() {
        return true;
    }

    public Object createUsingDefault(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        return arrayList;
    }
}
