package kotlinx.datetime;

/** LocalTime.kt */
public final class LocalTimeKt {
    private LocalTimeKt() {}

    public static final kotlinx.datetime.LocalDateTime atDate(kotlinx.datetime.LocalTime localTime, int value, int value2, int value3) {
        kotlin.jvm.internal.p.g((Object) localTime, "<this>");
        int value4 = localTime.getHour();
        int value5 = localTime.getMinute();
        int value6 = localTime.getSecond();
        int value7 = localTime.getNanosecond();
        kotlinx.datetime.LocalDateTime localDateTime = new kotlinx.datetime.LocalDateTime(value, value2, value3, value4, value5, value6, value7);
        return localDateTime;
    }

    public static final kotlinx.datetime.LocalDateTime atDate(kotlinx.datetime.LocalTime localTime, int value, java.time.Month month, int value2) {
        kotlin.jvm.internal.p.g((Object) localTime, "<this>");
        kotlin.jvm.internal.p.g((Object) month, "month");
        int value3 = localTime.getHour();
        int value4 = localTime.getMinute();
        int value5 = localTime.getSecond();
        int value6 = localTime.getNanosecond();
        kotlinx.datetime.LocalDateTime localDateTime = new kotlinx.datetime.LocalDateTime(value, month, value2, value3, value4, value5, value6);
        return localDateTime;
    }

    public static final kotlinx.datetime.LocalDateTime atDate(kotlinx.datetime.LocalTime localTime, kotlinx.datetime.LocalDate date) {
        kotlin.jvm.internal.p.g((Object) localTime, "<this>");
        kotlin.jvm.internal.p.g((Object) date, "date");
        return new kotlinx.datetime.LocalDateTime(date, localTime);
    }

    public static kotlinx.datetime.LocalDateTime atDate$default(kotlinx.datetime.LocalTime localTime, int value, int value2, int value3, int value4, Object object) {
        int value5 = (value4 & 4);
        if (value5 == 0) {
            return kotlinx.datetime.LocalTimeKt.atDate(localTime, value, value2, value3);
        }
        return kotlinx.datetime.LocalTimeKt.atDate(localTime, value, value2, 0);
    }

    public static kotlinx.datetime.LocalDateTime atDate$default(kotlinx.datetime.LocalTime localTime, int value, java.time.Month month, int value2, int value3, Object object) {
        int value4 = (value3 & 4);
        if (value4 == 0) {
            return kotlinx.datetime.LocalTimeKt.atDate(localTime, value, month, value2);
        }
        return kotlinx.datetime.LocalTimeKt.atDate(localTime, value, month, 0);
    }

    public static final String format(kotlinx.datetime.LocalTime localTime, kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.g((Object) localTime, "<this>");
        kotlin.jvm.internal.p.g((Object) format, "format");
        return format.format((Object) localTime);
    }

    public static final kotlinx.datetime.format.DateTimeFormat getIsoTimeFormat() {
        kotlinx.datetime.LocalTime$Formats formats = kotlinx.datetime.LocalTime$Formats.INSTANCE;
        return formats.getISO();
    }

    public static final kotlinx.datetime.LocalTime toLocalTime(String text) {
        kotlin.jvm.internal.p.g((Object) text, "<this>");
        kotlinx.datetime.LocalTime$Companion companion = kotlinx.datetime.LocalTime.Companion;
        return kotlinx.datetime.LocalTime$Companion.parse$default(companion, (CharSequence) text, (kotlinx.datetime.format.DateTimeFormat) null, 2, (Object) null);
    }
}
