package kotlinx.datetime.format;

/** DateTimeFormatBuilder.kt */
public final class DateTimeFormatBuilder$WithUtcOffset$DefaultImpls {
    private DateTimeFormatBuilder$WithUtcOffset$DefaultImpls() {}

    public static void offsetHours$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: offsetHours");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withUtcOffset.offsetHours(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withUtcOffset.offsetHours(padding2);
    }

    public static void offsetMinutesOfHour$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: offsetMinutesOfHour");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withUtcOffset.offsetMinutesOfHour(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withUtcOffset.offsetMinutesOfHour(padding2);
    }

    public static void offsetSecondsOfMinute$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: offsetSecondsOfMinute");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withUtcOffset.offsetSecondsOfMinute(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withUtcOffset.offsetSecondsOfMinute(padding2);
    }
}
