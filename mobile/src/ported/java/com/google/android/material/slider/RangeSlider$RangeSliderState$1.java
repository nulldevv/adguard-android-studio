package com.google.android.material.slider;

/** RangeSlider.java */
class RangeSlider$RangeSliderState$1 implements android.os.Parcelable.Creator {
    public RangeSlider$RangeSliderState$1() {}

    public com.google.android.material.slider.RangeSlider$RangeSliderState createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.slider.RangeSlider$RangeSliderState(parcel, (com.google.android.material.slider.RangeSlider$1) null);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.slider.RangeSlider$RangeSliderState rangeSliderState = this.createFromParcelTyped(parcel);
        return rangeSliderState;
    }

    public com.google.android.material.slider.RangeSlider$RangeSliderState[] newArrayTyped(int value) {
        return new com.google.android.material.slider.RangeSlider$RangeSliderState[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.slider.RangeSlider$RangeSliderState[] array = this.newArrayTyped(value);
        return array;
    }
}
