package com.google.android.material.dialog;

/** MaterialDialogs.java */
public class MaterialDialogs {
    private MaterialDialogs() {}

    public static android.graphics.Rect getDialogBackgroundInsets(android.content.Context context, int value, int value2) {
        int[] array = com.google.android.material.R.styleable.MaterialAlertDialog;
        int[] array2 = new int[0];
        android.content.res.TypedArray typedArray = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(context, (android.util.AttributeSet) null, array, value, value2, array2);
        int value3 = com.google.android.material.R.styleable.MaterialAlertDialog_backgroundInsetStart;
        android.content.res.Resources resources = context.getResources();
        int value4 = com.google.android.material.R.dimen.mtrl_alert_dialog_background_inset_start;
        int value5 = resources.getDimensionPixelSize(value4);
        int value6 = typedArray.getDimensionPixelSize(value3, value5);
        int value7 = com.google.android.material.R.styleable.MaterialAlertDialog_backgroundInsetTop;
        android.content.res.Resources resources2 = context.getResources();
        int value8 = com.google.android.material.R.dimen.mtrl_alert_dialog_background_inset_top;
        int value9 = resources2.getDimensionPixelSize(value8);
        int value10 = typedArray.getDimensionPixelSize(value7, value9);
        int value11 = com.google.android.material.R.styleable.MaterialAlertDialog_backgroundInsetEnd;
        android.content.res.Resources resources3 = context.getResources();
        int value12 = com.google.android.material.R.dimen.mtrl_alert_dialog_background_inset_end;
        int value13 = resources3.getDimensionPixelSize(value12);
        int value14 = typedArray.getDimensionPixelSize(value11, value13);
        int value15 = com.google.android.material.R.styleable.MaterialAlertDialog_backgroundInsetBottom;
        android.content.res.Resources resources4 = context.getResources();
        int value16 = com.google.android.material.R.dimen.mtrl_alert_dialog_background_inset_bottom;
        int value17 = resources4.getDimensionPixelSize(value16);
        int value18 = typedArray.getDimensionPixelSize(value15, value17);
        typedArray.recycle();
        android.content.res.Resources resources5 = context.getResources();
        android.content.res.Configuration configuration = resources5.getConfiguration();
        int value19 = configuration.getLayoutDirection();
        if (value19 != 1) {
            return new android.graphics.Rect(value6, value10, value14, value18);
        }
        return new android.graphics.Rect(value14, value10, value6, value18);
    }

    public static android.graphics.drawable.InsetDrawable insetDrawable(android.graphics.drawable.Drawable drawable, android.graphics.Rect rect) {
        int value = rect.left;
        int value2 = rect.top;
        int value3 = rect.right;
        int value4 = rect.bottom;
        android.graphics.drawable.InsetDrawable insetDrawable = new android.graphics.drawable.InsetDrawable(drawable, value, value2, value3, value4);
        return insetDrawable;
    }
}
