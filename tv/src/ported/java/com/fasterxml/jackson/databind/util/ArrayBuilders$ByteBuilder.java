package com.fasterxml.jackson.databind.util;

/** ArrayBuilders.java */
public final class ArrayBuilders$ByteBuilder extends com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder {
    public ArrayBuilders$ByteBuilder() {
        super();
    }

    public Object _constructArray(int value) {
        byte[] array = this._constructArrayTyped(value);
        return array;
    }

    public final byte[] _constructArrayTyped(int value) {
        return new byte[value];
    }
}
