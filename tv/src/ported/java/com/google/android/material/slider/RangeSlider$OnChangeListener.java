package com.google.android.material.slider;

/** RangeSlider.java */
public interface RangeSlider$OnChangeListener extends com.google.android.material.slider.BaseOnChangeListener {
    void onValueChange(com.google.android.material.slider.RangeSlider rangeSlider, float value, boolean flag);

    default void onValueChange(Object object, float value, boolean flag) {
        com.google.android.material.slider.RangeSlider rangeSlider = (com.google.android.material.slider.RangeSlider) object;
        this.onValueChange(rangeSlider, value, flag);
    }
}
