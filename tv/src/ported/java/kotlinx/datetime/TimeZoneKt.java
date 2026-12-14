package kotlinx.datetime;

public final class TimeZoneKt {
    private TimeZoneKt() {}

    public static final kotlinx.datetime.Instant atStartOfDayIn(kotlinx.datetime.LocalDate localDate, kotlinx.datetime.TimeZone timeZone) {
        return kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt.atStartOfDayIn(localDate, timeZone);
    }

    public static final kotlinx.datetime.UtcOffset offsetAt(kotlinx.datetime.TimeZone timeZone, kotlinx.datetime.Instant instant) {
        return kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt.offsetAt(timeZone, instant);
    }

    public static final kotlinx.datetime.UtcOffset offsetIn(kotlinx.datetime.Instant instant, kotlinx.datetime.TimeZone timeZone) {
        return kotlinx.datetime.TimeZoneKt__TimeZoneKt.offsetIn(instant, timeZone);
    }

    public static final kotlinx.datetime.Instant toInstant(kotlinx.datetime.LocalDateTime localDateTime, kotlinx.datetime.TimeZone timeZone) {
        return kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt.toInstant(localDateTime, timeZone);
    }

    public static final kotlinx.datetime.Instant toInstant(kotlinx.datetime.LocalDateTime localDateTime, kotlinx.datetime.UtcOffset utcOffset) {
        return kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt.toInstant(localDateTime, utcOffset);
    }

    public static final kotlinx.datetime.LocalDateTime toLocalDateTime(kotlinx.datetime.Instant instant, kotlinx.datetime.TimeZone timeZone) {
        return kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt.toLocalDateTime(instant, timeZone);
    }

    public static final kotlinx.datetime.LocalDateTime toLocalDateTime(kotlinx.datetime.Instant instant, kotlinx.datetime.UtcOffset utcOffset) {
        return kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt.toLocalDateTime(instant, utcOffset);
    }
}
