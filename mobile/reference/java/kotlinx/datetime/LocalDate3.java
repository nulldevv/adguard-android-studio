package kotlinx.datetime;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlinx.datetime.format.DateTimeFormat;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.LocalDateKt, reason: use source file name */
/* JADX INFO: compiled from: LocalDate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u001a.\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b\u001a\u0018\u0010\f\u001a\u00020\r*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\u001a\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u0015\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\u0002\u001a\u0014\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0007\u001a\u0015\u0010\u000e\u001a\u00020\u0014*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0086\u0002\u001a\f\u0010\u0016\u001a\u00020\u0002*\u00020\rH\u0007¨\u0006\u0017"}, m34209d2 = {"getIsoDateFormat", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDate;", "atTime", "Lkotlinx/datetime/LocalDateTime;", "hour", "", "minute", "second", "nanosecond", "time", "Lkotlinx/datetime/LocalTime;", "format", "", "minus", "value", "", "unit", "Lkotlinx/datetime/DateTimeUnit$DateBased;", TypedValues.Cycle.S_WAVE_PERIOD, "Lkotlinx/datetime/DatePeriod;", "other", "toLocalDate", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class LocalDate3 {
    public static final LocalDateTime atTime(LocalDate localDate, int i10, int i11, int i12, int i13) {
        Intrinsics3.m34267g(localDate, "<this>");
        return new LocalDateTime(localDate.getYear(), localDate.getMonthNumber(), localDate.getDayOfMonth(), i10, i11, i12, i13);
    }

    public static /* synthetic */ LocalDateTime atTime$default(LocalDate localDate, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        return atTime(localDate, i10, i11, i12, i13);
    }

    public static final String format(LocalDate localDate, DateTimeFormat<LocalDate> format) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(format, "format");
        return format.format(localDate);
    }

    public static final DateTimeFormat<LocalDate> getIsoDateFormat() {
        return LocalDate.Formats.INSTANCE.getISO();
    }

    public static final LocalDate minus(LocalDate localDate, DateTimePeriod2 period) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(period, "period");
        if (period.getDays() != Integer.MIN_VALUE && period.getMonths() != Integer.MIN_VALUE) {
            return LocalDate2.plus(localDate, new DateTimePeriod2(-period.getYears(), -period.getMonths(), -period.getDays()));
        }
        int years = period.getYears();
        DateTimeUnit.Companion companion = DateTimeUnit.INSTANCE;
        return LocalDate2.minus(LocalDate2.minus(LocalDate2.minus(localDate, years, companion.getYEAR()), period.getMonths(), companion.getMONTH()), period.getDays(), companion.getDAY());
    }

    public static final LocalDate toLocalDate(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return LocalDate.Companion.parse$default(LocalDate.INSTANCE, str, null, 2, null);
    }

    public static final LocalDateTime atTime(LocalDate localDate, LocalTime time) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(time, "time");
        return new LocalDateTime(localDate, time);
    }

    public static final DateTimePeriod2 minus(LocalDate localDate, LocalDate other) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(other, "other");
        return LocalDate2.periodUntil(other, localDate);
    }

    public static final LocalDate minus(LocalDate localDate, DateTimeUnit.DateBased unit) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        return LocalDate2.plus(localDate, -1, unit);
    }

    public static final LocalDate minus(LocalDate localDate, long j10, DateTimeUnit.DateBased unit) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        return LocalDate2.plus(localDate, -j10, unit);
    }
}
