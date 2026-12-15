package kotlinx.datetime;

import kotlin.jvm.internal.p;
import kotlinx.datetime.DateTimeUnit$Companion;
import kotlinx.datetime.DateTimeUnit$DateBased;
import kotlinx.datetime.LocalDate$Formats;
import kotlinx.datetime.format.DateTimeFormat;

/** LocalDate.kt */
@kotlin.Metadata(
    d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u001a.\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b\u001a\u0018\u0010\f\u001a\u00020\r*\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\u001a\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u0015\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\u0002\u001a\u0014\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0007\u001a\u0015\u0010\u000e\u001a\u00020\u0014*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0086\u0002\u001a\f\u0010\u0016\u001a\u00020\u0002*\u00020\rH\u0007\u00a8\u0006\u0017"},
    d2 = {"getIsoDateFormat", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDate;", "atTime", "Lkotlinx/datetime/LocalDateTime;", "hour", "", "minute", "second", "nanosecond", "time", "Lkotlinx/datetime/LocalTime;", "format", "", "minus", "value", "", "unit", "Lkotlinx/datetime/DateTimeUnit$DateBased;", "period", "Lkotlinx/datetime/DatePeriod;", "other", "toLocalDate", "kotlinx-datetime"},
    k = 2,
    mv = {1, 9, 0},
    xi = 48
)
public final class LocalDateKt {
    private LocalDateKt() {}

    public static final LocalDateTime atTime(LocalDate localDate, int number, int number2, int number3, int number4) {
        p.g(localDate, "<this>");
        return new LocalDateTime(localDate.getYear(), localDate.getMonthNumber(), localDate.getDayOfMonth(), number, number2, number3, number4);
    }

    public static final LocalDateTime atTime(LocalDate localDate, LocalTime time) {
        p.g(localDate, "<this>");
        p.g(time, "time");
        return new LocalDateTime(localDate, time);
    }

    public static LocalDateTime atTime$default(LocalDate localDate, int number, int number2, int number3, int number4, int number5, Object value) {
        if ((number5 & 4) != 0) {
            number3 = 0;
        }

        if ((number5 & 8) != 0) {
            number4 = 0;
        }

        return atTime(localDate, number, number2, number3, number4);
    }

    public static final String format(LocalDate localDate, DateTimeFormat format2) {
        p.g(localDate, "<this>");
        p.g(format2, "format");
        return format2.format(localDate);
    }

    public static final DateTimeFormat getIsoDateFormat() {
        return LocalDate$Formats.INSTANCE.getISO();
    }

    public static final DatePeriod minus(LocalDate localDate, LocalDate other) {
        p.g(localDate, "<this>");
        p.g(other, "other");
        return LocalDateJvmKt.periodUntil(other, localDate);
    }

    public static final LocalDate minus(LocalDate localDate, long number, DateTimeUnit$DateBased unit) {
        p.g(localDate, "<this>");
        p.g(unit, "unit");
        return LocalDateJvmKt.plus(localDate, -number, unit);
    }

    public static final LocalDate minus(LocalDate localDate, DatePeriod period) {
        p.g(localDate, "<this>");
        p.g(period, "period");
        if (period.getDays() != Integer.MIN_VALUE && period.getMonths() != Integer.MIN_VALUE) {
            localDate = LocalDateJvmKt.plus(localDate, new DatePeriod(-period.getYears(), -period.getMonths(), -period.getDays()));
        } else {
            int years = period.getYears();
            DateTimeUnit$Companion companion = DateTimeUnit.Companion;
            localDate = LocalDateJvmKt.minus(
                LocalDateJvmKt.minus(LocalDateJvmKt.minus(localDate, years, companion.getYEAR()), period.getMonths(), companion.getMONTH()), period.getDays(), companion.getDAY()
            );
        }

        return localDate;
    }

    public static final LocalDate minus(LocalDate localDate, DateTimeUnit$DateBased unit) {
        p.g(localDate, "<this>");
        p.g(unit, "unit");
        return LocalDateJvmKt.plus(localDate, -1, unit);
    }

    public static final LocalDate toLocalDate(String text) {
        p.g(text, "<this>");
        return LocalDate$Companion.parse$default(LocalDate.Companion, text, null, 2, null);
    }
}
