package com.google.android.material.datepicker;

/** SingleDateSelector.java */
class SingleDateSelector$2 implements android.os.Parcelable.Creator {
    public SingleDateSelector$2() {}

    public com.google.android.material.datepicker.SingleDateSelector createFromParcelTyped(android.os.Parcel parcel) {
        com.google.android.material.datepicker.SingleDateSelector singleDateSelector = new com.google.android.material.datepicker.SingleDateSelector();
        Class type = Long.class;
        ClassLoader classLoader = type.getClassLoader();
        Object object = parcel.readValue(classLoader);
        Long item = (Long) object;
        com.google.android.material.datepicker.SingleDateSelector.access$202(singleDateSelector, item);
        return singleDateSelector;
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.datepicker.SingleDateSelector singleDateSelector = this.createFromParcelTyped(parcel);
        return singleDateSelector;
    }

    public com.google.android.material.datepicker.SingleDateSelector[] newArrayTyped(int value) {
        return new com.google.android.material.datepicker.SingleDateSelector[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.datepicker.SingleDateSelector[] array = this.newArrayTyped(value);
        return array;
    }
}
