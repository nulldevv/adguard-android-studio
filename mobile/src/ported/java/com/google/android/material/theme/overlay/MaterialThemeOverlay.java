package com.google.android.material.theme.overlay;

/** MaterialThemeOverlay.java */
public class MaterialThemeOverlay {
    private static final int[] ANDROID_THEME_OVERLAY_ATTRS;
    private static final int[] MATERIAL_THEME_OVERLAY_ATTR;

    static {
        int value = com.google.android.material.R.attr.theme;
        int[] array = new int[] {0x1010000, value};
        ANDROID_THEME_OVERLAY_ATTRS = array;
        int value2 = com.google.android.material.R.attr.materialThemeOverlay;
        int[] array2 = new int[] {value2};
        MATERIAL_THEME_OVERLAY_ATTR = array2;
    }

    private MaterialThemeOverlay() {}

    private static int obtainAndroidThemeOverlayId(android.content.Context context, android.util.AttributeSet attributeSet) {
        int[] array = com.google.android.material.theme.overlay.MaterialThemeOverlay.ANDROID_THEME_OVERLAY_ATTRS;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        int value = typedArray.getResourceId(0, 0);
        int value2 = typedArray.getResourceId(1, 0);
        typedArray.recycle();
        if (value == 0) {
            return value2;
        }
        return value;
    }

    private static int obtainMaterialThemeOverlayId(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2) {
        int[] array = com.google.android.material.theme.overlay.MaterialThemeOverlay.MATERIAL_THEME_OVERLAY_ATTR;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array, value, value2);
        int value3 = typedArray.getResourceId(0, 0);
        typedArray.recycle();
        return value3;
    }

    public static android.content.Context wrap(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2) {
        int value3 = com.google.android.material.theme.overlay.MaterialThemeOverlay.obtainMaterialThemeOverlayId(context, attributeSet, value, value2);
        boolean flag = context instanceof androidx.appcompat.view.ContextThemeWrapper;
        if (!flag) {
            if (value3 == 0) {
                return context;
            }
            if (0 == 0) {
                androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, value3);
                int value4 = com.google.android.material.theme.overlay.MaterialThemeOverlay.obtainAndroidThemeOverlayId(context, attributeSet);
                if (value4 == 0) {
                    return contextThemeWrapper;
                }
                android.content.res.Resources.Theme theme = ((android.content.Context) contextThemeWrapper).getTheme();
                theme.applyStyle(value4, true);
                return contextThemeWrapper;
            }
            return context;
        }
        androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper2 = (androidx.appcompat.view.ContextThemeWrapper) context;
        int value5 = contextThemeWrapper2.getThemeResId();
        if (value5 != value3) {
            if (value3 == 0) {
                return context;
            }
            if (0 == 0) {
                androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper3 = new androidx.appcompat.view.ContextThemeWrapper(context, value3);
                int value6 = com.google.android.material.theme.overlay.MaterialThemeOverlay.obtainAndroidThemeOverlayId(context, attributeSet);
                if (value6 == 0) {
                    return contextThemeWrapper3;
                }
                android.content.res.Resources.Theme theme2 = ((android.content.Context) contextThemeWrapper3).getTheme();
                theme2.applyStyle(value6, true);
                return contextThemeWrapper3;
            }
            return context;
        }
        if (value3 == 0) {
            return context;
        }
        if (1 == 0) {
            androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper4 = new androidx.appcompat.view.ContextThemeWrapper(context, value3);
            int value7 = com.google.android.material.theme.overlay.MaterialThemeOverlay.obtainAndroidThemeOverlayId(context, attributeSet);
            if (value7 == 0) {
                return contextThemeWrapper4;
            }
            android.content.res.Resources.Theme theme3 = ((android.content.Context) contextThemeWrapper4).getTheme();
            theme3.applyStyle(value7, true);
            return contextThemeWrapper4;
        }
        return context;
    }
}
