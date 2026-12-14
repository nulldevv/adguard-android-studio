package com.fasterxml.jackson.databind.util;

/** ArrayBuilders.java */
public final class ArrayBuilders$FloatBuilder extends com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder {
    public ArrayBuilders$FloatBuilder() {
        super();
    }

    public Object _constructArray(int value) {
        float[] array = this._constructArrayTyped(value);
        return array;
    }

    public final float[] _constructArrayTyped(int value) {
        return new float[value];
    }
}
