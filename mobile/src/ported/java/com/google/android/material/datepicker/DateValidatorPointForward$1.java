package com.google.android.material.datepicker;

/** DateValidatorPointForward.java */
class DateValidatorPointForward$1 implements android.os.Parcelable.Creator {
    public DateValidatorPointForward$1() {}

    public com.google.android.material.datepicker.DateValidatorPointForward createFromParcelTyped(android.os.Parcel parcel) {
        long value = parcel.readLong();
        return new com.google.android.material.datepicker.DateValidatorPointForward(value, (com.google.android.material.datepicker.DateValidatorPointForward$1) null);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.datepicker.DateValidatorPointForward dateValidatorPointForward = this.createFromParcelTyped(parcel);
        return dateValidatorPointForward;
    }

    public com.google.android.material.datepicker.DateValidatorPointForward[] newArrayTyped(int value) {
        return new com.google.android.material.datepicker.DateValidatorPointForward[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.datepicker.DateValidatorPointForward[] array = this.newArrayTyped(value);
        return array;
    }
}
