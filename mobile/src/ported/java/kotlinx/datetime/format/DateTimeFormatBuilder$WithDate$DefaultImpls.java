package kotlinx.datetime.format;

/** DateTimeFormatBuilder.kt */
public final class DateTimeFormatBuilder$WithDate$DefaultImpls {
    private DateTimeFormatBuilder$WithDate$DefaultImpls() {}

    public static void dayOfMonth$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate withDate, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dayOfMonth");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withDate.dayOfMonth(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withDate.dayOfMonth(padding2);
    }

    public static void dayOfYear$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate withDate, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dayOfYear");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withDate.dayOfYear(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withDate.dayOfYear(padding2);
    }

    public static void monthNumber$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate withDate, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monthNumber");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withDate.monthNumber(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withDate.monthNumber(padding2);
    }

    public static void year$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate withDate, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: year");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withDate.year(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withDate.year(padding2);
    }
}
