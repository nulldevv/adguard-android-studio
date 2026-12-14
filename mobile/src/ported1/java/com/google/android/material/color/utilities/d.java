package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class d implements java.util.function.Function {
    public final com.google.android.material.color.utilities.TonalPalette a;

    public d(com.google.android.material.color.utilities.TonalPalette tonalPalette) {
        this.a = tonalPalette;
    }

    public final Object apply(Object object) {
        com.google.android.material.color.utilities.TonalPalette tonalPalette = this.a;
        com.google.android.material.color.utilities.DynamicScheme dynamicScheme = (com.google.android.material.color.utilities.DynamicScheme) object;
        com.google.android.material.color.utilities.TonalPalette tonalPalette2 = com.google.android.material.color.utilities.DynamicColor.f(tonalPalette, dynamicScheme);
        return tonalPalette2;
    }
}
