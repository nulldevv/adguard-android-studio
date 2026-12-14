package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class h implements java.util.function.Function {
    public final com.google.android.material.color.utilities.DynamicScheme a;

    public h(com.google.android.material.color.utilities.DynamicScheme dynamicScheme) {
        this.a = dynamicScheme;
    }

    public final Object apply(Object object) {
        com.google.android.material.color.utilities.DynamicScheme dynamicScheme = this.a;
        com.google.android.material.color.utilities.DynamicColor dynamicColor = (com.google.android.material.color.utilities.DynamicColor) object;
        Double item = com.google.android.material.color.utilities.DynamicColor.m(dynamicScheme, dynamicColor);
        return item;
    }
}
