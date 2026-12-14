package com.google.android.material.datepicker;

/** DateValidatorPointBackward.java */
public class DateValidatorPointBackward implements com.google.android.material.datepicker.CalendarConstraints$DateValidator {
    public static final android.os.Parcelable.Creator CREATOR;
    private final long point;

    static {
        com.google.android.material.datepicker.DateValidatorPointBackward$1 item = new com.google.android.material.datepicker.DateValidatorPointBackward$1();
        CREATOR = item;
    }

    private DateValidatorPointBackward(long value) {
        this.point = value;
    }

    public DateValidatorPointBackward(long value, com.google.android.material.datepicker.DateValidatorPointBackward$1 item) {
        this(value);
    }

    public static com.google.android.material.datepicker.DateValidatorPointBackward before(long value) {
        return new com.google.android.material.datepicker.DateValidatorPointBackward(value);
    }

    public static com.google.android.material.datepicker.DateValidatorPointBackward now() {
        java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getTodayCalendar();
        long value = calendar.getTimeInMillis();
        return com.google.android.material.datepicker.DateValidatorPointBackward.before(value);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.google.android.material.datepicker.DateValidatorPointBackward;
            if (flag) {
                com.google.android.material.datepicker.DateValidatorPointBackward dateValidatorPointBackward = (com.google.android.material.datepicker.DateValidatorPointBackward) object;
                long value = this.point;
                long value2 = dateValidatorPointBackward.point;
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
        if (value3 > 0) {
            return false;
        }
        return true;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        long value2 = this.point;
        parcel.writeLong(value2);
    }
}
