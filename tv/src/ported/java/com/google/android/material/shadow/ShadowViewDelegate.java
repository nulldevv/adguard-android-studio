package com.google.android.material.shadow;

/** ShadowViewDelegate.java */
public interface ShadowViewDelegate {
    float getRadius();

    boolean isCompatPaddingEnabled();

    void setBackgroundDrawable(android.graphics.drawable.Drawable drawable);

    void setShadowPadding(int value, int value2, int value3, int value4);
}
