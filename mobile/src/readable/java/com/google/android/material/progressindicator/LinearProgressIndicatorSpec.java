package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R.attr;
import com.google.android.material.R.styleable;
import com.google.android.material.internal.ThemeEnforcement;

public final class LinearProgressIndicatorSpec extends BaseProgressIndicatorSpec {
    boolean drawHorizontallyInverse;
    public int indeterminateAnimationType;
    public int indicatorDirection;

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int number) {
        this(context, attributeSet, number, LinearProgressIndicator.DEF_STYLE_RES);
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int number, int number2) {
        super(context, attributeSet, number, number2);
        int[] indices = styleable.LinearProgressIndicator;
        number = attr.linearProgressIndicatorStyle;
        number2 = LinearProgressIndicator.DEF_STYLE_RES;
        boolean flag = false;
        TypedArray typedArray = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, indices, number, number2, new int[0]);
        this.indeterminateAnimationType = typedArray.getInt(styleable.LinearProgressIndicator_indeterminateAnimationType, 1);
        this.indicatorDirection = typedArray.getInt(styleable.LinearProgressIndicator_indicatorDirectionLinear, 0);
        typedArray.recycle();
        this.validateSpec();
        if (this.indicatorDirection == 1) {
            flag = true;
        }

        this.drawHorizontallyInverse = flag;
    }

    public void validateSpec() {
        if (this.indeterminateAnimationType == 0) {
            if (super.trackCornerRadius > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }

            if (super.indicatorColors.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
