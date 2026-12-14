package com.google.android.material.shape;

/** InterpolateOnScrollPositionChangeHelper.java */
class InterpolateOnScrollPositionChangeHelper$1 implements android.view.ViewTreeObserver.OnScrollChangedListener {
    final com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper this$0;

    public InterpolateOnScrollPositionChangeHelper$1(com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper interpolateOnScrollPositionChangeHelper) {
        this.this$0 = interpolateOnScrollPositionChangeHelper;
    }

    public void onScrollChanged() {
        com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper interpolateOnScrollPositionChangeHelper = this.this$0;
        interpolateOnScrollPositionChangeHelper.updateInterpolationForScreenPosition();
    }
}
