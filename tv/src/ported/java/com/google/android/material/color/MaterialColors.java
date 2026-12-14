package com.google.android.material.color;

/** MaterialColors.java */
public class MaterialColors {
    public static final float ALPHA_DISABLED = 0.38f;
    public static final float ALPHA_DISABLED_LOW = 0.12f;
    public static final float ALPHA_FULL = 1.0f;
    public static final float ALPHA_LOW = 0.32f;
    public static final float ALPHA_MEDIUM = 0.54f;
    private static final int TONE_ACCENT_CONTAINER_DARK = 30;
    private static final int TONE_ACCENT_CONTAINER_LIGHT = 90;
    private static final int TONE_ACCENT_DARK = 80;
    private static final int TONE_ACCENT_LIGHT = 40;
    private static final int TONE_ON_ACCENT_CONTAINER_DARK = 90;
    private static final int TONE_ON_ACCENT_CONTAINER_LIGHT = 10;
    private static final int TONE_ON_ACCENT_DARK = 20;
    private static final int TONE_ON_ACCENT_LIGHT = 100;

    private MaterialColors() {}

    public static int compositeARGBWithAlpha(int value, int value2) {
        int value3 = android.graphics.Color.alpha(value);
        int value4 = (value3 * value2);
        int value5 = (value4 / 255);
        return androidx.core.graphics.ColorUtils.setAlphaComponent(value, value5);
    }

    public static int getColor(android.content.Context context, int value, int value2) {
        android.util.TypedValue typedValue = com.google.android.material.resources.MaterialAttributes.resolve(context, value);
        if (typedValue == null) {
            return value2;
        }
        return com.google.android.material.color.MaterialColors.resolveColor(context, typedValue);
    }

    public static int getColor(android.content.Context context, int value, String text) {
        android.util.TypedValue typedValue = com.google.android.material.resources.MaterialAttributes.resolveTypedValueOrThrow(context, value, text);
        return com.google.android.material.color.MaterialColors.resolveColor(context, typedValue);
    }

    public static int getColor(android.view.View view, int value) {
        android.content.Context context = view.getContext();
        android.util.TypedValue typedValue = com.google.android.material.resources.MaterialAttributes.resolveTypedValueOrThrow(view, value);
        return com.google.android.material.color.MaterialColors.resolveColor(context, typedValue);
    }

    public static int getColor(android.view.View view, int value, int value2) {
        android.content.Context context = view.getContext();
        return com.google.android.material.color.MaterialColors.getColor(context, value, value2);
    }

    private static int getColorRole(int value, int value2) {
        com.google.android.material.color.utilities.Hct hct = com.google.android.material.color.utilities.Hct.fromInt(value);
        double value3 = (double) value2;
        hct.setTone(value3);
        return hct.toInt();
    }

    public static com.google.android.material.color.ColorRoles getColorRoles(int value, boolean flag) {
        if (!flag) {
            int value2 = com.google.android.material.color.MaterialColors.getColorRole(value, 80);
            int value3 = com.google.android.material.color.MaterialColors.getColorRole(value, 20);
            int value4 = com.google.android.material.color.MaterialColors.getColorRole(value, 30);
            int value5 = com.google.android.material.color.MaterialColors.getColorRole(value, 90);
            return new com.google.android.material.color.ColorRoles(value2, value3, value4, value5);
        }
        int value6 = com.google.android.material.color.MaterialColors.getColorRole(value, 40);
        int value7 = com.google.android.material.color.MaterialColors.getColorRole(value, 100);
        int value8 = com.google.android.material.color.MaterialColors.getColorRole(value, 90);
        int value9 = com.google.android.material.color.MaterialColors.getColorRole(value, 10);
        com.google.android.material.color.ColorRoles colorRoles = new com.google.android.material.color.ColorRoles(value6, value7, value8, value9);
        return colorRoles;
    }

