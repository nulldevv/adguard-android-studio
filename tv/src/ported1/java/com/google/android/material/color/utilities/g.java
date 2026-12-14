package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class g implements java.util.function.BiFunction {
    public final java.util.function.Function a;
    public final com.google.android.material.color.utilities.DynamicScheme b;

    public g(java.util.function.Function function, com.google.android.material.color.utilities.DynamicScheme dynamicScheme) {
        this.a = function;
        this.b = dynamicScheme;
    }

    public final Object apply(Object object, Object object2) {
        java.util.function.Function function = this.a;
        com.google.android.material.color.utilities.DynamicScheme dynamicScheme = this.b;
        Double item = (Double) object;
        Double item2 = (Double) object2;
        Double item3 = com.google.android.material.color.utilities.DynamicColor.k(function, dynamicScheme, item, item2);
        return item3;
    }
}
