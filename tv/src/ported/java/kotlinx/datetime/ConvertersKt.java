package kotlinx.datetime;

/** Converters.kt */
public final class ConvertersKt {
    private ConvertersKt() {}

    public static final java.time.Instant toJavaInstant(kotlinx.datetime.Instant instant) {
        kotlin.jvm.internal.p.f((Object) instant, "<this>");
        return instant.getValue$kotlinx_datetime();
    }

    public static final java.time.LocalDate toJavaLocalDate(kotlinx.datetime.LocalDate localDate) {
        kotlin.jvm.internal.p.f((Object) localDate, "<this>");
        return localDate.getValue$kotlinx_datetime();
    }

    public static final java.time.LocalDateTime toJavaLocalDateTime(kotlinx.datetime.LocalDateTime localDateTime) {
        kotlin.jvm.internal.p.f((Object) localDateTime, "<this>");
        return localDateTime.getValue$kotlinx_datetime();
    }

    public static final java.time.LocalTime toJavaLocalTime(kotlinx.datetime.LocalTime localTime) {
        kotlin.jvm.internal.p.f((Object) localTime, "<this>");
        return localTime.getValue$kotlinx_datetime();
    }

    public static final java.time.Period toJavaPeriod(kotlinx.datetime.DatePeriod datePeriod) {
        kotlin.jvm.internal.p.f((Object) datePeriod, "<this>");
        int value = ((kotlinx.datetime.DateTimePeriod) datePeriod).getYears();
        int value2 = ((kotlinx.datetime.DateTimePeriod) datePeriod).getMonths();
        int value3 = datePeriod.getDays();
        java.time.Period period = java.time.Period.of(value, value2, value3);
        kotlin.jvm.internal.p.e((Object) period, "of(...)");
        return period;
    }

    public static final java.time.ZoneId toJavaZoneId(kotlinx.datetime.TimeZone timeZone) {
        kotlin.jvm.internal.p.f((Object) timeZone, "<this>");
        return timeZone.getZoneId$kotlinx_datetime();
    }

    public static final java.time.ZoneOffset toJavaZoneOffset(kotlinx.datetime.FixedOffsetTimeZone fixedOffsetTimeZone) {
        kotlin.jvm.internal.p.f((Object) fixedOffsetTimeZone, "<this>");
        kotlinx.datetime.UtcOffset utcOffset = fixedOffsetTimeZone.getOffset();
        return utcOffset.getZoneOffset$kotlinx_datetime();
    }

    public static final java.time.ZoneOffset toJavaZoneOffset(kotlinx.datetime.UtcOffset utcOffset) {
        kotlin.jvm.internal.p.f((Object) utcOffset, "<this>");
        return utcOffset.getZoneOffset$kotlinx_datetime();
    }

    public static final kotlinx.datetime.DatePeriod toKotlinDatePeriod(java.time.Period period) {
        kotlin.jvm.internal.p.f((Object) period, "<this>");
        int value = period.getYears();
        int value2 = period.getMonths();
        int value3 = period.getDays();
        return new kotlinx.datetime.DatePeriod(value, value2, value3);
    }

    public static final kotlinx.datetime.FixedOffsetTimeZone toKotlinFixedOffsetTimeZone(java.time.ZoneOffset zoneOffset) {
        kotlin.jvm.internal.p.f((Object) zoneOffset, "<this>");
        kotlinx.datetime.UtcOffset utcOffset = new kotlinx.datetime.UtcOffset(zoneOffset);
        return new kotlinx.datetime.FixedOffsetTimeZone(utcOffset);
    }

    public static final kotlinx.datetime.Instant toKotlinInstant(java.time.Instant instant) {
        kotlin.jvm.internal.p.f((Object) instant, "<this>");
        return new kotlinx.datetime.Instant(instant);
    }

    public static final kotlinx.datetime.LocalDate toKotlinLocalDate(java.time.LocalDate localDate) {
        kotlin.jvm.internal.p.f((Object) localDate, "<this>");
        return new kotlinx.datetime.LocalDate(localDate);
    }

    public static final kotlinx.datetime.LocalDateTime toKotlinLocalDateTime(java.time.LocalDateTime localDateTime) {
        kotlin.jvm.internal.p.f((Object) localDateTime, "<this>");
        return new kotlinx.datetime.LocalDateTime(localDateTime);
    }

    public static final kotlinx.datetime.LocalTime toKotlinLocalTime(java.time.LocalTime localTime) {
        kotlin.jvm.internal.p.f((Object) localTime, "<this>");
        return new kotlinx.datetime.LocalTime(localTime);
    }

    public static final kotlinx.datetime.TimeZone toKotlinTimeZone(java.time.ZoneId zoneId) {
        kotlin.jvm.internal.p.f((Object) zoneId, "<this>");
        kotlinx.datetime.TimeZone$Companion companion = kotlinx.datetime.TimeZone.Companion;
        return companion.ofZone$kotlinx_datetime(zoneId);
    }

    public static final kotlinx.datetime.UtcOffset toKotlinUtcOffset(java.time.ZoneOffset zoneOffset) {
        kotlin.jvm.internal.p.f((Object) zoneOffset, "<this>");
        return new kotlinx.datetime.UtcOffset(zoneOffset);
    }

    public static final kotlinx.datetime.FixedOffsetTimeZone toKotlinZoneOffset(java.time.ZoneOffset zoneOffset) {
        kotlin.jvm.internal.p.f((Object) zoneOffset, "<this>");
        return kotlinx.datetime.ConvertersKt.toKotlinFixedOffsetTimeZone(zoneOffset);
    }
}
