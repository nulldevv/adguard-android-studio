package com.google.android.material.datepicker;

/** RangeDateSelector.java */
class RangeDateSelector$3 implements android.os.Parcelable.Creator {
    public RangeDateSelector$3() {}

    public com.google.android.material.datepicker.RangeDateSelector createFromParcelTyped(android.os.Parcel parcel) {
        com.google.android.material.datepicker.RangeDateSelector rangeDateSelector = new com.google.android.material.datepicker.RangeDateSelector();
        Class type = Long.class;
        ClassLoader classLoader = type.getClassLoader();
        Object object = parcel.readValue(classLoader);
        Long item = (Long) object;
        com.google.android.material.datepicker.RangeDateSelector.access$302(rangeDateSelector, item);
        ClassLoader classLoader2 = type.getClassLoader();
        Object object2 = parcel.readValue(classLoader2);
        Long item2 = (Long) object2;
        com.google.android.material.datepicker.RangeDateSelector.access$402(rangeDateSelector, item2);
        return rangeDateSelector;
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.datepicker.RangeDateSelector rangeDateSelector = this.createFromParcelTyped(parcel);
        return rangeDateSelector;
    }

    public com.google.android.material.datepicker.RangeDateSelector[] newArrayTyped(int value) {
        return new com.google.android.material.datepicker.RangeDateSelector[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.datepicker.RangeDateSelector[] array = this.newArrayTyped(value);
        return array;
    }
}
