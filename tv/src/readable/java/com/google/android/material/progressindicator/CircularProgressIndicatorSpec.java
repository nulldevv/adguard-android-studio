package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R.attr;
import com.google.android.material.R.dimen;
import com.google.android.material.R.styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;

public final class CircularProgressIndicatorSpec extends BaseProgressIndicatorSpec {
    public int indicatorDirection;
    public int indicatorInset;
    public int indicatorSize;

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int number) {
        this(context, attributeSet, number, CircularProgressIndicator.DEF_STYLE_RES);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int number, int number2) {
        super(context, attributeSet, number, number2);
        int resources = context.getResources().getDimensionPixelSize(dimen.mtrl_progress_circular_size_medium);
        int resources2 = context.getResources().getDimensionPixelSize(dimen.mtrl_progress_circular_inset_medium);
        TypedArray typedArray = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, styleable.CircularProgressIndicator, number, number2, new int[0]);
        this.indicatorSize = Math.max(
            MaterialResources.getDimensionPixelSize(context, typedArray, styleable.CircularProgressIndicator_indicatorSize, resources), super.trackThickness * 2
        );
        this.indicatorInset = MaterialResources.getDimensionPixelSize(context, typedArray, styleable.CircularProgressIndicator_indicatorInset, resources2);
        this.indicatorDirection = typedArray.getInt(styleable.CircularProgressIndicator_indicatorDirectionCircular, 0);
        typedArray.recycle();
        this.validateSpec();
    }

    public void validateSpec() {
    }
}
