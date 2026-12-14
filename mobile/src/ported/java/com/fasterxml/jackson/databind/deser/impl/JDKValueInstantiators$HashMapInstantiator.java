package com.fasterxml.jackson.databind.deser.impl;

/** JDKValueInstantiators.java */
class JDKValueInstantiators$HashMapInstantiator extends com.fasterxml.jackson.databind.deser.ValueInstantiator$Base implements java.io.Serializable {
    public static final com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$HashMapInstantiator INSTANCE;
    private static final long serialVersionUID = 2L;

    static {
        com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$HashMapInstantiator hashMapInstantiator = new com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$HashMapInstantiator();
        INSTANCE = hashMapInstantiator;
    }

    public JDKValueInstantiators$HashMapInstantiator() {
        super(java.util.HashMap.class);
    }

    public boolean canCreateUsingDefault() {
        return true;
    }

    public boolean canInstantiate() {
        return true;
    }

    public Object createUsingDefault(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.HashMap hashMap = new java.util.HashMap();
        return hashMap;
    }
}
