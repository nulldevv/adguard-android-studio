package com.google.android.material.datepicker;

/** CalendarConstraints.java */
class CalendarConstraints$1 implements android.os.Parcelable.Creator {
    public CalendarConstraints$1() {}

    public com.google.android.material.datepicker.CalendarConstraints createFromParcelTyped(android.os.Parcel parcel) {
        Class type = com.google.android.material.datepicker.Month.class;
        ClassLoader classLoader = type.getClassLoader();
        android.os.Parcelable parcelable = parcel.readParcelable(classLoader);
        com.google.android.material.datepicker.Month month = (com.google.android.material.datepicker.Month) parcelable;
        ClassLoader classLoader2 = type.getClassLoader();
        android.os.Parcelable parcelable2 = parcel.readParcelable(classLoader2);
        com.google.android.material.datepicker.Month month2 = (com.google.android.material.datepicker.Month) parcelable2;
        ClassLoader classLoader3 = type.getClassLoader();
        android.os.Parcelable parcelable3 = parcel.readParcelable(classLoader3);
        com.google.android.material.datepicker.Month month3 = (com.google.android.material.datepicker.Month) parcelable3;
        Class type2 = com.google.android.material.datepicker.CalendarConstraints$DateValidator.class;
        ClassLoader classLoader4 = type2.getClassLoader();
        android.os.Parcelable parcelable4 = parcel.readParcelable(classLoader4);
        com.google.android.material.datepicker.CalendarConstraints$DateValidator dateValidator = (com.google.android.material.datepicker.CalendarConstraints$DateValidator) parcelable4;
        int value = parcel.readInt();
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints = new com.google.android.material.datepicker.CalendarConstraints(month, month2, dateValidator, month3, value, (com.google.android.material.datepicker.CalendarConstraints$1) null);
        return calendarConstraints;
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints = this.createFromParcelTyped(parcel);
        return calendarConstraints;
    }

    public com.google.android.material.datepicker.CalendarConstraints[] newArrayTyped(int value) {
        return new com.google.android.material.datepicker.CalendarConstraints[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.datepicker.CalendarConstraints[] array = this.newArrayTyped(value);
        return array;
    }
}
