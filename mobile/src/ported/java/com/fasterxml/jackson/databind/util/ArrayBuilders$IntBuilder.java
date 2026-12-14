package com.fasterxml.jackson.databind.util;

/** ArrayBuilders.java */
public final class ArrayBuilders$IntBuilder extends com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder {
    public ArrayBuilders$IntBuilder() {
        super();
    }

    public Object _constructArray(int value) {
        int[] array = this._constructArrayTyped(value);
        return array;
    }

    public final int[] _constructArrayTyped(int value) {
        return new int[value];
    }
}
