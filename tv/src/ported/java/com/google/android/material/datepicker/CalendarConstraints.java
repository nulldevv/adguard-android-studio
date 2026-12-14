package com.google.android.material.datepicker;

/** CalendarConstraints.java */
public final class CalendarConstraints implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    private final com.google.android.material.datepicker.Month end;
    private final int firstDayOfWeek;
    private final int monthSpan;
    private com.google.android.material.datepicker.Month openAt;
    private final com.google.android.material.datepicker.Month start;
    private final com.google.android.material.datepicker.CalendarConstraints$DateValidator validator;
    private final int yearSpan;

    static {
        com.google.android.material.datepicker.CalendarConstraints$1 item = new com.google.android.material.datepicker.CalendarConstraints$1();
        CREATOR = item;
    }

    private CalendarConstraints(com.google.android.material.datepicker.Month month, com.google.android.material.datepicker.Month month2, com.google.android.material.datepicker.CalendarConstraints$DateValidator dateValidator, com.google.android.material.datepicker.Month month3, int value) {
        java.util.Objects.requireNonNull((Object) month, "start cannot be null");
        java.util.Objects.requireNonNull((Object) month2, "end cannot be null");
        java.util.Objects.requireNonNull((Object) dateValidator, "validator cannot be null");
        this.start = month;
        this.end = month2;
        this.openAt = month3;
        this.firstDayOfWeek = value;
        this.validator = dateValidator;
        if (month3 == null) {
            if (month3 == null) {
                if (value < 0) {
                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException("firstDayOfWeek is not valid");
                    throw illegalArgumentException;
                }
                java.util.Calendar calendar = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
                int value2 = calendar.getMaximum(7);
                if (value > value2) {
                    IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("firstDayOfWeek is not valid");
                    throw illegalArgumentException2;
                }
                int value3 = month.monthsUntil(month2);
                int value4 = (value3 + 1);
                this.monthSpan = value4;
                int value5 = month2.year;
                int value6 = month.year;
                int value7 = (value5 - value6);
                int value8 = (value7 + 1);
                this.yearSpan = value8;
                return;
            }
            int value9 = month3.compareTo(month2);
            if (value9 > 0) {
                IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("current Month cannot be after end Month");
                throw illegalArgumentException3;
            }
            if (value < 0) {
                IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException("firstDayOfWeek is not valid");
                throw illegalArgumentException4;
            }
            java.util.Calendar calendar2 = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
            int value10 = calendar2.getMaximum(7);
            if (value > value10) {
                IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException("firstDayOfWeek is not valid");
                throw illegalArgumentException5;
            }
            int value11 = month.monthsUntil(month2);
            int value12 = (value11 + 1);
            this.monthSpan = value12;
            int value13 = month2.year;
            int value14 = month.year;
            int value15 = (value13 - value14);
            int value16 = (value15 + 1);
            this.yearSpan = value16;
            return;
        }
        int value17 = month.compareTo(month3);
        if (value17 > 0) {
            IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException("start Month cannot be after current Month");
            throw illegalArgumentException6;
        }
        if (month3 == null) {
            if (value < 0) {
                IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException("firstDayOfWeek is not valid");
                throw illegalArgumentException7;
            }
            java.util.Calendar calendar3 = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
            int value18 = calendar3.getMaximum(7);
            if (value > value18) {
                IllegalArgumentException illegalArgumentException8 = new IllegalArgumentException("firstDayOfWeek is not valid");
                throw illegalArgumentException8;
            }
            int value19 = month.monthsUntil(month2);
            int value20 = (value19 + 1);
            this.monthSpan = value20;
            int value21 = month2.year;
            int value22 = month.year;
            int value23 = (value21 - value22);
            int value24 = (value23 + 1);
            this.yearSpan = value24;
            return;
        }
        int value25 = month3.compareTo(month2);
        if (value25 > 0) {
            IllegalArgumentException illegalArgumentException9 = new IllegalArgumentException("current Month cannot be after end Month");
            throw illegalArgumentException9;
        }
        if (value < 0) {
            IllegalArgumentException illegalArgumentException10 = new IllegalArgumentException("firstDayOfWeek is not valid");
            throw illegalArgumentException10;
        }
        java.util.Calendar calendar4 = com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        int value26 = calendar4.getMaximum(7);
        if (value > value26) {
            IllegalArgumentException illegalArgumentException11 = new IllegalArgumentException("firstDayOfWeek is not valid");
            throw illegalArgumentException11;
        }
        int value27 = month.monthsUntil(month2);
        int value28 = (value27 + 1);
        this.monthSpan = value28;
        int value29 = month2.year;
        int value30 = month.year;
        int value31 = (value29 - value30);
        int value32 = (value31 + 1);
        this.yearSpan = value32;
    }

    public CalendarConstraints(com.google.android.material.datepicker.Month month, com.google.android.material.datepicker.Month month2, com.google.android.material.datepicker.CalendarConstraints$DateValidator dateValidator, com.google.android.material.datepicker.Month month3, int value, com.google.android.material.datepicker.CalendarConstraints$1 item) {
        this(month, month2, dateValidator, month3, value);
    }

    public static com.google.android.material.datepicker.Month access$100(com.google.android.material.datepicker.CalendarConstraints calendarConstraints) {
        return calendarConstraints.start;
    }

    public static com.google.android.material.datepicker.Month access$200(com.google.android.material.datepicker.CalendarConstraints calendarConstraints) {
        return calendarConstraints.end;
    }

    public static com.google.android.material.datepicker.Month access$300(com.google.android.material.datepicker.CalendarConstraints calendarConstraints) {
        return calendarConstraints.openAt;
    }

    public static int access$400(com.google.android.material.datepicker.CalendarConstraints calendarConstraints) {
        return calendarConstraints.firstDayOfWeek;
    }

    public static com.google.android.material.datepicker.CalendarConstraints$DateValidator access$500(com.google.android.material.datepicker.CalendarConstraints calendarConstraints) {
        return calendarConstraints.validator;
    }

    public com.google.android.material.datepicker.Month clamp(com.google.android.material.datepicker.Month month) {
        com.google.android.material.datepicker.Month month2 = this.start;
        int value = month.compareTo(month2);
        if (value >= 0) {
            com.google.android.material.datepicker.Month month3 = this.end;
            int value2 = month.compareTo(month3);
            if (value2 <= 0) {
                return month;
            }
            return this.end;
        }
        return this.start;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.google.android.material.datepicker.CalendarConstraints;
            if (flag) {
                com.google.android.material.datepicker.CalendarConstraints calendarConstraints = (com.google.android.material.datepicker.CalendarConstraints) object;
                com.google.android.material.datepicker.Month month = this.start;
                com.google.android.material.datepicker.Month month2 = calendarConstraints.start;
                boolean flag2 = month.equals((Object) month2);
                if (!flag2) {
                    return false;
                }
                com.google.android.material.datepicker.Month month3 = this.end;
                com.google.android.material.datepicker.Month month4 = calendarConstraints.end;
                boolean flag3 = month3.equals((Object) month4);
                if (!flag3) {
                    return false;
                }
                com.google.android.material.datepicker.Month month5 = this.openAt;
                com.google.android.material.datepicker.Month month6 = calendarConstraints.openAt;
                boolean flag4 = androidx.core.util.ObjectsCompat.equals((Object) month5, (Object) month6);
                if (!flag4) {
                    return false;
                }
                int value = this.firstDayOfWeek;
                int value2 = calendarConstraints.firstDayOfWeek;
                if (value != value2) {
                    return false;
                }
                com.google.android.material.datepicker.CalendarConstraints$DateValidator dateValidator = this.validator;
                com.google.android.material.datepicker.CalendarConstraints$DateValidator dateValidator2 = calendarConstraints.validator;
                boolean flag5 = dateValidator.equals((Object) dateValidator2);
                if (!flag5) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public com.google.android.material.datepicker.CalendarConstraints$DateValidator getDateValidator() {
        return this.validator;
    }

    public com.google.android.material.datepicker.Month getEnd() {
        return this.end;
    }

    public long getEndMs() {
        com.google.android.material.datepicker.Month month = this.end;
        return month.timeInMillis;
    }

    public int getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    public int getMonthSpan() {
        return this.monthSpan;
    }

    public com.google.android.material.datepicker.Month getOpenAt() {
        return this.openAt;
    }

    public Long getOpenAtMs() {
        com.google.android.material.datepicker.Month month = this.openAt;
        if (month != null) {
            long value = month.timeInMillis;
            return Long.valueOf(value);
        }
        return null;
    }

    public com.google.android.material.datepicker.Month getStart() {
        return this.start;
    }

    public long getStartMs() {
        com.google.android.material.datepicker.Month month = this.start;
        return month.timeInMillis;
    }

    public int getYearSpan() {
        return this.yearSpan;
    }

    public int hashCode() {
        com.google.android.material.datepicker.Month month = this.start;
        com.google.android.material.datepicker.Month month2 = this.end;
        com.google.android.material.datepicker.Month month3 = this.openAt;
        int value = this.firstDayOfWeek;
        Integer integer = Integer.valueOf(value);
        com.google.android.material.datepicker.CalendarConstraints$DateValidator dateValidator = this.validator;
        Object[] array = new Object[] {month, month2, month3, integer, dateValidator};
        return java.util.Arrays.hashCode(array);
    }

    public boolean isWithinBounds(long value) {
        com.google.android.material.datepicker.Month month = this.start;
        long value2 = month.getDay(1);
        int value3 = Long.compare(value2, value);
        if (value3 > 0) {
            return false;
        }
        com.google.android.material.datepicker.Month month2 = this.end;
        int value4 = month2.daysInMonth;
        long value5 = month2.getDay(value4);
        int value6 = Long.compare(value, value5);
        if (value6 > 0) {
            return false;
        }
        return true;
    }

    public void setOpenAt(com.google.android.material.datepicker.Month month) {
        this.openAt = month;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        com.google.android.material.datepicker.Month month = this.start;
        parcel.writeParcelable((android.os.Parcelable) month, 0);
        com.google.android.material.datepicker.Month month2 = this.end;
        parcel.writeParcelable((android.os.Parcelable) month2, 0);
        com.google.android.material.datepicker.Month month3 = this.openAt;
        parcel.writeParcelable((android.os.Parcelable) month3, 0);
        com.google.android.material.datepicker.CalendarConstraints$DateValidator dateValidator = this.validator;
        parcel.writeParcelable((android.os.Parcelable) dateValidator, 0);
        int value2 = this.firstDayOfWeek;
        parcel.writeInt(value2);
    }
}
