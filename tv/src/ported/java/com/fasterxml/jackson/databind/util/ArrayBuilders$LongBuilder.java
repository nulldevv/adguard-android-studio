package com.fasterxml.jackson.databind.util;

/** ArrayBuilders.java */
public final class ArrayBuilders$LongBuilder extends com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder {
    public ArrayBuilders$LongBuilder() {
        super();
    }

    public Object _constructArray(int value) {
        long[] array = this._constructArrayTyped(value);
        return array;
    }

    public final long[] _constructArrayTyped(int value) {
        return new long[value];
    }
}
