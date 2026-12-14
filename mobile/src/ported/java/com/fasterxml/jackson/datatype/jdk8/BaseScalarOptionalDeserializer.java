package com.fasterxml.jackson.datatype.jdk8;

/** BaseScalarOptionalDeserializer.java */
public abstract class BaseScalarOptionalDeserializer extends com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer {
    protected final Object _empty;

    public BaseScalarOptionalDeserializer(Class type, Object object) {
        super(type);
        this._empty = object;
    }

    public Object getNullValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        return this._empty;
    }
}
