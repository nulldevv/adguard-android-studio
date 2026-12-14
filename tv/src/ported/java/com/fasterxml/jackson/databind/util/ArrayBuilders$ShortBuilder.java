package com.fasterxml.jackson.databind.util;

/** ArrayBuilders.java */
public final class ArrayBuilders$ShortBuilder extends com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder {
    public ArrayBuilders$ShortBuilder() {
        super();
    }

    public Object _constructArray(int value) {
        short[] array = this._constructArrayTyped(value);
        return array;
    }

    public final short[] _constructArrayTyped(int value) {
        return new short[value];
    }
}
