package com.google.android.material.resources;

/** MaterialResources.java */
public class MaterialResources {
    private static final float FONT_SCALE_1_3 = 1.3f;
    private static final float FONT_SCALE_2_0 = 2.0f;

    private MaterialResources() {}

    public static android.content.res.ColorStateList getColorStateList(android.content.Context context, android.content.res.TypedArray typedArray, int value) {
        boolean flag = typedArray.hasValue(value);
        if (!flag) {
            return typedArray.getColorStateList(value);
        }
        int value2 = typedArray.getResourceId(value, 0);
        if (value2 == 0) {
            return typedArray.getColorStateList(value);
        }
        android.content.res.ColorStateList colorStateList = androidx.appcompat.content.res.AppCompatResources.getColorStateList(context, value2);
        if (colorStateList == null) {
            return typedArray.getColorStateList(value);
        }
        return colorStateList;
    }

    public static android.content.res.ColorStateList getColorStateList(android.content.Context context, androidx.appcompat.widget.TintTypedArray tintTypedArray, int value) {
        boolean flag = tintTypedArray.hasValue(value);
        if (!flag) {
            return tintTypedArray.getColorStateList(value);
        }
        int value2 = tintTypedArray.getResourceId(value, 0);
        if (value2 == 0) {
            return tintTypedArray.getColorStateList(value);
        }
        android.content.res.ColorStateList colorStateList = androidx.appcompat.content.res.AppCompatResources.getColorStateList(context, value2);
        if (colorStateList == null) {
            return tintTypedArray.getColorStateList(value);
        }
        return colorStateList;
    }

    private static int getComplexUnit(android.util.TypedValue typedValue) {
        return typedValue.getComplexUnit();
    }

    public static int getDimensionPixelSize(android.content.Context context, android.content.res.TypedArray typedArray, int value, int value2) {
        android.util.TypedValue typedValue = new android.util.TypedValue();
        boolean flag = typedArray.getValue(value, typedValue);
        if (!flag) {
            return typedArray.getDimensionPixelSize(value, value2);
        }
        int value3 = typedValue.type;
        if (value3 == 2) {
            android.content.res.Resources.Theme theme = context.getTheme();
            int value4 = typedValue.data;
            int[] array = new int[] {value4};
            android.content.res.TypedArray typedArray2 = theme.obtainStyledAttributes(array);
            int value5 = typedArray2.getDimensionPixelSize(0, value2);
            typedArray2.recycle();
            return value5;
        }
        return typedArray.getDimensionPixelSize(value, value2);
    }

    public static android.graphics.drawable.Drawable getDrawable(android.content.Context context, android.content.res.TypedArray typedArray, int value) {
        boolean flag = typedArray.hasValue(value);
        if (!flag) {
            return typedArray.getDrawable(value);
        }
        int value2 = typedArray.getResourceId(value, 0);
        if (value2 == 0) {
            return typedArray.getDrawable(value);
        }
        android.graphics.drawable.Drawable drawable = androidx.appcompat.content.res.AppCompatResources.getDrawable(context, value2);
        if (drawable == null) {
            return typedArray.getDrawable(value);
        }
        return drawable;
    }

    public static int getIndexWithValue(android.content.res.TypedArray typedArray, int value, int value2) {
        boolean flag = typedArray.hasValue(value);
        if (!flag) {
            return value2;
        }
        return value;
    }

    public static com.google.android.material.resources.TextAppearance getTextAppearance(android.content.Context context, android.content.res.TypedArray typedArray, int value) {
        boolean flag = typedArray.hasValue(value);
        if (!flag) {
            return null;
        }
        int value2 = typedArray.getResourceId(value, 0);
        if (value2 == 0) {
            return null;
        }
        return new com.google.android.material.resources.TextAppearance(context, value2);
    }

    public static int getUnscaledTextSize(android.content.Context context, int value, int value2) {
        if (value != 0) {
            int[] array = com.google.android.material.R.styleable.TextAppearance;
            android.content.res.TypedArray typedArray = context.obtainStyledAttributes(value, array);
            android.util.TypedValue typedValue = new android.util.TypedValue();
            int value3 = com.google.android.material.R.styleable.TextAppearance_android_textSize;
            boolean flag = typedArray.getValue(value3, typedValue);
            typedArray.recycle();
            if (flag) {
                int value4 = com.google.android.material.resources.MaterialResources.getComplexUnit(typedValue);
                if (value4 != 2) {
                    int value5 = typedValue.data;
                    android.content.res.Resources resources = context.getResources();
                    android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    return android.util.TypedValue.complexToDimensionPixelSize(value5, displayMetrics);
                }
                int value6 = typedValue.data;
                float value7 = android.util.TypedValue.complexToFloat(value6);
                android.content.res.Resources resources2 = context.getResources();
                android.util.DisplayMetrics displayMetrics2 = resources2.getDisplayMetrics();
                float value8 = displayMetrics2.density;
                float value9 = (value7 * value8);
                return Math.round(value9);
            }
            return value2;
        }
        return value2;
    }

    public static boolean isFontScaleAtLeast1_3(android.content.Context context) {
        android.content.res.Resources resources = context.getResources();
        android.content.res.Configuration configuration = resources.getConfiguration();
        float value = configuration.fontScale;
        int value2 = (value == 1.2999999523162842f ? 0 : value > 1.2999999523162842f ? 1 : -1);
        if (value2 < 0) {
            return false;
        }
        return true;
    }

    public static boolean isFontScaleAtLeast2_0(android.content.Context context) {
        android.content.res.Resources resources = context.getResources();
        android.content.res.Configuration configuration = resources.getConfiguration();
        float value = configuration.fontScale;
        int value2 = (value == 2.0f ? 0 : value > 2.0f ? 1 : -1);
        if (value2 < 0) {
            return false;
        }
        return true;
    }
}
