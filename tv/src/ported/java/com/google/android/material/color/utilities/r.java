package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class r implements java.util.function.Function {
    public final java.util.function.Function a;

    public r(java.util.function.Function function) {
        this.a = function;
    }

    public final Object apply(Object object) {
        java.util.function.Function function = this.a;
        com.google.android.material.color.utilities.DynamicScheme dynamicScheme = (com.google.android.material.color.utilities.DynamicScheme) object;
        Double item = com.google.android.material.color.utilities.DynamicColor.o(function, dynamicScheme);
        return item;
    }
}
