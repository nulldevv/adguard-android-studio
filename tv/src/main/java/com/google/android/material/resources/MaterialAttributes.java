package com.google.android.material.resources;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.google.android.material.R.attr;
import com.google.android.material.R.dimen;

public class MaterialAttributes {
    public static TypedValue resolve(Context context, int number) {
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(number, typedValue, true) ? typedValue : null;
    }

    public static boolean resolveBoolean(Context context, int number, boolean flag) {
        TypedValue typedValue = resolve(context, number);
        boolean flag2 = flag;
        if (typedValue != null) {
            flag2 = flag;
            if (typedValue.type == 18) {
                flag2 = typedValue.data != 0;
            }
        }

        return flag2;
    }

    public static boolean resolveBooleanOrThrow(Context context, int number, String text) {
        boolean flag = resolveOrThrow(context, number, text) != 0;

        return flag;
    }

    public static int resolveDimension(Context context, int number, int number2) {
        TypedValue typedValue = resolve(context, number);
        float dimension;
        if (typedValue != null && typedValue.type == 5) {
            dimension = typedValue.getDimension(context.getResources().getDisplayMetrics());
        } else {
            dimension = context.getResources().getDimension(number2);
        }

        return (int)dimension;
    }

    public static int resolveInteger(Context context, int number, int number2) {
        TypedValue typedValue = resolve(context, number);
        number = number2;
        if (typedValue != null) {
            number = number2;
            if (typedValue.type == 16) {
                number = typedValue.data;
            }
        }

        return number;
    }

    public static int resolveMinimumAccessibleTouchTarget(Context context) {
        return resolveDimension(context, attr.minTouchTargetSize, dimen.mtrl_min_touch_target_size);
    }

    public static int resolveOrThrow(Context context, int number, String text) {
        return resolveTypedValueOrThrow(context, number, text).data;
    }

    public static int resolveOrThrow(View view, int number) {
        return resolveTypedValueOrThrow(view, number).data;
    }

    public static TypedValue resolveTypedValueOrThrow(Context context, int number, String text) {
        TypedValue typedValue = resolve(context, number);
        if (typedValue != null) {
            return typedValue;
        } else {
            throw new IllegalArgumentException(
                String.format(
                    "%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).",
                    text,
                    context.getResources().getResourceName(number)
                )
            );
        }
    }

    public static TypedValue resolveTypedValueOrThrow(View view, int number) {
        return resolveTypedValueOrThrow(view.getContext(), number, view.getClass().getCanonicalName());
    }
}
