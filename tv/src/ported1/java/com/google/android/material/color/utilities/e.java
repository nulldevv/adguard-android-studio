package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class e implements java.util.function.Function {
    public final com.google.android.material.color.utilities.Hct a;

    public e(com.google.android.material.color.utilities.Hct hct) {
        this.a = hct;
    }

    public final Object apply(Object object) {
        com.google.android.material.color.utilities.Hct hct = this.a;
        com.google.android.material.color.utilities.DynamicScheme dynamicScheme = (com.google.android.material.color.utilities.DynamicScheme) object;
        Double item = com.google.android.material.color.utilities.DynamicColor.e(hct, dynamicScheme);
        return item;
    }
}
