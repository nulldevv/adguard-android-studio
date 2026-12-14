package com.google.android.material.datepicker;

/** DateValidatorPointForward.java */
public class DateValidatorPointForward implements com.google.android.material.datepicker.CalendarConstraints$DateValidator {
    public static final android.os.Parcelable.Creator CREATOR;
    private final long point;

    static {
        com.google.android.material.datepicker.DateValidatorPointForward$1 item = new com.google.android.material.datepicker.DateValidatorPointForward$1();
        CREATOR = item;
    }

    private DateValidatorPointForward(long value) {
        this.point = value;
    }

    public DateValidatorPointForward(long value, com.google.android.material.datepicker.DateValidatorPointForward$1 item) {
        this(value);
    }

    public static com.google.android.material.datepicker.DateValidatorPointForward from(long value) {
        return new com.google.android.material.datepicker.DateValidatorPointForward(value);
    }

    public static com.google.android.material.datepicker.DateValidatorPointForward now() {
        java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getTodayCalendar();
        long value = calendar.getTimeInMillis();
        return com.google.android.material.datepicker.DateValidatorPointForward.from(value);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.google.android.material.datepicker.DateValidatorPointForward;
            if (flag) {
                com.google.android.material.datepicker.DateValidatorPointForward dateValidatorPointForward = (com.google.android.material.datepicker.DateValidatorPointForward) object;
                long value = this.point;
                long value2 = dateValidatorPointForward.point;
                int value3 = Long.compare(value, value2);
                if (value3 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long value = this.point;
        Long item = Long.valueOf(value);
        Object[] array = new Object[] {item};
        return java.util.Arrays.hashCode(array);
    }

    public boolean isValid(long value) {
        long value2 = this.point;
        int value3 = Long.compare(value, value2);
        if (value3 < 0) {
            return false;
        }
        return true;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        long value2 = this.point;
        parcel.writeLong(value2);
    }
}
