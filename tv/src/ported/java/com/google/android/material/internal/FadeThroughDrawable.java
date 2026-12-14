package com.google.android.material.internal;

/** FadeThroughDrawable.java */
public class FadeThroughDrawable extends android.graphics.drawable.Drawable {
    private final float[] alphas;
    private final android.graphics.drawable.Drawable fadeInDrawable;
    private final android.graphics.drawable.Drawable fadeOutDrawable;
    private float progress;

    public FadeThroughDrawable(android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2) {
        super();
        android.graphics.drawable.Drawable.ConstantState constantState = drawable.getConstantState();
        android.graphics.drawable.Drawable drawable3 = constantState.newDrawable();
        android.graphics.drawable.Drawable drawable4 = drawable3.mutate();
        this.fadeOutDrawable = drawable4;
        android.graphics.drawable.Drawable.ConstantState constantState2 = drawable2.getConstantState();
        android.graphics.drawable.Drawable drawable5 = constantState2.newDrawable();
        android.graphics.drawable.Drawable drawable6 = drawable5.mutate();
        this.fadeInDrawable = drawable6;
        drawable6.setAlpha(0);
        float[] array = new float[2];
        this.alphas = array;
    }

    public void draw(android.graphics.Canvas canvas) {
        android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
        drawable.draw(canvas);
        android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
        drawable2.draw(canvas);
    }

    public int getIntrinsicHeight() {
        android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
        int value = drawable.getIntrinsicHeight();
        android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
        int value2 = drawable2.getIntrinsicHeight();
        return Math.max(value, value2);
    }

    public int getIntrinsicWidth() {
        android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
        int value = drawable.getIntrinsicWidth();
        android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
        int value2 = drawable2.getIntrinsicWidth();
        return Math.max(value, value2);
    }

    public int getMinimumHeight() {
        android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
        int value = drawable.getMinimumHeight();
        android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
        int value2 = drawable2.getMinimumHeight();
        return Math.max(value, value2);
    }

    public int getMinimumWidth() {
        android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
        int value = drawable.getMinimumWidth();
        android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
        int value2 = drawable2.getMinimumWidth();
        return Math.max(value, value2);
    }

    public int getOpacity() {
        return -3;
    }

    public boolean isStateful() {
        android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
        boolean flag = drawable.isStateful();
        if (flag) {
            return true;
        }
        android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
        boolean flag2 = drawable2.isStateful();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public void setAlpha(int value) {
        float value2 = this.progress;
        int value3 = (value2 == 0.5f ? 0 : value2 < 0.5f ? -1 : 1);
        if (value3 > 0) {
            android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
            drawable.setAlpha(0);
            android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
            drawable2.setAlpha(value);
            this.invalidateSelf();
            return;
        }
        android.graphics.drawable.Drawable drawable3 = this.fadeOutDrawable;
        drawable3.setAlpha(value);
        android.graphics.drawable.Drawable drawable4 = this.fadeInDrawable;
        drawable4.setAlpha(0);
        this.invalidateSelf();
    }

    public void setBounds(int value, int value2, int value3, int value4) {
        super.setBounds(value, value2, value3, value4);
        android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
        drawable.setBounds(value, value2, value3, value4);
        android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
        drawable2.setBounds(value, value2, value3, value4);
    }

    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
        drawable.setColorFilter(colorFilter);
        android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
        drawable2.setColorFilter(colorFilter);
        this.invalidateSelf();
    }

    public void setProgress(float value) {
        float value2 = this.progress;
        int value3 = (value2 == value ? 0 : value2 > value ? 1 : -1);
        if (value3 == 0) {
            return;
        }
        this.progress = value;
        float[] array = this.alphas;
        com.google.android.material.internal.FadeThroughUtils.calculateFadeOutAndInAlphas(value, array);
        android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
        float[] array2 = this.alphas;
        float value4 = array2[0];
        float value5 = (value4 * 255.0f);
        int value6 = (int) value5;
        drawable.setAlpha(value6);
        android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
        float[] array3 = this.alphas;
        float value7 = array3[1];
        float value8 = (value7 * 255.0f);
        int value9 = (int) value8;
        drawable2.setAlpha(value9);
        this.invalidateSelf();
    }

    public boolean setState(int[] array) {
        android.graphics.drawable.Drawable drawable = this.fadeOutDrawable;
        boolean flag = drawable.setState(array);
        android.graphics.drawable.Drawable drawable2 = this.fadeInDrawable;
        boolean flag2 = drawable2.setState(array);
        if (flag) {
            return true;
        }
        if (!flag2) {
            return false;
        }
        return true;
    }
}
