package kotlinx.datetime;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.time.DateTimeException;
import java.time.temporal.ChronoUnit;
import kotlinx.datetime.internal.math3;
import kotlinx.datetime.internal.mathJvm;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.LocalDateJvmKt, reason: use source file name */
/* JADX INFO: compiled from: LocalDate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\u001a\u0012\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\b\u001a\u001a\u0010\n\u001a\u00020\b*\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r\u001a\u0012\u0010\u000e\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\b\u001a\u0012\u0010\u000f\u001a\u00020\u0010*\u00020\b2\u0006\u0010\t\u001a\u00020\b\u001a\u001a\u0010\u0011\u001a\u00020\b*\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r\u001a\u001a\u0010\u0011\u001a\u00020\b*\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r\u001a\u0015\u0010\u0011\u001a\u00020\b*\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0010H\u0086\u0002\u001a\u0014\u0010\u0011\u001a\u00020\b*\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0007\u001a\u001a\u0010\u0013\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r\u001a\u0012\u0010\u0014\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m34209d2 = {"maxEpochDay", "", "minEpochDay", "ofEpochDayChecked", "Ljava/time/LocalDate;", "epochDay", "daysUntil", "", "Lkotlinx/datetime/LocalDate;", "other", "minus", "value", "unit", "Lkotlinx/datetime/DateTimeUnit$DateBased;", "monthsUntil", "periodUntil", "Lkotlinx/datetime/DatePeriod;", "plus", TypedValues.Cycle.S_WAVE_PERIOD, "until", "yearsUntil", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class LocalDate2 {
    private static final long minEpochDay = java.time.LocalDate.MIN.toEpochDay();
    private static final long maxEpochDay = java.time.LocalDate.MAX.toEpochDay();

    public static final int daysUntil(LocalDate localDate, LocalDate other) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(other, "other");
        return math3.clampToInt(localDate.getValue().until(other.getValue(), ChronoUnit.DAYS));
    }

    public static final LocalDate minus(LocalDate localDate, int i10, DateTimeUnit.DateBased unit) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        return plus(localDate, -i10, unit);
    }

    public static final int monthsUntil(LocalDate localDate, LocalDate other) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(other, "other");
        return math3.clampToInt(localDate.getValue().until(other.getValue(), ChronoUnit.MONTHS));
    }

    private static final java.time.LocalDate ofEpochDayChecked(long j10) {
        long j11 = minEpochDay;
        if (j10 <= maxEpochDay && j11 <= j10) {
            java.time.LocalDate localDateOfEpochDay = java.time.LocalDate.ofEpochDay(j10);
            Intrinsics3.m34266f(localDateOfEpochDay, "ofEpochDay(...)");
            return localDateOfEpochDay;
        }
        throw new DateTimeException("The resulting day " + j10 + " is out of supported LocalDate range.");
    }

    public static final DateTimePeriod2 periodUntil(LocalDate localDate, LocalDate other) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(other, "other");
        java.time.LocalDate value = localDate.getValue();
        java.time.LocalDate value2 = other.getValue();
        long jUntil = value.until(value2, ChronoUnit.MONTHS);
        java.time.LocalDate localDatePlusMonths = value.plusMonths(jUntil);
        Intrinsics3.m34266f(localDatePlusMonths, "plusMonths(...)");
        long jUntil2 = localDatePlusMonths.until(value2, ChronoUnit.DAYS);
        if (jUntil <= 2147483647L && jUntil >= -2147483648L) {
            return new DateTimePeriod2((int) jUntil, (int) jUntil2);
        }
        throw new DateTimeArithmeticException("The number of months between " + localDate + " and " + other + " does not fit in an Int");
    }

    public static final LocalDate plus(LocalDate localDate, DateTimeUnit.DateBased unit) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        return plus(localDate, 1L, unit);
    }

    public static final int until(LocalDate localDate, LocalDate other, DateTimeUnit.DateBased unit) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(other, "other");
        Intrinsics3.m34267g(unit, "unit");
        if (unit instanceof DateTimeUnit.MonthBased) {
            return math3.clampToInt(localDate.getValue().until(other.getValue(), ChronoUnit.MONTHS) / ((long) ((DateTimeUnit.MonthBased) unit).getMonths()));
        }
        if (unit instanceof DateTimeUnit.DayBased) {
            return math3.clampToInt(localDate.getValue().until(other.getValue(), ChronoUnit.DAYS) / ((long) ((DateTimeUnit.DayBased) unit).getDays()));
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int yearsUntil(LocalDate localDate, LocalDate other) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(other, "other");
        return math3.clampToInt(localDate.getValue().until(other.getValue(), ChronoUnit.YEARS));
    }

    public static final LocalDate plus(LocalDate localDate, int i10, DateTimeUnit.DateBased unit) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        return plus(localDate, i10, unit);
    }

    public static final LocalDate plus(LocalDate localDate, long j10, DateTimeUnit.DateBased unit) throws Exception {
        java.time.LocalDate localDatePlusMonths;
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        try {
            if (unit instanceof DateTimeUnit.DayBased) {
                localDatePlusMonths = ofEpochDayChecked(mathJvm.safeAdd(localDate.getValue().toEpochDay(), mathJvm.safeMultiply(j10, ((DateTimeUnit.DayBased) unit).getDays())));
            } else if (unit instanceof DateTimeUnit.MonthBased) {
                localDatePlusMonths = localDate.getValue().plusMonths(mathJvm.safeMultiply(j10, ((DateTimeUnit.MonthBased) unit).getMonths()));
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return new LocalDate(localDatePlusMonths);
        } catch (Exception e10) {
            if (!(e10 instanceof DateTimeException) && !(e10 instanceof ArithmeticException)) {
                throw e10;
            }
            throw new DateTimeArithmeticException("The result of adding " + j10 + " of " + unit + " to " + localDate + " is out of LocalDate range.", e10);
        }
    }

    public static final LocalDate plus(LocalDate localDate, DateTimePeriod2 period) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(period, "period");
        try {
            java.time.LocalDate value = localDate.getValue();
            if (period.getTotalMonths() != 0) {
                value = value.plusMonths(period.getTotalMonths());
            }
            if (period.getDays() != 0) {
                value = value.plusDays(period.getDays());
            }
            return new LocalDate(value);
        } catch (DateTimeException unused) {
            throw new DateTimeArithmeticException("The result of adding " + localDate.getValue() + " to " + localDate + " is out of LocalDate range.");
        }
    }
}
