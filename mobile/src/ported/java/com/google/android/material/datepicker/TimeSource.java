package com.google.android.material.datepicker;

/** TimeSource.java */
class TimeSource {
    private static final com.google.android.material.datepicker.TimeSource SYSTEM_TIME_SOURCE;
    private final Long fixedTimeMs;
    private final java.util.TimeZone fixedTimeZone;

    static {
        com.google.android.material.datepicker.TimeSource timeSource = new com.google.android.material.datepicker.TimeSource((Long) null, (java.util.TimeZone) null);
        SYSTEM_TIME_SOURCE = timeSource;
    }

    private TimeSource(Long item, java.util.TimeZone timeZone) {
        this.fixedTimeMs = item;
        this.fixedTimeZone = timeZone;
    }

    public static com.google.android.material.datepicker.TimeSource fixed(long value) {
        Long item = Long.valueOf(value);
        return new com.google.android.material.datepicker.TimeSource(item, (java.util.TimeZone) null);
    }

    public static com.google.android.material.datepicker.TimeSource fixed(long value, java.util.TimeZone timeZone) {
        Long item = Long.valueOf(value);
        return new com.google.android.material.datepicker.TimeSource(item, timeZone);
    }

    public static com.google.android.material.datepicker.TimeSource system() {
        return com.google.android.material.datepicker.TimeSource.SYSTEM_TIME_SOURCE;
    }

    public java.util.Calendar now() {
        java.util.TimeZone timeZone = this.fixedTimeZone;
        return this.now(timeZone);
    }

    public java.util.Calendar now(java.util.TimeZone timeZone) {
        if (timeZone != null) {
            java.util.Calendar calendar = java.util.Calendar.getInstance(timeZone);
            Long item = this.fixedTimeMs;
            if (item == null) {
                return calendar;
            }
            long value = item.longValue();
            calendar.setTimeInMillis(value);
            return calendar;
        }
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        Long item2 = this.fixedTimeMs;
        if (item2 == null) {
            return calendar2;
        }
        long value2 = item2.longValue();
        calendar2.setTimeInMillis(value2);
        return calendar2;
    }
}
