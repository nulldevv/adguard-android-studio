package com.google.android.material.datepicker;

/** DateValidatorPointBackward.java */
class DateValidatorPointBackward$1 implements android.os.Parcelable.Creator {
    public DateValidatorPointBackward$1() {}

    public com.google.android.material.datepicker.DateValidatorPointBackward createFromParcelTyped(android.os.Parcel parcel) {
        long value = parcel.readLong();
        return new com.google.android.material.datepicker.DateValidatorPointBackward(value, (com.google.android.material.datepicker.DateValidatorPointBackward$1) null);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.datepicker.DateValidatorPointBackward dateValidatorPointBackward = this.createFromParcelTyped(parcel);
        return dateValidatorPointBackward;
    }

    public com.google.android.material.datepicker.DateValidatorPointBackward[] newArrayTyped(int value) {
        return new com.google.android.material.datepicker.DateValidatorPointBackward[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.datepicker.DateValidatorPointBackward[] array = this.newArrayTyped(value);
        return array;
    }
}
