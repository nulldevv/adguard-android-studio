package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class s implements java.util.function.Function {
    public final java.util.function.Function a;

    public s(java.util.function.Function function) {
        this.a = function;
    }

    public final Object apply(Object object) {
        java.util.function.Function function = this.a;
        com.google.android.material.color.utilities.DynamicScheme dynamicScheme = (com.google.android.material.color.utilities.DynamicScheme) object;
        Double item = com.google.android.material.color.utilities.DynamicColor.j(function, dynamicScheme);
        return item;
    }
}
