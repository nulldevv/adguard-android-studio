package com.google.android.material.slider;

/** Slider.java */
public interface Slider$OnSliderTouchListener extends com.google.android.material.slider.BaseOnSliderTouchListener {
    void onStartTrackingTouch(com.google.android.material.slider.Slider slider);

    default void onStartTrackingTouch(Object object) {
        com.google.android.material.slider.Slider slider = (com.google.android.material.slider.Slider) object;
        this.onStartTrackingTouch(slider);
    }

    void onStopTrackingTouch(com.google.android.material.slider.Slider slider);

    default void onStopTrackingTouch(Object object) {
        com.google.android.material.slider.Slider slider = (com.google.android.material.slider.Slider) object;
        this.onStopTrackingTouch(slider);
    }
}
