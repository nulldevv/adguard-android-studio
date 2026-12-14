package com.google.android.material.slider;

/** BaseSlider.java */
class BaseSlider$SliderState extends android.view.View.BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    boolean hasFocus;
    float stepSize;
    float valueFrom;
    float valueTo;
    java.util.ArrayList values;

    static {
        com.google.android.material.slider.BaseSlider$SliderState$1 item = new com.google.android.material.slider.BaseSlider$SliderState$1();
        CREATOR = item;
    }

    private BaseSlider$SliderState(android.os.Parcel parcel) {
        super(parcel);
        float value = parcel.readFloat();
        this.valueFrom = value;
        float value2 = parcel.readFloat();
        this.valueTo = value2;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.values = arrayList;
        Class type = Float.class;
        ClassLoader classLoader = type.getClassLoader();
        parcel.readList((java.util.List) arrayList, classLoader);
        float value3 = parcel.readFloat();
        this.stepSize = value3;
        boolean[] array = parcel.createBooleanArray();
        boolean flag = array[0];
        this.hasFocus = flag;
    }

    public BaseSlider$SliderState(android.os.Parcel parcel, com.google.android.material.slider.BaseSlider$1 item) {
        this(parcel);
    }

    public BaseSlider$SliderState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        float value2 = this.valueFrom;
        parcel.writeFloat(value2);
        float value3 = this.valueTo;
        parcel.writeFloat(value3);
        java.util.ArrayList arrayList = this.values;
        parcel.writeList((java.util.List) arrayList);
        float value4 = this.stepSize;
        parcel.writeFloat(value4);
        boolean flag = this.hasFocus;
        boolean[] array = new boolean[1];
        array[0] = flag;
        parcel.writeBooleanArray(array);
    }
}
