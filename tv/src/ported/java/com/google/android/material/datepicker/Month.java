package com.google.android.material.datepicker;

/** Month.java */
final class Month implements Comparable, android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    final int daysInMonth;
    final int daysInWeek;
    private final java.util.Calendar firstOfMonth;
    private String longName;
    final int month;
    final long timeInMillis;
    final int year;

    static {
        com.google.android.material.datepicker.Month$1 item = new com.google.android.material.datepicker.Month$1();
        CREATOR = item;
    }

    private Month(java.util.Calendar calendar) {
        calendar.set(5, 1);
        java.util.Calendar calendar2 = com.google.android.material.datepicker.UtcDates.getDayCopy(calendar);
        this.firstOfMonth = calendar2;
        int value = calendar2.get(2);
        this.month = value;
        int value2 = calendar2.get(1);
        this.year = value2;
        int value3 = calendar2.getMaximum(7);
        this.daysInWeek = value3;
        int value4 = calendar2.getActualMaximum(5);
        this.daysInMonth = value4;
        long value5 = calendar2.getTimeInMillis();
        this.timeInMillis = value5;
    }

    public static com.google.android.material.datepicker.Month create(int value, int value2) {
        java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        calendar.set(1, value);
        calendar.set(2, value2);
        return new com.google.android.material.datepicker.Month(calendar);
    }

    public static com.google.android.material.datepicker.Month create(long value) {
        java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        calendar.setTimeInMillis(value);
        return new com.google.android.material.datepicker.Month(calendar);
    }

    public static com.google.android.material.datepicker.Month current() {
        java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getTodayCalendar();
        return new com.google.android.material.datepicker.Month(calendar);
    }

    public int compareTo(com.google.android.material.datepicker.Month month) {
        java.util.Calendar calendar = this.firstOfMonth;
        java.util.Calendar calendar2 = month.firstOfMonth;
        return calendar.compareTo(calendar2);
    }

    public int compareTo(Object object) {
        com.google.android.material.datepicker.Month month = (com.google.android.material.datepicker.Month) object;
        return this.compareTo(month);
    }

    public int daysFromStartOfWeekToFirstOfMonth(int value) {
        java.util.Calendar calendar = this.firstOfMonth;
        int value2 = calendar.get(7);
        if (value <= 0) {
            java.util.Calendar calendar2 = this.firstOfMonth;
            int value3 = calendar2.getFirstDayOfWeek();
            int value4 = (value2 - value3);
            if (value4 >= 0) {
                return value4;
            }
            int value5 = this.daysInWeek;
            return (value4 + value5);
        }
        int value6 = (value2 - value);
        if (value6 >= 0) {
            return value6;
        }
        int value7 = this.daysInWeek;
        return (value6 + value7);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.google.android.material.datepicker.Month;
            if (flag) {
                com.google.android.material.datepicker.Month month = (com.google.android.material.datepicker.Month) object;
                int value = this.month;
                int value2 = month.month;
                if (value != value2) {
                    return false;
                }
                int value3 = this.year;
                int value4 = month.year;
                if (value3 != value4) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public long getDay(int value) {
        java.util.Calendar calendar = this.firstOfMonth;
        java.util.Calendar calendar2 = com.google.android.material.datepicker.UtcDates.getDayCopy(calendar);
        calendar2.set(5, value);
        return calendar2.getTimeInMillis();
    }

    public int getDayOfMonth(long value) {
        java.util.Calendar calendar = this.firstOfMonth;
        java.util.Calendar calendar2 = com.google.android.material.datepicker.UtcDates.getDayCopy(calendar);
        calendar2.setTimeInMillis(value);
        return calendar2.get(5);
    }

    public String getLongName() {
        String text = this.longName;
        if (text != null) {
            return this.longName;
        }
        java.util.Calendar calendar = this.firstOfMonth;
        long value = calendar.getTimeInMillis();
        String text2 = com.google.android.material.datepicker.DateStrings.getYearMonth(value);
        this.longName = text2;
        return this.longName;
    }

    public long getStableId() {
        java.util.Calendar calendar = this.firstOfMonth;
        return calendar.getTimeInMillis();
    }

    public int hashCode() {
        int value = this.month;
        Integer integer = Integer.valueOf(value);
        int value2 = this.year;
        Integer integer2 = Integer.valueOf(value2);
        Object[] array = new Object[] {integer, integer2};
        return java.util.Arrays.hashCode(array);
    }

    public com.google.android.material.datepicker.Month monthsLater(int value) {
        java.util.Calendar calendar = this.firstOfMonth;
        java.util.Calendar calendar2 = com.google.android.material.datepicker.UtcDates.getDayCopy(calendar);
        calendar2.add(2, value);
        return new com.google.android.material.datepicker.Month(calendar2);
    }

    public int monthsUntil(com.google.android.material.datepicker.Month month) {
        java.util.Calendar calendar = this.firstOfMonth;
        boolean flag = calendar instanceof java.util.GregorianCalendar;
        if (!flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Only Gregorian calendars are supported.");
            throw illegalArgumentException;
        }
        int value = month.year;
        int value2 = this.year;
        int value3 = (value - value2);
        int value4 = (value3 * 12);
        int value5 = month.month;
        int value6 = this.month;
        int value7 = (value5 - value6);
        return (value4 + value7);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        int value2 = this.year;
        parcel.writeInt(value2);
        int value3 = this.month;
        parcel.writeInt(value3);
    }
}
