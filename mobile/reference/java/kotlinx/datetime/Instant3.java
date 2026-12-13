package kotlinx.datetime;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.location.LocationRequestCompat;
import kotlinx.datetime.format.DateTimeComponents;
import kotlinx.datetime.format.DateTimeComponentsKt;
import kotlinx.datetime.format.DateTimeFormat;
import kotlinx.datetime.internal.math3;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.InstantKt, reason: use source file name */
/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001a\u0010\b\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f\u001a\"\u0010\r\u001a\u00020\u000e*\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u001a\u001a\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016\u001a\"\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f\u001a\u001a\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u001a\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\f\u001a\u001c\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0007\u001a\u0014\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0007\u001a\"\u0010\u0013\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f\u001a\u001a\u0010\u0013\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u001a\u0010\u0013\u001a\u00020\u0019*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f\u001a\u001a\u0010\u001a\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f\u001a\u001a\u0010\u001b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u0014\u0010\u001b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0007\u001a\f\u0010\u001c\u001a\u00020\u0005*\u00020\u000eH\u0007\u001a\u001a\u0010\u001d\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u001a\u0010\u001e\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0015\u0010\u0003\u001a\u00020\u0004*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006\"\u0015\u0010\u0007\u001a\u00020\u0004*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006¨\u0006\u001f"}, m34209d2 = {"DISTANT_FUTURE_SECONDS", "", "DISTANT_PAST_SECONDS", "isDistantFuture", "", "Lkotlinx/datetime/Instant;", "(Lkotlinx/datetime/Instant;)Z", "isDistantPast", "daysUntil", "", "other", "timeZone", "Lkotlinx/datetime/TimeZone;", "format", "", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/format/DateTimeComponents;", TypedValues.Cycle.S_WAVE_OFFSET, "Lkotlinx/datetime/UtcOffset;", "minus", "value", "unit", "Lkotlinx/datetime/DateTimeUnit$TimeBased;", "Lkotlinx/datetime/DateTimeUnit;", TypedValues.Cycle.S_WAVE_PERIOD, "Lkotlinx/datetime/DateTimePeriod;", "monthsUntil", "plus", "toInstant", "until", "yearsUntil", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class Instant3 {
    public static final long DISTANT_FUTURE_SECONDS = 3093527980800L;
    public static final long DISTANT_PAST_SECONDS = -3217862419201L;

    /* JADX INFO: renamed from: kotlinx.datetime.InstantKt$format$1 */
    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeComponents;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeComponents;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93451 extends Lambda implements Function1<DateTimeComponents, Unit> {
        final /* synthetic */ Instant $instant;
        final /* synthetic */ UtcOffsetJvm $offset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C93451(Instant instant, UtcOffsetJvm utcOffsetJvm) {
            super(1);
            this.$instant = instant;
            this.$offset = utcOffsetJvm;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeComponents dateTimeComponents) {
            invoke2(dateTimeComponents);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeComponents format) {
            Intrinsics3.m34267g(format, "$this$format");
            format.setDateTimeOffset(this.$instant, this.$offset);
        }
    }

    public static final int daysUntil(Instant instant, Instant other, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(other, "other");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return math3.clampToInt(Instant2.until(instant, other, DateTimeUnit.INSTANCE.getDAY(), timeZone));
    }

    public static final String format(Instant instant, DateTimeFormat<DateTimeComponents> format, UtcOffsetJvm offset) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(format, "format");
        Intrinsics3.m34267g(offset, "offset");
        return DateTimeComponentsKt.format(format, new C93451(instant, offset));
    }

    public static /* synthetic */ String format$default(Instant instant, DateTimeFormat dateTimeFormat, UtcOffsetJvm utcOffsetJvm, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            utcOffsetJvm = UtcOffsetJvm.INSTANCE.getZERO();
        }
        return format(instant, dateTimeFormat, utcOffsetJvm);
    }

    public static final boolean isDistantFuture(Instant instant) {
        Intrinsics3.m34267g(instant, "<this>");
        return instant.compareTo(Instant.INSTANCE.getDISTANT_FUTURE()) >= 0;
    }

    public static final boolean isDistantPast(Instant instant) {
        Intrinsics3.m34267g(instant, "<this>");
        return instant.compareTo(Instant.INSTANCE.getDISTANT_PAST()) <= 0;
    }

    public static final Instant minus(Instant instant, DateTimePeriod period, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return period.getTotalNanoseconds() != Long.MIN_VALUE ? Instant2.plus(instant, DateTimePeriod4.buildDateTimePeriod(-period.getTotalMonths(), -period.getDays(), -period.getTotalNanoseconds()), timeZone) : plus(Instant2.plus(instant, DateTimePeriod4.buildDateTimePeriod(-period.getTotalMonths(), -period.getDays(), -(period.getTotalNanoseconds() + 1)), timeZone), 1, DateTimeUnit.INSTANCE.getNANOSECOND());
    }

    public static final int monthsUntil(Instant instant, Instant other, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(other, "other");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return math3.clampToInt(Instant2.until(instant, other, DateTimeUnit.INSTANCE.getMONTH(), timeZone));
    }

    public static final Instant plus(Instant instant, DateTimeUnit.TimeBased unit) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        return Instant2.plus(instant, 1L, unit);
    }

    public static final Instant toInstant(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return Instant.Companion.parse$default(Instant.INSTANCE, str, null, 2, null);
    }

    public static final long until(Instant instant, Instant other, DateTimeUnit.TimeBased unit) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(other, "other");
        Intrinsics3.m34267g(unit, "unit");
        try {
            return math3.multiplyAddAndDivide(other.getEpochSeconds() - instant.getEpochSeconds(), 1000000000L, other.getNanosecondsOfSecond() - instant.getNanosecondsOfSecond(), unit.getNanoseconds());
        } catch (ArithmeticException unused) {
            if (instant.compareTo(other) < 0) {
                return LocationRequestCompat.PASSIVE_INTERVAL;
            }
            return Long.MIN_VALUE;
        }
    }

    public static final int yearsUntil(Instant instant, Instant other, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(other, "other");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return math3.clampToInt(Instant2.until(instant, other, DateTimeUnit.INSTANCE.getYEAR(), timeZone));
    }

    public static final Instant plus(Instant instant, int i10, DateTimeUnit.TimeBased unit) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        return Instant2.plus(instant, i10, unit);
    }

    public static final DateTimePeriod minus(Instant instant, Instant other, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(other, "other");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return Instant2.periodUntil(other, instant, timeZone);
    }

    public static final Instant minus(Instant instant, DateTimeUnit unit, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return Instant2.plus(instant, -1, unit, timeZone);
    }

    public static final Instant minus(Instant instant, DateTimeUnit.TimeBased unit) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        return Instant2.plus(instant, -1L, unit);
    }

    public static final Instant minus(Instant instant, int i10, DateTimeUnit.TimeBased unit) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        return minus(instant, i10, unit);
    }

    public static final Instant minus(Instant instant, long j10, DateTimeUnit unit, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        Intrinsics3.m34267g(timeZone, "timeZone");
        if (j10 != Long.MIN_VALUE) {
            return Instant2.plus(instant, -j10, unit, timeZone);
        }
        return Instant2.plus(Instant2.plus(instant, -(j10 + 1), unit, timeZone), 1, unit, timeZone);
    }

    public static final Instant minus(Instant instant, long j10, DateTimeUnit.TimeBased unit) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(unit, "unit");
        if (j10 != Long.MIN_VALUE) {
            return Instant2.plus(instant, -j10, unit);
        }
        return plus(Instant2.plus(instant, -(j10 + 1), unit), 1, unit);
    }

    public static final long minus(Instant instant, Instant other, DateTimeUnit unit, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(other, "other");
        Intrinsics3.m34267g(unit, "unit");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return Instant2.until(other, instant, unit, timeZone);
    }

    public static final long minus(Instant instant, Instant other, DateTimeUnit.TimeBased unit) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(other, "other");
        Intrinsics3.m34267g(unit, "unit");
        return until(other, instant, unit);
    }
}
