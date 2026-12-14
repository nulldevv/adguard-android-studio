package com.google.android.material.datepicker;

/** Month.java */
class Month$1 implements android.os.Parcelable.Creator {
    public Month$1() {}

    public com.google.android.material.datepicker.Month createFromParcelTyped(android.os.Parcel parcel) {
        int value = parcel.readInt();
        int value2 = parcel.readInt();
        return com.google.android.material.datepicker.Month.create(value, value2);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.datepicker.Month month = this.createFromParcelTyped(parcel);
        return month;
    }

    public com.google.android.material.datepicker.Month[] newArrayTyped(int value) {
        return new com.google.android.material.datepicker.Month[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.datepicker.Month[] array = this.newArrayTyped(value);
        return array;
    }
}
