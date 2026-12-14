package com.fasterxml.jackson.databind.deser.impl;

/** PropertyValue.java */
final class PropertyValue$Regular extends com.fasterxml.jackson.databind.deser.impl.PropertyValue {
    final com.fasterxml.jackson.databind.deser.SettableBeanProperty _property;

    public PropertyValue$Regular(com.fasterxml.jackson.databind.deser.impl.PropertyValue propertyValue, Object object, com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty) {
        super(propertyValue, object);
        this._property = settableBeanProperty;
    }

    public void assign(Object object) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this._property;
        Object object2 = this.value;
        settableBeanProperty.set(object, object2);
    }
}