    public static com.google.android.material.color.ColorRoles getColorRoles(android.content.Context context, int value) {
        int value2 = com.google.android.material.R.attr.isLightTheme;
        boolean flag = com.google.android.material.resources.MaterialAttributes.resolveBoolean(context, value2, true);
        return com.google.android.material.color.MaterialColors.getColorRoles(value, flag);
    }

    public static android.content.res.ColorStateList getColorStateList(android.content.Context context, int value, android.content.res.ColorStateList colorStateList) {
        android.util.TypedValue typedValue = com.google.android.material.resources.MaterialAttributes.resolve(context, value);
        if (typedValue == null) {
            if (0 != 0) {
                return null;
            }
            return colorStateList;
        }
        android.content.res.ColorStateList colorStateList2 = com.google.android.material.color.MaterialColors.resolveColorStateList(context, typedValue);
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        return colorStateList;
    }

    public static android.content.res.ColorStateList getColorStateListOrNull(android.content.Context context, int value) {
        android.util.TypedValue typedValue = com.google.android.material.resources.MaterialAttributes.resolve(context, value);
        if (typedValue != null) {
            int value2 = typedValue.resourceId;
            if (value2 == 0) {
                int value3 = typedValue.data;
                if (value3 == 0) {
                    return null;
                }
                return android.content.res.ColorStateList.valueOf(value3);
            }
            return androidx.core.content.ContextCompat.getColorStateList(context, value2);
        }
        return null;
    }

    public static int harmonize(int value, int value2) {
        return com.google.android.material.color.utilities.Blend.harmonize(value, value2);
    }

    public static int harmonizeWithPrimary(android.content.Context context, int value) {
        int value2 = com.google.android.material.R.attr.colorPrimary;
        Class type = com.google.android.material.color.MaterialColors.class;
        String text = type.getCanonicalName();
        int value3 = com.google.android.material.color.MaterialColors.getColor(context, value2, text);
        return com.google.android.material.color.MaterialColors.harmonize(value, value3);
    }

    public static boolean isColorLight(int value) {
        if (value == 0) {
            return false;
        }
        double value2 = androidx.core.graphics.ColorUtils.calculateLuminance(value);
        int value3 = (value2 == 0.5d ? 0 : value2 > 0.5d ? 1 : -1);
        if (value3 <= 0) {
            return false;
        }
        return true;
    }

    public static int layer(int value, int value2) {
        return androidx.core.graphics.ColorUtils.compositeColors(value2, value);
    }

    public static int layer(int value, int value2, float value3) {
        int value4 = android.graphics.Color.alpha(value2);
        float value5 = (float) value4;
        float value6 = (value5 * value3);
        int value7 = Math.round(value6);
        int value8 = androidx.core.graphics.ColorUtils.setAlphaComponent(value2, value7);
        return com.google.android.material.color.MaterialColors.layer(value, value8);
    }

    public static int layer(android.view.View view, int value, int value2) {
        return com.google.android.material.color.MaterialColors.layer(view, value, value2, 1.0f);
    }

    public static int layer(android.view.View view, int value, int value2, float value3) {
        int value4 = com.google.android.material.color.MaterialColors.getColor(view, value);
        int value5 = com.google.android.material.color.MaterialColors.getColor(view, value2);
        return com.google.android.material.color.MaterialColors.layer(value4, value5, value3);
    }

    private static int resolveColor(android.content.Context context, android.util.TypedValue typedValue) {
        int value = typedValue.resourceId;
        if (value == 0) {
            return typedValue.data;
        }
        return androidx.core.content.ContextCompat.getColor(context, value);
    }

    private static android.content.res.ColorStateList resolveColorStateList(android.content.Context context, android.util.TypedValue typedValue) {
        int value = typedValue.resourceId;
        if (value == 0) {
            int value2 = typedValue.data;
            return android.content.res.ColorStateList.valueOf(value2);
        }
        return androidx.core.content.ContextCompat.getColorStateList(context, value);
    }
}
