package kotlinx.datetime;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.location.LocationRequestCompat;
import kotlinx.datetime.format.DateTimeComponents;
import kotlinx.datetime.format.DateTimeComponentsKt;
import kotlinx.datetime.format.DateTimeFormat;
import kotlinx.datetime.internal.math3;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.InstantKt, reason: use source file name */
/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001a\u0010\b\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f\u001a\"\u0010\r\u001a\u00020\u000e*\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u001a\u001a\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016\u001a\"\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f\u001a\u001a\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u001a\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\f\u001a\u001c\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0007\u001a\u0014\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0007\u001a\"\u0010\u0013\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f\u001a\u001a\u0010\u0013\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u001a\u0010\u0013\u001a\u00020\u0019*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f\u001a\u001a\u0010\u001a\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f\u001a\u001a\u0010\u001b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u0014\u0010\u001b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0007\u001a\f\u0010\u001c\u001a\u00020\u0005*\u00020\u000eH\u0007\u001a\u001a\u0010\u001d\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u001a\u0010\u001e\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0015\u0010\u0003\u001a\u00020\u0004*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006\"\u0015\u0010\u0007\u001a\u00020\u0004*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006¨\u0006\u001f"}, m19802d2 = {"DISTANT_FUTURE_SECONDS", "", "DISTANT_PAST_SECONDS", "isDistantFuture", "", "Lkotlinx/datetime/Instant;", "(Lkotlinx/datetime/Instant;)Z", "isDistantPast", "daysUntil", "", "other", "timeZone", "Lkotlinx/datetime/TimeZone;", "format", "", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/format/DateTimeComponents;", TypedValues.Cycle.S_WAVE_OFFSET, "Lkotlinx/datetime/UtcOffset;", "minus", "value", "unit", "Lkotlinx/datetime/DateTimeUnit$TimeBased;", "Lkotlinx/datetime/DateTimeUnit;", TypedValues.Cycle.S_WAVE_PERIOD, "Lkotlinx/datetime/DateTimePeriod;", "monthsUntil", "plus", "toInstant", "until", "yearsUntil", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class Instant3 {
    public static final long DISTANT_FUTURE_SECONDS = 3093527980800L;
    public static final long DISTANT_PAST_SECONDS = -3217862419201L;

    /* JADX INFO: renamed from: kotlinx.datetime.InstantKt$format$1 */
    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64461 extends Lambda implements Function1<DateTimeComponents, Unit> {
        final /* synthetic */ Instant $instant;
        final /* synthetic */ UtcOffsetJvm $offset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C64461(Instant instant, UtcOffsetJvm utcOffsetJvm) {
            super(1);
            this.$instant = instant;
            this.$offset = utcOffsetJvm;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeComponents dateTimeComponents) {
            invoke2(dateTimeComponents);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeComponents format) {
            Intrinsics.m19859f(format, "$this$format");
            format.setDateTimeOffset(this.$instant, this.$offset);
        }
    }

    public static final int daysUntil(Instant instant, Instant other, TimeZoneJvm2 timeZone) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(other, "other");
        Intrinsics.m19859f(timeZone, "timeZone");
        return math3.clampToInt(Instant2.until(instant, other, DateTimeUnit.INSTANCE.getDAY(), timeZone));
    }

    public static final String format(Instant instant, DateTimeFormat<DateTimeComponents> format, UtcOffsetJvm offset) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(format, "format");
        Intrinsics.m19859f(offset, "offset");
        return DateTimeComponentsKt.format(format, new C64461(instant, offset));
    }

    public static /* synthetic */ String format$default(Instant instant, DateTimeFormat dateTimeFormat, UtcOffsetJvm utcOffsetJvm, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            utcOffsetJvm = UtcOffsetJvm.INSTANCE.getZERO();
        }
        return format(instant, dateTimeFormat, utcOffsetJvm);
    }

    public static final boolean isDistantFuture(Instant instant) {
        Intrinsics.m19859f(instant, "<this>");
        return instant.compareTo(Instant.INSTANCE.getDISTANT_FUTURE()) >= 0;
    }

    public static final boolean isDistantPast(Instant instant) {
        Intrinsics.m19859f(instant, "<this>");
        return instant.compareTo(Instant.INSTANCE.getDISTANT_PAST()) <= 0;
    }

    public static final Instant minus(Instant instant, DateTimePeriod period, TimeZoneJvm2 timeZone) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(period, "period");
        Intrinsics.m19859f(timeZone, "timeZone");
        return period.getTotalNanoseconds() != Long.MIN_VALUE ? Instant2.plus(instant, DateTimePeriod4.buildDateTimePeriod(-period.getTotalMonths(), -period.getDays(), -period.getTotalNanoseconds()), timeZone) : plus(Instant2.plus(instant, DateTimePeriod4.buildDateTimePeriod(-period.getTotalMonths(), -period.getDays(), -(period.getTotalNanoseconds() + 1)), timeZone), 1, DateTimeUnit.INSTANCE.getNANOSECOND());
    }

    public static final int monthsUntil(Instant instant, Instant other, TimeZoneJvm2 timeZone) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(other, "other");
        Intrinsics.m19859f(timeZone, "timeZone");
        return math3.clampToInt(Instant2.until(instant, other, DateTimeUnit.INSTANCE.getMONTH(), timeZone));
    }

    public static final Instant plus(Instant instant, DateTimeUnit.TimeBased unit) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(unit, "unit");
        return Instant2.plus(instant, 1L, unit);
    }

    public static final Instant toInstant(String str) {
        Intrinsics.m19859f(str, "<this>");
        return Instant.Companion.parse$default(Instant.INSTANCE, str, null, 2, null);
    }

    public static final long until(Instant instant, Instant other, DateTimeUnit.TimeBased unit) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(other, "other");
        Intrinsics.m19859f(unit, "unit");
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
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(other, "other");
        Intrinsics.m19859f(timeZone, "timeZone");
        return math3.clampToInt(Instant2.until(instant, other, DateTimeUnit.INSTANCE.getYEAR(), timeZone));
    }

    public static final Instant plus(Instant instant, int i9, DateTimeUnit.TimeBased unit) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(unit, "unit");
        return Instant2.plus(instant, i9, unit);
    }

    public static final DateTimePeriod minus(Instant instant, Instant other, TimeZoneJvm2 timeZone) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(other, "other");
        Intrinsics.m19859f(timeZone, "timeZone");
        return Instant2.periodUntil(other, instant, timeZone);
    }

    public static final Instant minus(Instant instant, DateTimeUnit unit, TimeZoneJvm2 timeZone) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(unit, "unit");
        Intrinsics.m19859f(timeZone, "timeZone");
        return Instant2.plus(instant, -1, unit, timeZone);
    }

    public static final Instant minus(Instant instant, DateTimeUnit.TimeBased unit) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(unit, "unit");
        return Instant2.plus(instant, -1L, unit);
    }

    public static final Instant minus(Instant instant, int i9, DateTimeUnit.TimeBased unit) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(unit, "unit");
        return minus(instant, i9, unit);
    }

    public static final Instant minus(Instant instant, long j9, DateTimeUnit unit, TimeZoneJvm2 timeZone) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(unit, "unit");
        Intrinsics.m19859f(timeZone, "timeZone");
        if (j9 != Long.MIN_VALUE) {
            return Instant2.plus(instant, -j9, unit, timeZone);
        }
        return Instant2.plus(Instant2.plus(instant, -(j9 + 1), unit, timeZone), 1, unit, timeZone);
    }

    public static final Instant minus(Instant instant, long j9, DateTimeUnit.TimeBased unit) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(unit, "unit");
        if (j9 != Long.MIN_VALUE) {
            return Instant2.plus(instant, -j9, unit);
        }
        return plus(Instant2.plus(instant, -(j9 + 1), unit), 1, unit);
    }

    public static final long minus(Instant instant, Instant other, DateTimeUnit unit, TimeZoneJvm2 timeZone) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(other, "other");
        Intrinsics.m19859f(unit, "unit");
        Intrinsics.m19859f(timeZone, "timeZone");
        return Instant2.until(other, instant, unit, timeZone);
    }

    public static final long minus(Instant instant, Instant other, DateTimeUnit.TimeBased unit) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(other, "other");
        Intrinsics.m19859f(unit, "unit");
        return until(other, instant, unit);
    }
}
