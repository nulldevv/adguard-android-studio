package com.google.android.material.timepicker;

/** TimeModel.java */
class TimeModel$1 implements android.os.Parcelable.Creator {
    public TimeModel$1() {}

    public com.google.android.material.timepicker.TimeModel createFromParcelTyped(android.os.Parcel parcel) {
        return new com.google.android.material.timepicker.TimeModel(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.timepicker.TimeModel timeModel = this.createFromParcelTyped(parcel);
        return timeModel;
    }

    public com.google.android.material.timepicker.TimeModel[] newArrayTyped(int value) {
        return new com.google.android.material.timepicker.TimeModel[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.timepicker.TimeModel[] array = this.newArrayTyped(value);
        return array;
    }
}
