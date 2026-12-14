package com.google.android.material.datepicker;

/** CompositeDateValidator.java */
class CompositeDateValidator$3 implements android.os.Parcelable.Creator {
    public CompositeDateValidator$3() {}

    public com.google.android.material.datepicker.CompositeDateValidator createFromParcelTyped(android.os.Parcel parcel) {
        Class type = com.google.android.material.datepicker.CalendarConstraints$DateValidator.class;
        ClassLoader classLoader = type.getClassLoader();
        java.util.ArrayList arrayList = parcel.readArrayList(classLoader);
        int value = parcel.readInt();
        if (value != 2) {
            if (value != 1) {
                com.google.android.material.datepicker.CompositeDateValidator$Operator operator = com.google.android.material.datepicker.CompositeDateValidator.access$000();
                Object object = androidx.core.util.Preconditions.checkNotNull((Object) arrayList);
                java.util.List list = (java.util.List) object;
                return new com.google.android.material.datepicker.CompositeDateValidator(list, operator, (com.google.android.material.datepicker.CompositeDateValidator$1) null);
            }
            com.google.android.material.datepicker.CompositeDateValidator$Operator operator2 = com.google.android.material.datepicker.CompositeDateValidator.access$100();
            Object object2 = androidx.core.util.Preconditions.checkNotNull((Object) arrayList);
            java.util.List list2 = (java.util.List) object2;
            return new com.google.android.material.datepicker.CompositeDateValidator(list2, operator2, (com.google.android.material.datepicker.CompositeDateValidator$1) null);
        }
        com.google.android.material.datepicker.CompositeDateValidator$Operator operator3 = com.google.android.material.datepicker.CompositeDateValidator.access$000();
        Object object3 = androidx.core.util.Preconditions.checkNotNull((Object) arrayList);
        java.util.List list3 = (java.util.List) object3;
        return new com.google.android.material.datepicker.CompositeDateValidator(list3, operator3, (com.google.android.material.datepicker.CompositeDateValidator$1) null);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.google.android.material.datepicker.CompositeDateValidator compositeDateValidator = this.createFromParcelTyped(parcel);
        return compositeDateValidator;
    }

    public com.google.android.material.datepicker.CompositeDateValidator[] newArrayTyped(int value) {
        return new com.google.android.material.datepicker.CompositeDateValidator[value];
    }

    public Object[] newArray(int value) {
        com.google.android.material.datepicker.CompositeDateValidator[] array = this.newArrayTyped(value);
        return array;
    }
}
