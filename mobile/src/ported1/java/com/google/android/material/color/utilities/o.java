package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class o implements java.util.function.Function {
    public final double a;

    public o(double value) {
        this.a = value;
    }

    public final Object apply(Object object) {
        double value = this.a;
        Double item = (Double) object;
        Double item2 = com.google.android.material.color.utilities.DynamicColor.n(value, item);
        return item2;
    }
}
