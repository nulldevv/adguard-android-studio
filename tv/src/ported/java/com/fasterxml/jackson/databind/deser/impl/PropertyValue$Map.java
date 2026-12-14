package com.fasterxml.jackson.databind.deser.impl;

/** PropertyValue.java */
final class PropertyValue$Map extends com.fasterxml.jackson.databind.deser.impl.PropertyValue {
    final Object _key;

    public PropertyValue$Map(com.fasterxml.jackson.databind.deser.impl.PropertyValue propertyValue, Object object, Object object2) {
        super(propertyValue, object);
        this._key = object2;
    }

    public void assign(Object object) {
        java.util.Map map = (java.util.Map) object;
        Object object2 = this._key;
        Object object3 = this.value;
        map.put(object2, object3);
    }
}
