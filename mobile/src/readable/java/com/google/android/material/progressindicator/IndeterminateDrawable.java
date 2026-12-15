package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;

public final class IndeterminateDrawable extends DrawableWithAnimatedVisibilityChange {
    private IndeterminateAnimatorDelegate animatorDelegate;
    private DrawingDelegate drawingDelegate;

    public IndeterminateDrawable(Context context, BaseProgressIndicatorSpec baseProgressIndicatorSpec, DrawingDelegate drawingDelegate, IndeterminateAnimatorDelegate indeterminateAnimatorDelegate) {
        super(context, baseProgressIndicatorSpec);
        this.setDrawingDelegate(drawingDelegate);
        this.setAnimatorDelegate(indeterminateAnimatorDelegate);
    }

    public static IndeterminateDrawable createCircularDrawable(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new IndeterminateDrawable(context, circularProgressIndicatorSpec, new CircularDrawingDelegate(circularProgressIndicatorSpec), new CircularIndeterminateAnimatorDelegate(circularProgressIndicatorSpec));
    }

    public static IndeterminateDrawable createLinearDrawable(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        LinearDrawingDelegate linearDrawingDelegate = new LinearDrawingDelegate(linearProgressIndicatorSpec);
        Object value;
        if (linearProgressIndicatorSpec.indeterminateAnimationType == 0) {
            value = new LinearIndeterminateContiguousAnimatorDelegate(linearProgressIndicatorSpec);
        } else {
            value = new LinearIndeterminateDisjointAnimatorDelegate(context, linearProgressIndicatorSpec);
        }

        return new IndeterminateDrawable(context, linearProgressIndicatorSpec, linearDrawingDelegate, (IndeterminateAnimatorDelegate)value);
    }

    public void clearAnimationCallbacks() {
        super.clearAnimationCallbacks();
    }

    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!this.getBounds().isEmpty() && this.isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.drawingDelegate.validateSpecAndAdjustCanvas(canvas, this.getBounds(), this.getGrowFraction());
            this.drawingDelegate.fillTrack(canvas, super.paint);
            int number = 0;

            while (true) {
                IndeterminateAnimatorDelegate animatorDelegate = this.animatorDelegate;
                int[] indices = animatorDelegate.segmentColors;
                if (number >= indices.length) {
                    canvas.restore();
                    break;
                }

                DrawingDelegate drawingDelegate = this.drawingDelegate;
                Paint paint = super.paint;
                float[] values = animatorDelegate.segmentPositions;
                int number2 = number * 2;
                drawingDelegate.fillIndicator(canvas, paint, values[number2], values[number2 + 1], indices[number]);
                number++;
            }
        }
    }

    public int getAlpha() {
        return super.getAlpha();
    }

    public IndeterminateAnimatorDelegate getAnimatorDelegate() {
        return this.animatorDelegate;
    }

    public DrawingDelegate getDrawingDelegate() {
        return this.drawingDelegate;
    }

    public int getIntrinsicHeight() {
        return this.drawingDelegate.getPreferredHeight();
    }

    public int getIntrinsicWidth() {
        return this.drawingDelegate.getPreferredWidth();
    }

    public int getOpacity() {
        return super.getOpacity();
    }

    public boolean hideNow() {
        return super.hideNow();
    }

    public boolean isHiding() {
        return super.isHiding();
    }

    public boolean isRunning() {
        return super.isRunning();
    }

    public boolean isShowing() {
        return super.isShowing();
    }

    public void registerAnimationCallback(Animatable2Compat$AnimationCallback animationCallback) {
        super.registerAnimationCallback(animationCallback);
    }

    public void setAlpha(int number) {
        super.setAlpha(number);
    }

    public void setAnimatorDelegate(IndeterminateAnimatorDelegate animatorDelegate) {
        this.animatorDelegate = animatorDelegate;
        animatorDelegate.registerDrawable(this);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    public void setDrawingDelegate(DrawingDelegate drawingDelegate) {
        this.drawingDelegate = drawingDelegate;
        drawingDelegate.registerDrawable(this);
    }

    public boolean setVisible(boolean flag, boolean flag2) {
        return super.setVisible(flag, flag2);
    }

    public boolean setVisible(boolean flag, boolean flag2, boolean flag3) {
        return super.setVisible(flag, flag2, flag3);
    }

    public boolean setVisibleInternal(boolean flag, boolean flag2, boolean flag3) {
        flag2 = super.setVisibleInternal(flag, flag2, flag3);
        if (!this.isRunning()) {
            this.animatorDelegate.cancelAnimatorImmediately();
        }

        super.animatorDurationScaleProvider.getSystemAnimatorDurationScale(super.context.getContentResolver());
        if (flag && flag3) {
            this.animatorDelegate.startAnimator();
        }

        return flag2;
    }

    public void start() {
        super.start();
    }

    public void stop() {
        super.stop();
    }

    public boolean unregisterAnimationCallback(Animatable2Compat$AnimationCallback animationCallback) {
        return super.unregisterAnimationCallback(animationCallback);
    }
}
