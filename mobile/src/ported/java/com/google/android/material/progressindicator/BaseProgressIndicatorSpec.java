package com.google.android.material.progressindicator;

/** BaseProgressIndicatorSpec.java */
public abstract class BaseProgressIndicatorSpec {
    public int hideAnimationBehavior;
    public int[] indicatorColors;
    public int showAnimationBehavior;
    public int trackColor;
    public int trackCornerRadius;
    public int trackThickness;

    public BaseProgressIndicatorSpec(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2) {
        int[] array = new int[0];
        this.indicatorColors = array;
        android.content.res.Resources resources = context.getResources();
        int value3 = com.google.android.material.R.dimen.mtrl_progress_track_thickness;
        int value4 = resources.getDimensionPixelSize(value3);
        int[] array2 = com.google.android.material.R.styleable.BaseProgressIndicator;
        int[] array3 = new int[0];
        android.content.res.TypedArray typedArray = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(context, attributeSet, array2, value, value2, array3);
        int value5 = com.google.android.material.R.styleable.BaseProgressIndicator_trackThickness;
        int value6 = com.google.android.material.resources.MaterialResources.getDimensionPixelSize(context, typedArray, value5, value4);
        this.trackThickness = value6;
        int value7 = com.google.android.material.R.styleable.BaseProgressIndicator_trackCornerRadius;
        int value8 = com.google.android.material.resources.MaterialResources.getDimensionPixelSize(context, typedArray, value7, 0);
        int value9 = this.trackThickness;
        int value10 = (value9 / 2);
        int value11 = Math.min(value8, value10);
        this.trackCornerRadius = value11;
        int value12 = com.google.android.material.R.styleable.BaseProgressIndicator_showAnimationBehavior;
        int value13 = typedArray.getInt(value12, 0);
        this.showAnimationBehavior = value13;
        int value14 = com.google.android.material.R.styleable.BaseProgressIndicator_hideAnimationBehavior;
        int value15 = typedArray.getInt(value14, 0);
        this.hideAnimationBehavior = value15;
        this.loadIndicatorColors(context, typedArray);
        this.loadTrackColor(context, typedArray);
        typedArray.recycle();
    }

    private void loadIndicatorColors(android.content.Context context, android.content.res.TypedArray typedArray) {
        int value = com.google.android.material.R.styleable.BaseProgressIndicator_indicatorColor;
        boolean flag = typedArray.hasValue(value);
        if (flag) {
            int value2 = com.google.android.material.R.styleable.BaseProgressIndicator_indicatorColor;
            android.util.TypedValue typedValue = typedArray.peekValue(value2);
            int value3 = typedValue.type;
            if (value3 == 1) {
                android.content.res.Resources resources = context.getResources();
                int value4 = com.google.android.material.R.styleable.BaseProgressIndicator_indicatorColor;
                int value5 = typedArray.getResourceId(value4, -1);
                int[] array = resources.getIntArray(value5);
                this.indicatorColors = array;
                int length = array.length;
                if (length == 0) {
                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
                    throw illegalArgumentException;
                }
                return;
            }
            int value6 = com.google.android.material.R.styleable.BaseProgressIndicator_indicatorColor;
            int value7 = typedArray.getColor(value6, -1);
            int[] array2 = new int[] {value7};
            this.indicatorColors = array2;
            return;
        }
        int value8 = com.google.android.material.R.attr.colorPrimary;
        int value9 = com.google.android.material.color.MaterialColors.getColor(context, value8, -1);
        int[] array3 = new int[] {value9};
        this.indicatorColors = array3;
    }

    private void loadTrackColor(android.content.Context context, android.content.res.TypedArray typedArray) {
        int value = com.google.android.material.R.styleable.BaseProgressIndicator_trackColor;
        boolean flag = typedArray.hasValue(value);
        if (!flag) {
            int[] array = this.indicatorColors;
            int value2 = array[0];
            this.trackColor = value2;
            android.content.res.Resources.Theme theme = context.getTheme();
            int[] array2 = new int[] {0x1010033};
            android.content.res.TypedArray typedArray2 = theme.obtainStyledAttributes(array2);
            float value3 = typedArray2.getFloat(0, 0.20000000298023224f);
            typedArray2.recycle();
            float value4 = (value3 * 255.0f);
            int value5 = (int) value4;
            int value6 = this.trackColor;
            int value7 = com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(value6, value5);
            this.trackColor = value7;
            return;
        }
        int value8 = com.google.android.material.R.styleable.BaseProgressIndicator_trackColor;
        int value9 = typedArray.getColor(value8, -1);
        this.trackColor = value9;
    }

    public boolean isHideAnimationEnabled() {
        int value = this.hideAnimationBehavior;
        if (value == 0) {
            return false;
        }
        return true;
    }

    public boolean isShowAnimationEnabled() {
        int value = this.showAnimationBehavior;
        if (value == 0) {
            return false;
        }
        return true;
    }

    public abstract void validateSpec();
}
