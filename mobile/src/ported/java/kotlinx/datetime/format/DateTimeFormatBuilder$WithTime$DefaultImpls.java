package kotlinx.datetime.format;

/** DateTimeFormatBuilder.kt */
public final class DateTimeFormatBuilder$WithTime$DefaultImpls {
    private DateTimeFormatBuilder$WithTime$DefaultImpls() {}

    public static void amPmHour$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime withTime, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: amPmHour");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withTime.amPmHour(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withTime.amPmHour(padding2);
    }

    public static void hour$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime withTime, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hour");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withTime.hour(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withTime.hour(padding2);
    }

    public static void minute$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime withTime, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: minute");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withTime.minute(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withTime.minute(padding2);
    }

    public static void second$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime withTime, kotlinx.datetime.format.Padding padding, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: second");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            withTime.second(padding);
            return;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        withTime.second(padding2);
    }

    public static void secondFraction(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime withTime, int value) {
        withTime.secondFraction(value, value);
    }

    public static void secondFraction$default(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime withTime, int value, int value2, int value3, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: secondFraction");
            throw unsupportedOperationException;
        }
        int value4 = (value3 & 1);
        if (value4 == 0) {
            int value5 = (value3 & 2);
            if (value5 == 0) {
                withTime.secondFraction(value, value2);
                return;
            }
            withTime.secondFraction(value, 9);
            return;
        }
        int value6 = (value3 & 2);
        if (value6 == 0) {
            withTime.secondFraction(1, value2);
            return;
        }
        withTime.secondFraction(1, 9);
    }
}
