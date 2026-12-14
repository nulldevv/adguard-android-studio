package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class m implements java.util.function.BiFunction {
    public final double a;

    public m(double value) {
        this.a = value;
    }

    public final Object apply(Object object, Object object2) {
        double value = this.a;
        Double item = (Double) object;
        Double item2 = (Double) object2;
        Double item3 = com.google.android.material.color.utilities.DynamicColor.s(value, item, item2);
        return item3;
    }
}
