package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class n implements java.util.function.Function {
    public final com.google.android.material.color.utilities.DynamicColor a;

    public n(com.google.android.material.color.utilities.DynamicColor dynamicColor) {
        this.a = dynamicColor;
    }

    public final Object apply(Object object) {
        com.google.android.material.color.utilities.DynamicColor dynamicColor = this.a;
        com.google.android.material.color.utilities.DynamicScheme dynamicScheme = (com.google.android.material.color.utilities.DynamicScheme) object;
        com.google.android.material.color.utilities.DynamicColor dynamicColor2 = com.google.android.material.color.utilities.DynamicColor.c(dynamicColor, dynamicScheme);
        return dynamicColor2;
    }
}
