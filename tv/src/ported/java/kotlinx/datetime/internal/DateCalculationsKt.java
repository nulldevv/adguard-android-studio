package kotlinx.datetime.internal;

/** dateCalculations.kt */
public final class DateCalculationsKt {
    public static final int HOURS_PER_DAY = 24;
    public static final int MILLIS_PER_DAY = 0x5265c00;
    public static final int MILLIS_PER_ONE = 1000;
    public static final int MINUTES_PER_HOUR = 60;
    public static final long NANOS_PER_DAY = 86400000000000L;
    public static final long NANOS_PER_HOUR = 3600000000000L;
    public static final int NANOS_PER_MILLI = 0xf4240;
    public static final long NANOS_PER_MINUTE = 60000000000L;
    public static final int NANOS_PER_ONE = 0x3b9aca00;
    public static final long SECONDS_PER_10000_YEARS = 315569520000L;
    public static final int SECONDS_PER_DAY = 0x15180;
    public static final int SECONDS_PER_HOUR = 3600;
    public static final int SECONDS_PER_MINUTE = 60;

    private DateCalculationsKt() {}

    public static final boolean isLeapYear(int value) {
        long value2 = (long) value;
        long value3 = (3L & value2);
        int value4 = Long.compare(value3, 0L);
        if (value4 != 0) {
            return false;
        }
        long value5 = (long) 100;
        long value6 = (value2 % value5);
        int value7 = Long.compare(value6, 0L);
        if (value7 != 0) {
            return true;
        }
        long value8 = (long) 400;
        long value9 = (value2 % value8);
        int value10 = Long.compare(value9, 0L);
        if (value10 != 0) {
            return false;
        }
        return true;
    }

    public static final int monthLength(int value, boolean flag) {
        if (value == 2) {
            if (!flag) {
                return 28;
            }
            return 29;
        }
        if (value == 4) {
            return 30;
        }
        if (value == 6) {
            return 30;
        }
        if (value == 9) {
            return 30;
        }
        if (value == 11) {
            return 30;
        }
        return 31;
    }
}
