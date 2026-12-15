package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.R.attr;
import com.google.android.material.R.style;

public final class CircularProgressIndicator extends BaseProgressIndicator {
    public static final int DEF_STYLE_RES = style.Widget_MaterialComponents_CircularProgressIndicator;
    public static final int INDICATOR_DIRECTION_CLOCKWISE = 0;
    public static final int INDICATOR_DIRECTION_COUNTERCLOCKWISE = 1;

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number, DEF_STYLE_RES);
        this.initializeDrawables();
    }

    private void initializeDrawables() {
        this.setIndeterminateDrawable(IndeterminateDrawable.createCircularDrawable(this.getContext(), (CircularProgressIndicatorSpec)super.spec));
        this.setProgressDrawable(DeterminateDrawable.createCircularDrawable(this.getContext(), (CircularProgressIndicatorSpec)super.spec));
    }

    public CircularProgressIndicatorSpec createSpec(Context context, AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec)super.spec).indicatorDirection;
    }

    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec)super.spec).indicatorInset;
    }

    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec)super.spec).indicatorSize;
    }

    public void setIndicatorDirection(int number) {
        ((CircularProgressIndicatorSpec)super.spec).indicatorDirection = number;
        this.invalidate();
    }

    public void setIndicatorInset(int number) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = super.spec;
        if (((CircularProgressIndicatorSpec)baseProgressIndicatorSpec).indicatorInset != number) {
            ((CircularProgressIndicatorSpec)baseProgressIndicatorSpec).indicatorInset = number;
            this.invalidate();
        }
    }

    public void setIndicatorSize(int number) {
        number = Math.max(number, this.getTrackThickness() * 2);
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = super.spec;
        if (((CircularProgressIndicatorSpec)baseProgressIndicatorSpec).indicatorSize != number) {
            ((CircularProgressIndicatorSpec)baseProgressIndicatorSpec).indicatorSize = number;
            ((CircularProgressIndicatorSpec)baseProgressIndicatorSpec).validateSpec();
            this.invalidate();
        }
    }

    public void setTrackThickness(int number) {
        super.setTrackThickness(number);
        ((CircularProgressIndicatorSpec)super.spec).validateSpec();
    }
}
