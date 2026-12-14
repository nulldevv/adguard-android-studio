package com.google.android.material.progressindicator;

/** DeterminateDrawable.java */
public final class DeterminateDrawable extends com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange {
    private static final androidx.dynamicanimation.animation.FloatPropertyCompat INDICATOR_LENGTH_IN_LEVEL;
    private static final int MAX_DRAWABLE_LEVEL = 10000;
    private static final float SPRING_FORCE_STIFFNESS = 50.0f;
    private com.google.android.material.progressindicator.DrawingDelegate drawingDelegate;
    private float indicatorFraction;
    private boolean skipAnimationOnLevelChange;
    private final androidx.dynamicanimation.animation.SpringAnimation springAnimation;
    private final androidx.dynamicanimation.animation.SpringForce springForce;

    static {
        com.google.android.material.progressindicator.DeterminateDrawable$1 item = new com.google.android.material.progressindicator.DeterminateDrawable$1("indicatorLevel");
        INDICATOR_LENGTH_IN_LEVEL = item;
    }

    public DeterminateDrawable(android.content.Context context, com.google.android.material.progressindicator.BaseProgressIndicatorSpec baseProgressIndicatorSpec, com.google.android.material.progressindicator.DrawingDelegate drawingDelegate) {
        super(context, baseProgressIndicatorSpec);
        this.skipAnimationOnLevelChange = false;
        this.setDrawingDelegate(drawingDelegate);
        androidx.dynamicanimation.animation.SpringForce springForce = new androidx.dynamicanimation.animation.SpringForce();
        this.springForce = springForce;
        springForce.setDampingRatio(1.0f);
        springForce.setStiffness(50.0f);
        androidx.dynamicanimation.animation.FloatPropertyCompat floatPropertyCompat = com.google.android.material.progressindicator.DeterminateDrawable.INDICATOR_LENGTH_IN_LEVEL;
        androidx.dynamicanimation.animation.SpringAnimation springAnimation = new androidx.dynamicanimation.animation.SpringAnimation((Object) this, floatPropertyCompat);
        this.springAnimation = springAnimation;
        springAnimation.setSpring(springForce);
        this.setGrowFraction(1.0f);
    }

    public static float access$000(com.google.android.material.progressindicator.DeterminateDrawable determinateDrawable) {
        return determinateDrawable.getIndicatorFraction();
    }

    public static void access$100(com.google.android.material.progressindicator.DeterminateDrawable determinateDrawable, float value) {
        determinateDrawable.setIndicatorFraction(value);
    }

    public static com.google.android.material.progressindicator.DeterminateDrawable createCircularDrawable(android.content.Context context, com.google.android.material.progressindicator.CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        com.google.android.material.progressindicator.CircularDrawingDelegate circularDrawingDelegate = new com.google.android.material.progressindicator.CircularDrawingDelegate(circularProgressIndicatorSpec);
        return new com.google.android.material.progressindicator.DeterminateDrawable(context, (com.google.android.material.progressindicator.BaseProgressIndicatorSpec) circularProgressIndicatorSpec, (com.google.android.material.progressindicator.DrawingDelegate) circularDrawingDelegate);
    }

    public static com.google.android.material.progressindicator.DeterminateDrawable createLinearDrawable(android.content.Context context, com.google.android.material.progressindicator.LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        com.google.android.material.progressindicator.LinearDrawingDelegate linearDrawingDelegate = new com.google.android.material.progressindicator.LinearDrawingDelegate(linearProgressIndicatorSpec);
        return new com.google.android.material.progressindicator.DeterminateDrawable(context, (com.google.android.material.progressindicator.BaseProgressIndicatorSpec) linearProgressIndicatorSpec, (com.google.android.material.progressindicator.DrawingDelegate) linearDrawingDelegate);
    }

    private float getIndicatorFraction() {
        return this.indicatorFraction;
    }

    private void setIndicatorFraction(float value) {
        this.indicatorFraction = value;
        this.invalidateSelf();
    }

    public void addSpringAnimationEndListener(androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener onAnimationEndListener) {
        androidx.dynamicanimation.animation.SpringAnimation springAnimation2 = this.springAnimation;
        ((androidx.dynamicanimation.animation.DynamicAnimation) springAnimation2).addEndListener(onAnimationEndListener);
    }

    public void clearAnimationCallbacks() {
        super.clearAnimationCallbacks();
    }

