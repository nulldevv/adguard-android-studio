package com.google.android.material.progressindicator;

/** DrawingDelegate.java */
abstract class DrawingDelegate {
    protected com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange drawable;
    com.google.android.material.progressindicator.BaseProgressIndicatorSpec spec;

    public DrawingDelegate(com.google.android.material.progressindicator.BaseProgressIndicatorSpec baseProgressIndicatorSpec) {
        this.spec = baseProgressIndicatorSpec;
    }

    public abstract void adjustCanvas(android.graphics.Canvas canvas, android.graphics.Rect rect, float value);

    public abstract void fillIndicator(android.graphics.Canvas canvas, android.graphics.Paint paint, float value, float value2, int value3);

    public abstract void fillTrack(android.graphics.Canvas canvas, android.graphics.Paint paint);

    public abstract int getPreferredHeight();

    public abstract int getPreferredWidth();

    public void registerDrawable(com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange) {
        this.drawable = drawableWithAnimatedVisibilityChange;
    }

    public void validateSpecAndAdjustCanvas(android.graphics.Canvas canvas, android.graphics.Rect rect, float value) {
        com.google.android.material.progressindicator.BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.spec;
        baseProgressIndicatorSpec.validateSpec();
        this.adjustCanvas(canvas, rect, value);
    }
}
