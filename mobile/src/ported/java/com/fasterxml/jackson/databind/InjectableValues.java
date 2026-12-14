package com.fasterxml.jackson.databind;

/** InjectableValues.java */
public abstract class InjectableValues {
    public InjectableValues() {}

    public abstract Object findInjectableValue(Object object, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanProperty beanProperty, Object object2);
}
