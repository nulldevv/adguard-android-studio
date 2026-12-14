package com.fasterxml.jackson.databind.deser.impl;

/** PropertyValue.java */
final class PropertyValue$Any extends com.fasterxml.jackson.databind.deser.impl.PropertyValue {
    final com.fasterxml.jackson.databind.deser.SettableAnyProperty _property;
    final String _propertyName;

    public PropertyValue$Any(com.fasterxml.jackson.databind.deser.impl.PropertyValue propertyValue, Object object, com.fasterxml.jackson.databind.deser.SettableAnyProperty settableAnyProperty, String text) {
        super(propertyValue, object);
        this._property = settableAnyProperty;
        this._propertyName = text;
    }

    public void assign(Object object) {
        com.fasterxml.jackson.databind.deser.SettableAnyProperty settableAnyProperty = this._property;
        String text = this._propertyName;
        Object object2 = this.value;
        settableAnyProperty.set(object, (Object) text, object2);
    }
}
