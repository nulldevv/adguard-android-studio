package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class k implements java.util.function.Function {
    public final int a;

    public k(int value) {
        this.a = value;
    }

    public final Object apply(Object object) {
        int value = this.a;
        com.google.android.material.color.utilities.DynamicScheme dynamicScheme = (com.google.android.material.color.utilities.DynamicScheme) object;
        com.google.android.material.color.utilities.TonalPalette tonalPalette = com.google.android.material.color.utilities.DynamicColor.a(value, dynamicScheme);
        return tonalPalette;
    }
}
