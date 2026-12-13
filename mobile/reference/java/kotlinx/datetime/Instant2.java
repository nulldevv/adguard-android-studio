package kotlinx.datetime;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.location.LocationRequestCompat;
import java.time.DateTimeException;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import kotlinx.datetime.internal.math2;
import kotlinx.datetime.internal.math3;
import kotlinx.datetime.internal.mathJvm;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.InstantJvmKt, reason: use source file name */
/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\"\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004\u001a\u001a\u0010\u000b\u001a\u00020\f*\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004\u001a\"\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004\u001a\"\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004\u001a\u001a\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0010\u001a\u001a\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0004\u001a\u001c\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0007\u001a\"\u0010\u0012\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004¨\u0006\u0013"}, m34209d2 = {"atZone", "Ljava/time/ZonedDateTime;", "Lkotlinx/datetime/Instant;", "zone", "Lkotlinx/datetime/TimeZone;", "minus", "value", "", "unit", "Lkotlinx/datetime/DateTimeUnit;", "timeZone", "periodUntil", "Lkotlinx/datetime/DateTimePeriod;", "other", "plus", "", "Lkotlinx/datetime/DateTimeUnit$TimeBased;", TypedValues.Cycle.S_WAVE_PERIOD, "until", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class Instant2 {
    private static final ZonedDateTime atZone(Instant instant, TimeZoneJvm2 timeZoneJvm2) {
        try {
            ZonedDateTime zonedDateTimeAtZone = instant.getValue().atZone(timeZoneJvm2.getZoneId());
            Intrinsics3.m34264d(zonedDateTimeAtZone);
            return zonedDateTimeAtZone;
        } catch (DateTimeException e10) {
            throw new DateTimeArithmeticException(e10);
        }
    }

    public static final Instant minus(Instant instant, int i10, DateTimeUnit unit, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return plus(instant, -i10, unit, timeZone);
    }

    public static final DateTimePeriod periodUntil(Instant instant, Instant other, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(other, "other");
        Intrinsics3.m34267g(timeZone, "timeZone");
        ZonedDateTime zonedDateTimeAtZone = atZone(instant, timeZone);
        ZonedDateTime zonedDateTimeAtZone2 = atZone(other, timeZone);
        long jUntil = zonedDateTimeAtZone.until(zonedDateTimeAtZone2, ChronoUnit.MONTHS);
        ZonedDateTime zonedDateTimePlusMonths = zonedDateTimeAtZone.plusMonths(jUntil);
        Intrinsics3.m34266f(zonedDateTimePlusMonths, "plusMonths(...)");
        long jUntil2 = zonedDateTimePlusMonths.until(zonedDateTimeAtZone2, ChronoUnit.DAYS);
        ZonedDateTime zonedDateTimePlusDays = zonedDateTimePlusMonths.plusDays(jUntil2);
        Intrinsics3.m34266f(zonedDateTimePlusDays, "plusDays(...)");
        long jUntil3 = zonedDateTimePlusDays.until(zonedDateTimeAtZone2, ChronoUnit.NANOS);
        if (jUntil <= 2147483647L && jUntil >= -2147483648L) {
            return DateTimePeriod4.buildDateTimePeriod((int) jUntil, (int) jUntil2, jUntil3);
        }
        throw new DateTimeArithmeticException("The number of months between " + instant + " and " + other + " does not fit in an Int");
    }

    public static final Instant plus(Instant instant, DateTimePeriod period, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(timeZone, "timeZone");
        try {
            ZonedDateTime zonedDateTimeAtZone = atZone(instant, timeZone);
            if (period.getTotalMonths() != 0) {
                zonedDateTimeAtZone = zonedDateTimeAtZone.plusMonths(period.getTotalMonths());
            }
            if (period.getDays() != 0) {
                zonedDateTimeAtZone = zonedDateTimeAtZone.plusDays(period.getDays());
            }
            if (period.getTotalNanoseconds() != 0) {
                zonedDateTimeAtZone = zonedDateTimeAtZone.plusNanos(period.getTotalNanoseconds());
            }
            return new Instant(zonedDateTimeAtZone.toInstant());
        } catch (DateTimeException e10) {
            throw new DateTimeArithmeticException(e10);
        }
    }

    public static final long until(Instant instant, Instant other, DateTimeUnit unit, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(other, "other");
        Intrinsics3.m34267g(unit, "unit");
        Intrinsics3.m34267g(timeZone, "timeZone");
        try {
            ZonedDateTime zonedDateTimeAtZone = atZone(instant, timeZone);
            ZonedDateTime zonedDateTimeAtZone2 = atZone(other, timeZone);
            if (unit instanceof DateTimeUnit.TimeBased) {
                return Instant3.until(instant, other, (DateTimeUnit.TimeBased) unit);
            }
            if (unit instanceof DateTimeUnit.DayBased) {
                return zonedDateTimeAtZone.until(zonedDateTimeAtZone2, ChronoUnit.DAYS) / ((long) ((DateTimeUnit.DayBased) unit).getDays());
            }
            if (unit instanceof DateTimeUnit.MonthBased) {
                return zonedDateTimeAtZone.until(zonedDateTimeAtZone2, ChronoUnit.MONTHS) / ((long) ((DateTimeUnit.MonthBased) unit).getMonths());
            }
            throw new NoWhenBranchMatchedException();
        } catch (ArithmeticException unused) {
            if (instant.getValue().compareTo(other.getValue()) < 0) {
                return LocationRequestCompat.PASSIVE_INTERVAL;
            }
            return Long.MIN_VALUE;
        } catch (DateTimeException e10) {
            throw new DateTimeArithmeticException(e10);
        }
    }

    public static final Instant plus(Instant instant, DateTimeUnit unit, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return plus(instant, 1L, unit, timeZone);
    }

    public static final Instant plus(Instant instant, int i10, DateTimeUnit unit, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return plus(instant, i10, unit, timeZone);
    }

    public static final Instant plus(Instant instant, long j10, DateTimeUnit unit, TimeZoneJvm2 timeZone) throws Exception {
        java.time.Instant instant2;
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        Intrinsics3.m34267g(timeZone, "timeZone");
        try {
            ZonedDateTime zonedDateTimeAtZone = atZone(instant, timeZone);
            if (unit instanceof DateTimeUnit.TimeBased) {
                instant2 = plus(instant, j10, (DateTimeUnit.TimeBased) unit).getValue();
                instant2.atZone(timeZone.getZoneId());
            } else if (unit instanceof DateTimeUnit.DayBased) {
                instant2 = zonedDateTimeAtZone.plusDays(mathJvm.safeMultiply(j10, ((DateTimeUnit.DayBased) unit).getDays())).toInstant();
            } else if (unit instanceof DateTimeUnit.MonthBased) {
                instant2 = zonedDateTimeAtZone.plusMonths(mathJvm.safeMultiply(j10, ((DateTimeUnit.MonthBased) unit).getMonths())).toInstant();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return new Instant(instant2);
        } catch (Exception e10) {
            if (!(e10 instanceof DateTimeException) && !(e10 instanceof ArithmeticException)) {
                throw e10;
            }
            throw new DateTimeArithmeticException("Instant " + instant + " cannot be represented as local date when adding " + j10 + ' ' + unit + " to it", e10);
        }
    }

    public static final Instant plus(Instant instant, long j10, DateTimeUnit.TimeBased unit) throws Exception {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        try {
            math2 math2VarMultiplyAndDivide = math3.multiplyAndDivide(j10, unit.getNanoseconds(), 1000000000L);
            java.time.Instant instantPlusNanos = instant.getValue().plusSeconds(math2VarMultiplyAndDivide.getQ()).plusNanos(math2VarMultiplyAndDivide.getR());
            Intrinsics3.m34266f(instantPlusNanos, "plusNanos(...)");
            return new Instant(instantPlusNanos);
        } catch (Exception e10) {
            if ((e10 instanceof DateTimeException) || (e10 instanceof ArithmeticException)) {
                return j10 > 0 ? Instant.INSTANCE.getMAX$kotlinx_datetime() : Instant.INSTANCE.getMIN$kotlinx_datetime();
            }
            throw e10;
        }
    }
}
