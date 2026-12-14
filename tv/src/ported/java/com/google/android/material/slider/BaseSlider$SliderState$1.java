package com.google.android.material.slider;

/** BaseSlider.java */
class BaseSlider$SliderState$1 implements android.os.Parcelable.Creator {
    public BaseSlider$SliderState$1() {}

    public com.google.android.material.slider.BaseSlider$SliderState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.slider.BaseSlider$SliderState(parcel, (com.google.android.material.slider.BaseSlider$1) null);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.slider.BaseSlider$SliderState sliderState = this.createFromParcelTyped(parcel);
        return sliderState;
    }

    public com.google.android.material.slider.BaseSlider$SliderState[] newArrayTyped(int value) {
        return new com.google.android.material.slider.BaseSlider$SliderState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.slider.BaseSlider$SliderState[] array = this.newArrayTyped(value);
        return array;
    }
}
