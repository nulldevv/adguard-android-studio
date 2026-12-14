package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class i implements java.util.function.BiFunction {
    public final java.util.function.Function a;
    public final com.google.android.material.color.utilities.DynamicScheme b;
    public final java.util.function.Function c;

    public i(java.util.function.Function function, com.google.android.material.color.utilities.DynamicScheme dynamicScheme, java.util.function.Function function2) {
        this.a = function;
        this.b = dynamicScheme;
        this.c = function2;
    }

    public final Object apply(Object object, Object object2) {
        java.util.function.Function function = this.a;
        com.google.android.material.color.utilities.DynamicScheme dynamicScheme = this.b;
        java.util.function.Function function2 = this.c;
        Double item = (Double) object;
        Double item2 = (Double) object2;
        Double item3 = com.google.android.material.color.utilities.DynamicColor.i(function, dynamicScheme, function2, item, item2);
        return item3;
    }
}
