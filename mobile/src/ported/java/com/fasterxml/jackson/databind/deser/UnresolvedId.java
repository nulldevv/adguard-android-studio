package com.fasterxml.jackson.databind.deser;

/** UnresolvedId.java */
public class UnresolvedId {
    private final Object _id;
    private final com.fasterxml.jackson.core.JsonLocation _location;
    private final Class _type;

    public UnresolvedId(Object object, Class type, com.fasterxml.jackson.core.JsonLocation jsonLocation) {
        this._id = object;
        this._type = type;
        this._location = jsonLocation;
    }

    public Object getId() {
        return this._id;
    }

    public com.fasterxml.jackson.core.JsonLocation getLocation() {
        return this._location;
    }

    public Class getType() {
        return this._type;
    }

    public String toString() {
        Object object = this._id;
        Class type = this._type;
        String text = com.fasterxml.jackson.databind.util.ClassUtil.nameOf(type);
        com.fasterxml.jackson.core.JsonLocation jsonLocation = this._location;
        Object[] array = new Object[] {object, text, jsonLocation};
        return String.format("Object id [%s] (for %s) at %s", array);
    }
}
