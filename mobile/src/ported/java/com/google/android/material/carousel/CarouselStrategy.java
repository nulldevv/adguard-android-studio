package com.google.android.material.carousel;

/** CarouselStrategy.java */
public abstract class CarouselStrategy {
    public CarouselStrategy() {}

    public static float getChildMaskPercentage(float value, float value2, float value3) {
        float value4 = (value - value3);
        float value5 = (value2 - value3);
        float value6 = (value4 / value5);
        return (1.0f - value6);
    }

    public abstract com.google.android.material.carousel.KeylineState onFirstChildMeasuredWithMargins(com.google.android.material.carousel.Carousel carousel, android.view.View view);
}
