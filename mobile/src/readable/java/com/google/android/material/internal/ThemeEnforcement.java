package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R.attr;
import com.google.android.material.R.styleable;
import com.google.android.material.resources.MaterialAttributes;

public final class ThemeEnforcement {
    private static final int[] APPCOMPAT_CHECK_ATTRS = new int[]{attr.colorPrimary};
    private static final String APPCOMPAT_THEME_NAME = "Theme.AppCompat";
    private static final int[] MATERIAL_CHECK_ATTRS = new int[]{attr.colorPrimaryVariant};
    private static final String MATERIAL_THEME_NAME = "Theme.MaterialComponents";

    private ThemeEnforcement() {
    }

    public static void checkAppCompatTheme(Context context) {
        checkTheme(context, APPCOMPAT_CHECK_ATTRS, "Theme.AppCompat");
    }

    private static void checkCompatibleTheme(Context context, AttributeSet attributeSet, int number, int number2) {
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.ThemeEnforcement, number, number2);
        boolean flag = typedArray.getBoolean(styleable.ThemeEnforcement_enforceMaterialTheme, false);
        typedArray.recycle();
        if (flag) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(attr.isMaterialTheme, typedValue, true) || typedValue.type == 18 && typedValue.data == 0) {
                checkMaterialTheme(context);
            }
        }

        checkAppCompatTheme(context);
    }

    public static void checkMaterialTheme(Context context) {
        checkTheme(context, MATERIAL_CHECK_ATTRS, "Theme.MaterialComponents");
    }

    private static void checkTextAppearance(Context context, AttributeSet attributeSet, int[] indices, int number, int number2, int... value) {
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.ThemeEnforcement, number, number2);
        int number3 = styleable.ThemeEnforcement_enforceTextAppearance;
        boolean flag = false;
        if (!typedArray.getBoolean(number3, false)) {
            typedArray.recycle();
        } else {
            if (value != null && value.length != 0) {
                flag = isCustomTextAppearanceValid(context, attributeSet, indices, number, number2, value);
            } else if (typedArray.getResourceId(styleable.ThemeEnforcement_android_textAppearance, -1) != -1) {
                flag = true;
            }

            typedArray.recycle();
            if (!flag) {
                throw new IllegalArgumentException(
                    "This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant)."
                );
            }
        }
    }

    private static void checkTheme(Context context, int[] indices, String text) {
        if (!isTheme(context, indices)) {
            StringBuilder builder = new StringBuilder();
            builder.append("The style on this component requires your app theme to be ");
            builder.append(text);
            builder.append(" (or a descendant).");
            throw new IllegalArgumentException(builder.toString());
        }
    }

    public static boolean isAppCompatTheme(Context context) {
        return isTheme(context, APPCOMPAT_CHECK_ATTRS);
    }

    private static boolean isCustomTextAppearanceValid(Context context, AttributeSet attributeSet, int[] indices, int number, int number2, int... value) {
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, indices, number, number2);
        number2 = value.length;

        for (int index = 0; index < number2; index++) {
            if (typedArray.getResourceId(value[index], -1) == -1) {
                typedArray.recycle();
                return false;
            }
        }

        typedArray.recycle();
        return true;
    }

    public static boolean isMaterial3Theme(Context context) {
        return MaterialAttributes.resolveBoolean(context, attr.isMaterial3Theme, false);
    }

    public static boolean isMaterialTheme(Context context) {
        return isTheme(context, MATERIAL_CHECK_ATTRS);
    }

    private static boolean isTheme(Context context, int[] indices) {
        TypedArray typedArray = context.obtainStyledAttributes(indices);

        for (int index = 0; index < indices.length; index++) {
            if (!typedArray.hasValue(index)) {
                typedArray.recycle();
                return false;
            }
        }

        typedArray.recycle();
        return true;
    }

    public static TypedArray obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] indices, int number, int number2, int... value) {
        checkCompatibleTheme(context, attributeSet, number, number2);
        checkTextAppearance(context, attributeSet, indices, number, number2, value);
        return context.obtainStyledAttributes(attributeSet, indices, number, number2);
    }

    public static TintTypedArray obtainTintedStyledAttributes(Context context, AttributeSet attributeSet, int[] indices, int number, int number2, int... value) {
        checkCompatibleTheme(context, attributeSet, number, number2);
        checkTextAppearance(context, attributeSet, indices, number, number2, value);
        return TintTypedArray.obtainStyledAttributes(context, attributeSet, indices, number, number2);
    }
}
