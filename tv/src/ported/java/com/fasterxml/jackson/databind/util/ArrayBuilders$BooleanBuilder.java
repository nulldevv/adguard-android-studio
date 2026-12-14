package com.fasterxml.jackson.databind.util;

/** ArrayBuilders.java */
public final class ArrayBuilders$BooleanBuilder extends com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder {
    public ArrayBuilders$BooleanBuilder() {
        super();
    }

    public Object _constructArray(int value) {
        boolean[] array = this._constructArrayTyped(value);
        return array;
    }

    public final boolean[] _constructArrayTyped(int value) {
        return new boolean[value];
    }
}
