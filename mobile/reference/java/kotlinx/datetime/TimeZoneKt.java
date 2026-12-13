package kotlinx.datetime;

import p568kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"kotlinx/datetime/TimeZoneKt__TimeZoneJvmKt", "kotlinx/datetime/TimeZoneKt__TimeZoneKt"}, m34210k = 4, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class TimeZoneKt {
    public static final Instant atStartOfDayIn(LocalDate localDate, TimeZoneJvm2 timeZoneJvm2) {
        return TimeZoneJvm3.atStartOfDayIn(localDate, timeZoneJvm2);
    }

    public static final UtcOffsetJvm offsetAt(TimeZoneJvm2 timeZoneJvm2, Instant instant) {
        return TimeZoneJvm3.offsetAt(timeZoneJvm2, instant);
    }

    public static final UtcOffsetJvm offsetIn(Instant instant, TimeZoneJvm2 timeZoneJvm2) {
        return TimeZone3.offsetIn(instant, timeZoneJvm2);
    }

    public static final Instant toInstant(LocalDateTime localDateTime, TimeZoneJvm2 timeZoneJvm2) {
        return TimeZoneJvm3.toInstant(localDateTime, timeZoneJvm2);
    }

    public static final LocalDateTime toLocalDateTime(Instant instant, TimeZoneJvm2 timeZoneJvm2) {
        return TimeZoneJvm3.toLocalDateTime(instant, timeZoneJvm2);
    }

    public static final Instant toInstant(LocalDateTime localDateTime, UtcOffsetJvm utcOffsetJvm) {
        return TimeZoneJvm3.toInstant(localDateTime, utcOffsetJvm);
    }

    public static final LocalDateTime toLocalDateTime(Instant instant, UtcOffsetJvm utcOffsetJvm) {
        return TimeZoneJvm3.toLocalDateTime(instant, utcOffsetJvm);
    }
}
