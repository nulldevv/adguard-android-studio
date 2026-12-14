package io.sentry;

/** MeasurementUnit.java */
public enum u0$a implements io.sentry.u0 {
    NANOSECOND,
    MICROSECOND,
    MILLISECOND,
    SECOND,
    MINUTE,
    HOUR,
    DAY,
    WEEK;

    public String apiName() {
        String text = this.name();
        java.util.Locale locale = java.util.Locale.ROOT;
        return text.toLowerCase(locale);
    }
}
