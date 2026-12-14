package com.google.android.material.slider;

/** Slider.java */
public interface Slider$OnChangeListener extends com.google.android.material.slider.BaseOnChangeListener {
    void onValueChange(com.google.android.material.slider.Slider slider, float value, boolean flag);

    default void onValueChange(Object object, float value, boolean flag) {
        com.google.android.material.slider.Slider slider = (com.google.android.material.slider.Slider) object;
        this.onValueChange(slider, value, flag);
    }
}
