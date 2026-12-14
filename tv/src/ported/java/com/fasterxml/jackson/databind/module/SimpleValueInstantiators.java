package com.fasterxml.jackson.databind.module;

/** SimpleValueInstantiators.java */
public class SimpleValueInstantiators extends com.fasterxml.jackson.databind.deser.ValueInstantiators$Base implements java.io.Serializable {
    private static final long serialVersionUID = -8929386427526115130L;
    protected java.util.HashMap _classMappings;

    public SimpleValueInstantiators() {
        super();
        java.util.HashMap hashMap = new java.util.HashMap();
        this._classMappings = hashMap;
    }

    public com.fasterxml.jackson.databind.module.SimpleValueInstantiators addValueInstantiator(Class type, com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator) {
        java.util.HashMap hashMap = this._classMappings;
        com.fasterxml.jackson.databind.type.ClassKey classKey = new com.fasterxml.jackson.databind.type.ClassKey(type);
        hashMap.put((Object) classKey, (Object) valueInstantiator);
        return this;
    }

    public com.fasterxml.jackson.databind.deser.ValueInstantiator findValueInstantiator(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator) {
        java.util.HashMap hashMap = this._classMappings;
        Class type = beanDescription.getBeanClass();
        com.fasterxml.jackson.databind.type.ClassKey classKey = new com.fasterxml.jackson.databind.type.ClassKey(type);
        Object object = hashMap.get((Object) classKey);
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator2 = (com.fasterxml.jackson.databind.deser.ValueInstantiator) object;
        if (valueInstantiator2 != null) {
            return valueInstantiator2;
        }
        return valueInstantiator;
    }
}
