package com.google.android.material.textview;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.Resources.Theme;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.R.attr;
import com.google.android.material.R.styleable;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context) {
        this(context, null);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int number) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, number, 0), attributeSet, number);
        this.initialize(attributeSet, number, 0);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int number, int number2) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, number, number2), attributeSet, number);
        this.initialize(attributeSet, number, number2);
    }

    private void applyLineHeightFromViewAppearance(Theme theme, int number) {
        TypedArray typedArray = theme.obtainStyledAttributes(number, styleable.MaterialTextAppearance);
        number = readFirstAvailableDimension(
            this.getContext(), typedArray, styleable.MaterialTextAppearance_android_lineHeight, styleable.MaterialTextAppearance_lineHeight
        );
        typedArray.recycle();
        if (number >= 0) {
            this.setLineHeight(number);
        }
    }

    private static boolean canApplyTextAppearanceLineHeight(Context context) {
        return MaterialAttributes.resolveBoolean(context, attr.textAppearanceLineHeightEnabled, true);
    }

    private static int findViewAppearanceResourceId(Theme theme, AttributeSet attributeSet, int resourceId, int number) {
        TypedArray typedArray = theme.obtainStyledAttributes(attributeSet, styleable.MaterialTextView, resourceId, number);
        resourceId = typedArray.getResourceId(styleable.MaterialTextView_android_textAppearance, -1);
        typedArray.recycle();
        return resourceId;
    }

    private void initialize(AttributeSet attributeSet, int number, int number2) {
        Context context = this.getContext();
        if (canApplyTextAppearanceLineHeight(context)) {
            Theme theme = context.getTheme();
            if (!viewAttrsHasLineHeight(context, theme, attributeSet, number, number2)) {
                number = findViewAppearanceResourceId(theme, attributeSet, number, number2);
                if (number != -1) {
                    this.applyLineHeightFromViewAppearance(theme, number);
                }
            }
        }
    }

    private static int readFirstAvailableDimension(Context context, TypedArray typedArray, int... value) {
        int number = 0;

        int dimensionPixelSize;
        for (dimensionPixelSize = -1; number < value.length && dimensionPixelSize < 0; number++) {
            dimensionPixelSize = MaterialResources.getDimensionPixelSize(context, typedArray, value[number], -1);
        }

        return dimensionPixelSize;
    }

    private static boolean viewAttrsHasLineHeight(Context context, Theme theme, AttributeSet attributeSet, int number, int number2) {
        TypedArray typedArray = theme.obtainStyledAttributes(attributeSet, styleable.MaterialTextView, number, number2);
        number = readFirstAvailableDimension(context, typedArray, styleable.MaterialTextView_android_lineHeight, styleable.MaterialTextView_lineHeight);
        typedArray.recycle();
        boolean flag = number != -1;

        return flag;
    }

    public void setTextAppearance(Context context, int number) {
        super.setTextAppearance(context, number);
        if (canApplyTextAppearanceLineHeight(context)) {
            this.applyLineHeightFromViewAppearance(context.getTheme(), number);
        }
    }
}