    public void draw(android.graphics.Canvas canvas) {
        android.graphics.Rect rect = new android.graphics.Rect();
        android.graphics.Rect rect2 = this.getBounds();
        boolean flag = rect2.isEmpty();
        if (flag) {
            return;
        }
        boolean flag2 = this.isVisible();
        if (!flag2) {
            return;
        }
        boolean flag3 = canvas.getClipBounds(rect);
        if (flag3) {
            canvas.save();
            com.google.android.material.progressindicator.DrawingDelegate drawingDelegate2 = this.drawingDelegate;
            android.graphics.Rect rect3 = this.getBounds();
            float value = this.getGrowFraction();
            drawingDelegate2.validateSpecAndAdjustCanvas(canvas, rect3, value);
            com.google.android.material.progressindicator.DrawingDelegate drawingDelegate3 = this.drawingDelegate;
            android.graphics.Paint paint2 = this.paint;
            drawingDelegate3.fillTrack(canvas, paint2);
            com.google.android.material.progressindicator.BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
            int[] array = baseProgressIndicatorSpec.indicatorColors;
            int value2 = array[0];
            int value3 = this.getAlpha();
            int value4 = com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(value2, value3);
            com.google.android.material.progressindicator.DrawingDelegate drawingDelegate4 = this.drawingDelegate;
            android.graphics.Paint paint3 = this.paint;
            float value5 = this.getIndicatorFraction();
            drawingDelegate4.fillIndicator(canvas, paint3, 0.0f, value5, value4);
            canvas.restore();
            return;
        }
    }

    public int getAlpha() {
        return super.getAlpha();
    }

    public com.google.android.material.progressindicator.DrawingDelegate getDrawingDelegate() {
        return this.drawingDelegate;
    }

    public int getIntrinsicHeight() {
        com.google.android.material.progressindicator.DrawingDelegate drawingDelegate2 = this.drawingDelegate;
        return drawingDelegate2.getPreferredHeight();
    }

    public int getIntrinsicWidth() {
        com.google.android.material.progressindicator.DrawingDelegate drawingDelegate2 = this.drawingDelegate;
        return drawingDelegate2.getPreferredWidth();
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

    public void jumpToCurrentState() {
        androidx.dynamicanimation.animation.SpringAnimation springAnimation2 = this.springAnimation;
        springAnimation2.skipToEnd();
        int value = this.getLevel();
        float value2 = (float) value;
        float value3 = (value2 / 10000.0f);
        this.setIndicatorFraction(value3);
    }

    public boolean onLevelChange(int value) {
        boolean flag = this.skipAnimationOnLevelChange;
        if (!flag) {
            androidx.dynamicanimation.animation.SpringAnimation springAnimation2 = this.springAnimation;
            float value2 = this.getIndicatorFraction();
            float value3 = (value2 * 10000.0f);
            ((androidx.dynamicanimation.animation.DynamicAnimation) springAnimation2).setStartValue(value3);
            androidx.dynamicanimation.animation.SpringAnimation springAnimation3 = this.springAnimation;
            float value4 = (float) value;
            springAnimation3.animateToFinalPosition(value4);
            return true;
        }
        androidx.dynamicanimation.animation.SpringAnimation springAnimation4 = this.springAnimation;
        springAnimation4.skipToEnd();
        float value5 = (float) value;
        float value6 = (value5 / 10000.0f);
        this.setIndicatorFraction(value6);
        return true;
    }

    public void registerAnimationCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback animationCallback) {
        super.registerAnimationCallback(animationCallback);
    }

    public void removeSpringAnimationEndListener(androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener onAnimationEndListener) {
        androidx.dynamicanimation.animation.SpringAnimation springAnimation2 = this.springAnimation;
        ((androidx.dynamicanimation.animation.DynamicAnimation) springAnimation2).removeEndListener(onAnimationEndListener);
    }

    public void setAlpha(int value) {
        super.setAlpha(value);
    }

    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    public void setDrawingDelegate(com.google.android.material.progressindicator.DrawingDelegate drawingDelegate) {
        this.drawingDelegate = drawingDelegate;
        drawingDelegate.registerDrawable((com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) this);
    }

    public void setLevelByFraction(float value) {
        float value2 = (value * 10000.0f);
        int value3 = (int) value2;
        this.setLevel(value3);
    }

    public boolean setVisible(boolean flag, boolean flag2) {
        return super.setVisible(flag, flag2);
    }

    public boolean setVisible(boolean flag, boolean flag2, boolean flag3) {
        return super.setVisible(flag, flag2, flag3);
    }

    public boolean setVisibleInternal(boolean flag, boolean flag2, boolean flag3) {
        boolean flag4 = super.setVisibleInternal(flag, flag2, flag3);
        com.google.android.material.progressindicator.AnimatorDurationScaleProvider animatorDurationScaleProvider2 = this.animatorDurationScaleProvider;
        android.content.Context context2 = this.context;
        android.content.ContentResolver contentResolver = context2.getContentResolver();
        float value = animatorDurationScaleProvider2.getSystemAnimatorDurationScale(contentResolver);
        int value2 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
        if (value2 != 0) {
            this.skipAnimationOnLevelChange = false;
            androidx.dynamicanimation.animation.SpringForce springForce2 = this.springForce;
            float value3 = (50.0f / value);
            springForce2.setStiffness(value3);
            return flag4;
        }
        this.skipAnimationOnLevelChange = true;
        return flag4;
    }

    public void start() {
        super.start();
    }

    public void stop() {
        super.stop();
    }

    public boolean unregisterAnimationCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback animationCallback) {
        return super.unregisterAnimationCallback(animationCallback);
    }
}
