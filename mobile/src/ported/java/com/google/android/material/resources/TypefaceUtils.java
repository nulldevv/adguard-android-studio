package com.google.android.material.resources;

/** TypefaceUtils.java */
public class TypefaceUtils {
    private TypefaceUtils() {}

    public static android.graphics.Typeface maybeCopyWithFontWeightAdjustment(android.content.Context context, android.graphics.Typeface typeface) {
        android.content.res.Resources resources = context.getResources();
        android.content.res.Configuration configuration = resources.getConfiguration();
        return com.google.android.material.resources.TypefaceUtils.maybeCopyWithFontWeightAdjustment(configuration, typeface);
    }

    public static android.graphics.Typeface maybeCopyWithFontWeightAdjustment(android.content.res.Configuration configuration, android.graphics.Typeface typeface) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 31) {
            return null;
        }
        int value2 = com.google.android.material.resources.a.a(configuration);
        if (value2 == 0x7fffffff) {
            return null;
        }
        int value3 = com.google.android.material.resources.a.a(configuration);
        if (value3 == 0) {
            return null;
        }
        if (typeface == null) {
            return null;
        }
        int value4 = typeface.getWeight();
        int value5 = com.google.android.material.resources.a.a(configuration);
        int value6 = (value4 + value5);
        int value7 = androidx.core.math.MathUtils.clamp(value6, 1, 1000);
        boolean flag = typeface.isItalic();
        return android.graphics.Typeface.create(typeface, value7, flag);
    }
}
