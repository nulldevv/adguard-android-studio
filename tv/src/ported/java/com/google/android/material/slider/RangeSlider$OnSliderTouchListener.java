package com.google.android.material.slider;

/** RangeSlider.java */
public interface RangeSlider$OnSliderTouchListener extends com.google.android.material.slider.BaseOnSliderTouchListener {
    void onStartTrackingTouch(com.google.android.material.slider.RangeSlider rangeSlider);

    default void onStartTrackingTouch(Object object) {
        com.google.android.material.slider.RangeSlider rangeSlider = (com.google.android.material.slider.RangeSlider) object;
        this.onStartTrackingTouch(rangeSlider);
    }

    void onStopTrackingTouch(com.google.android.material.slider.RangeSlider rangeSlider);

    default void onStopTrackingTouch(Object object) {
        com.google.android.material.slider.RangeSlider rangeSlider = (com.google.android.material.slider.RangeSlider) object;
        this.onStopTrackingTouch(rangeSlider);
    }
}
