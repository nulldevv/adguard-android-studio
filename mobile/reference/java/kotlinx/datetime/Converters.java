package kotlinx.datetime;

import java.time.Period;
import java.time.ZoneId;
import java.time.ZoneOffset;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.ConvertersKt, reason: use source file name */
/* JADX INFO: compiled from: Converters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\b\u001a\n\u0010\t\u001a\u00020\n*\u00020\u000b\u001a\n\u0010\f\u001a\u00020\r*\u00020\u000e\u001a\n\u0010\u000f\u001a\u00020\u0010*\u00020\u0011\u001a\n\u0010\u0012\u001a\u00020\u0013*\u00020\u0014\u001a\n\u0010\u0012\u001a\u00020\u0013*\u00020\u0015\u001a\n\u0010\u0016\u001a\u00020\u000e*\u00020\r\u001a\n\u0010\u0017\u001a\u00020\u0014*\u00020\u0013\u001a\n\u0010\u0018\u001a\u00020\u0002*\u00020\u0001\u001a\n\u0010\u0019\u001a\u00020\u0005*\u00020\u0004\u001a\n\u0010\u001a\u001a\u00020\b*\u00020\u0007\u001a\n\u0010\u001b\u001a\u00020\u000b*\u00020\n\u001a\n\u0010\u001c\u001a\u00020\u0011*\u00020\u0010\u001a\n\u0010\u001d\u001a\u00020\u0015*\u00020\u0013\u001a\f\u0010\u001e\u001a\u00020\u0014*\u00020\u0013H\u0007¨\u0006\u001f"}, m34209d2 = {"toJavaInstant", "Ljava/time/Instant;", "Lkotlinx/datetime/Instant;", "toJavaLocalDate", "Ljava/time/LocalDate;", "Lkotlinx/datetime/LocalDate;", "toJavaLocalDateTime", "Ljava/time/LocalDateTime;", "Lkotlinx/datetime/LocalDateTime;", "toJavaLocalTime", "Ljava/time/LocalTime;", "Lkotlinx/datetime/LocalTime;", "toJavaPeriod", "Ljava/time/Period;", "Lkotlinx/datetime/DatePeriod;", "toJavaZoneId", "Ljava/time/ZoneId;", "Lkotlinx/datetime/TimeZone;", "toJavaZoneOffset", "Ljava/time/ZoneOffset;", "Lkotlinx/datetime/FixedOffsetTimeZone;", "Lkotlinx/datetime/UtcOffset;", "toKotlinDatePeriod", "toKotlinFixedOffsetTimeZone", "toKotlinInstant", "toKotlinLocalDate", "toKotlinLocalDateTime", "toKotlinLocalTime", "toKotlinTimeZone", "toKotlinUtcOffset", "toKotlinZoneOffset", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class Converters {
    public static final java.time.Instant toJavaInstant(Instant instant) {
        Intrinsics3.m34267g(instant, "<this>");
        return instant.getValue();
    }

    public static final java.time.LocalDate toJavaLocalDate(LocalDate localDate) {
        Intrinsics3.m34267g(localDate, "<this>");
        return localDate.getValue();
    }

    public static final java.time.LocalDateTime toJavaLocalDateTime(LocalDateTime localDateTime) {
        Intrinsics3.m34267g(localDateTime, "<this>");
        return localDateTime.getValue();
    }

    public static final java.time.LocalTime toJavaLocalTime(LocalTime localTime) {
        Intrinsics3.m34267g(localTime, "<this>");
        return localTime.getValue();
    }

    public static final Period toJavaPeriod(DateTimePeriod2 dateTimePeriod2) {
        Intrinsics3.m34267g(dateTimePeriod2, "<this>");
        Period periodOf = Period.of(dateTimePeriod2.getYears(), dateTimePeriod2.getMonths(), dateTimePeriod2.getDays());
        Intrinsics3.m34266f(periodOf, "of(...)");
        return periodOf;
    }

    public static final ZoneId toJavaZoneId(TimeZoneJvm2 timeZoneJvm2) {
        Intrinsics3.m34267g(timeZoneJvm2, "<this>");
        return timeZoneJvm2.getZoneId();
    }

    public static final ZoneOffset toJavaZoneOffset(TimeZoneJvm timeZoneJvm) {
        Intrinsics3.m34267g(timeZoneJvm, "<this>");
        return timeZoneJvm.getOffset().getZoneOffset();
    }

    public static final DateTimePeriod2 toKotlinDatePeriod(Period period) {
        Intrinsics3.m34267g(period, "<this>");
        return new DateTimePeriod2(period.getYears(), period.getMonths(), period.getDays());
    }

    public static final TimeZoneJvm toKotlinFixedOffsetTimeZone(ZoneOffset zoneOffset) {
        Intrinsics3.m34267g(zoneOffset, "<this>");
        return new TimeZoneJvm(new UtcOffsetJvm(zoneOffset));
    }

    public static final Instant toKotlinInstant(java.time.Instant instant) {
        Intrinsics3.m34267g(instant, "<this>");
        return new Instant(instant);
    }

    public static final LocalDate toKotlinLocalDate(java.time.LocalDate localDate) {
        Intrinsics3.m34267g(localDate, "<this>");
        return new LocalDate(localDate);
    }

    public static final LocalDateTime toKotlinLocalDateTime(java.time.LocalDateTime localDateTime) {
        Intrinsics3.m34267g(localDateTime, "<this>");
        return new LocalDateTime(localDateTime);
    }

    public static final LocalTime toKotlinLocalTime(java.time.LocalTime localTime) {
        Intrinsics3.m34267g(localTime, "<this>");
        return new LocalTime(localTime);
    }

    public static final TimeZoneJvm2 toKotlinTimeZone(ZoneId zoneId) {
        Intrinsics3.m34267g(zoneId, "<this>");
        return TimeZoneJvm2.INSTANCE.ofZone$kotlinx_datetime(zoneId);
    }

    public static final UtcOffsetJvm toKotlinUtcOffset(ZoneOffset zoneOffset) {
        Intrinsics3.m34267g(zoneOffset, "<this>");
        return new UtcOffsetJvm(zoneOffset);
    }

    public static final TimeZoneJvm toKotlinZoneOffset(ZoneOffset zoneOffset) {
        Intrinsics3.m34267g(zoneOffset, "<this>");
        return toKotlinFixedOffsetTimeZone(zoneOffset);
    }

    public static final ZoneOffset toJavaZoneOffset(UtcOffsetJvm utcOffsetJvm) {
        Intrinsics3.m34267g(utcOffsetJvm, "<this>");
        return utcOffsetJvm.getZoneOffset();
    }
}
