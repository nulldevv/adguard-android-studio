package com.google.android.material.transition.platform;

/** ScaleProvider.java */
public final class ScaleProvider implements com.google.android.material.transition.platform.VisibilityAnimatorProvider {
    private boolean growing;
    private float incomingEndScale;
    private float incomingStartScale;
    private float outgoingEndScale;
    private float outgoingStartScale;
    private boolean scaleOnDisappear;

    public ScaleProvider() {
        this(true);
    }

    public ScaleProvider(boolean flag) {
        this.outgoingStartScale = 1.0f;
        this.outgoingEndScale = 1.100000023841858f;
        this.incomingStartScale = 0.800000011920929f;
        this.incomingEndScale = 1.0f;
        this.scaleOnDisappear = true;
        this.growing = flag;
    }

    private static android.animation.Animator createScaleAnimator(android.view.View view, float value, float value2) {
        float value3 = view.getScaleX();
        float value4 = view.getScaleY();
        android.util.Property property = android.view.View.SCALE_X;
        float value5 = (value3 * value);
        float value6 = (value3 * value2);
        float[] array = new float[2];
        array[0] = value5;
        array[1] = value6;
        android.animation.PropertyValuesHolder propertyValuesHolder = android.animation.PropertyValuesHolder.ofFloat(property, array);
        android.util.Property property2 = android.view.View.SCALE_Y;
        float value7 = (value * value4);
        float value8 = (value2 * value4);
        float[] array2 = new float[2];
        array2[0] = value7;
        array2[1] = value8;
        android.animation.PropertyValuesHolder propertyValuesHolder2 = android.animation.PropertyValuesHolder.ofFloat(property2, array2);
        android.animation.PropertyValuesHolder[] array3 = new android.animation.PropertyValuesHolder[] {propertyValuesHolder, propertyValuesHolder2};
        android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofPropertyValuesHolder((Object) view, array3);
        com.google.android.material.transition.platform.ScaleProvider$1 item = new com.google.android.material.transition.platform.ScaleProvider$1(view, value3, value4);
        ((android.animation.Animator) objectAnimator).addListener((android.animation.Animator.AnimatorListener) item);
        return objectAnimator;
    }

    public android.animation.Animator createAppear(android.view.ViewGroup viewGroup, android.view.View view) {
        boolean flag = this.growing;
        if (!flag) {
            float value = this.outgoingEndScale;
            float value2 = this.outgoingStartScale;
            return com.google.android.material.transition.platform.ScaleProvider.createScaleAnimator(view, value, value2);
        }
        float value3 = this.incomingStartScale;
        float value4 = this.incomingEndScale;
        return com.google.android.material.transition.platform.ScaleProvider.createScaleAnimator(view, value3, value4);
    }

    public android.animation.Animator createDisappear(android.view.ViewGroup viewGroup, android.view.View view) {
        boolean flag = this.scaleOnDisappear;
        if (flag) {
            boolean flag2 = this.growing;
            if (!flag2) {
                float value = this.incomingEndScale;
                float value2 = this.incomingStartScale;
                return com.google.android.material.transition.platform.ScaleProvider.createScaleAnimator(view, value, value2);
            }
            float value3 = this.outgoingStartScale;
            float value4 = this.outgoingEndScale;
            return com.google.android.material.transition.platform.ScaleProvider.createScaleAnimator(view, value3, value4);
        }
        return null;
    }

    public float getIncomingEndScale() {
        return this.incomingEndScale;
    }

    public float getIncomingStartScale() {
        return this.incomingStartScale;
    }

    public float getOutgoingEndScale() {
        return this.outgoingEndScale;
    }

    public float getOutgoingStartScale() {
        return this.outgoingStartScale;
    }

    public boolean isGrowing() {
        return this.growing;
    }

    public boolean isScaleOnDisappear() {
        return this.scaleOnDisappear;
    }

    public void setGrowing(boolean flag) {
        this.growing = flag;
    }

    public void setIncomingEndScale(float value) {
        this.incomingEndScale = value;
    }

    public void setIncomingStartScale(float value) {
        this.incomingStartScale = value;
    }

    public void setOutgoingEndScale(float value) {
        this.outgoingEndScale = value;
    }

    public void setOutgoingStartScale(float value) {
        this.outgoingStartScale = value;
    }

    public void setScaleOnDisappear(boolean flag) {
        this.scaleOnDisappear = flag;
    }
}
