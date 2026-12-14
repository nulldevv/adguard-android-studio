package com.fasterxml.jackson.databind.deser.impl;

/** PropertyValue.java */
public abstract class PropertyValue {
    public final com.fasterxml.jackson.databind.deser.impl.PropertyValue next;
    public final Object value;

    public PropertyValue(com.fasterxml.jackson.databind.deser.impl.PropertyValue propertyValue, Object object) {
        this.next = propertyValue;
        this.value = object;
    }

    public abstract void assign(Object object);
}
