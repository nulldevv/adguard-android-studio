package com.fasterxml.jackson.databind.util;

/** ArrayBuilders.java */
public final class ArrayBuilders$DoubleBuilder extends com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder {
    public ArrayBuilders$DoubleBuilder() {
        super();
    }

    public Object _constructArray(int value) {
        double[] array = this._constructArrayTyped(value);
        return array;
    }

    public final double[] _constructArrayTyped(int value) {
        return new double[value];
    }
}
