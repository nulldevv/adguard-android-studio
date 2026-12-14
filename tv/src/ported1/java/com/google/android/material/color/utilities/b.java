package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class b implements java.util.function.Function {
    public final java.util.function.Function a;
    public final java.util.function.Function b;
    public final java.util.function.Function c;

    public b(java.util.function.Function function, java.util.function.Function function2, java.util.function.Function function3) {
        this.a = function;
        this.b = function2;
        this.c = function3;
    }

    public final Object apply(Object object) {
        java.util.function.Function function = this.a;
        java.util.function.Function function2 = this.b;
        java.util.function.Function function3 = this.c;
        com.google.android.material.color.utilities.DynamicScheme dynamicScheme = (com.google.android.material.color.utilities.DynamicScheme) object;
        Double item = com.google.android.material.color.utilities.DynamicColor.q(function, function2, function3, dynamicScheme);
        return item;
    }
}
