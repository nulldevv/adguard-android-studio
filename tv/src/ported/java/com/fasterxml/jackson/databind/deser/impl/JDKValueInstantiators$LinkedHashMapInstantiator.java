package com.fasterxml.jackson.databind.deser.impl;

/** JDKValueInstantiators.java */
class JDKValueInstantiators$LinkedHashMapInstantiator extends com.fasterxml.jackson.databind.deser.ValueInstantiator$Base implements java.io.Serializable {
    public static final com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$LinkedHashMapInstantiator INSTANCE;
    private static final long serialVersionUID = 2L;

    static {
        com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$LinkedHashMapInstantiator linkedHashMapInstantiator = new com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$LinkedHashMapInstantiator();
        INSTANCE = linkedHashMapInstantiator;
    }

    public JDKValueInstantiators$LinkedHashMapInstantiator() {
        super(java.util.LinkedHashMap.class);
    }

    public boolean canCreateUsingDefault() {
        return true;
    }

    public boolean canInstantiate() {
        return true;
    }

    public Object createUsingDefault(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        return linkedHashMap;
    }
}
