package com.google.android.material.carousel;

/** Maskable.java */
interface Maskable {
    android.graphics.RectF getMaskRectF();

    float getMaskXPercentage();

    void setMaskXPercentage(float value);

    void setOnMaskChangedListener(com.google.android.material.carousel.OnMaskChangedListener onMaskChangedListener);
}
