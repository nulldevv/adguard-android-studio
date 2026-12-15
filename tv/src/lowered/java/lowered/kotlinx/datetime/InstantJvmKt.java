package lowered.kotlinx.datetime;

/** Instant.kt (kotlinx.datetime.InstantJvmKt) */
public final class InstantJvmKt {

    /** atZone(Lkotlinx/datetime/Instant;Lkotlinx/datetime/TimeZone;)Ljava/time/ZonedDateTime; */
    public static Object atZone(Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.kotlinx.datetime.Instant) arg1).getValue();
                        arg2 = ((api.kotlinx.datetime.TimeZone) arg2).getZoneId();
                        arg1 = ((api.java.time.Instant) arg1).atZone(arg2);
                        api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg2 = api.kotlinx.datetime.DateTimeArithmeticException.$allocate();
                    ((api.kotlinx.datetime.DateTimeArithmeticException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** minus(Lkotlinx/datetime/Instant;ILkotlinx/datetime/DateTimeUnit;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant; */
    public static Object minus(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        l0 = (long) arg2;
        l0 = -l0;
        arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, l0, arg3, arg4);
        return arg1;
    }

    /** periodUntil(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/DateTimePeriod; */
    public static Object periodUntil(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int iA0 = 0, iA1 = 0, iA2 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "timeZone";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.kotlinx.datetime.InstantJvmKt.atZone(arg1, arg3);
                    arg3 = api.kotlinx.datetime.InstantJvmKt.atZone(arg2, arg3);
                    o1 = api.java.time.temporal.ChronoUnit.MONTHS;
                    l1 = ((api.java.time.ZonedDateTime) o0).until(arg3, o1);
                    o0 = ((api.java.time.ZonedDateTime) o0).plusMonths(l1);
                    o3 = "plusMonths(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o3);
                    o3 = api.java.time.temporal.ChronoUnit.DAYS;
                    l3 = ((api.java.time.ZonedDateTime) o0).until(arg3, o3);
                    o0 = ((api.java.time.ZonedDateTime) o0).plusDays(l3);
                    o5 = "plusDays(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o5);
                    o5 = api.java.time.temporal.ChronoUnit.NANOS;
                    l5 = ((api.java.time.ZonedDateTime) o0).until(arg3, o5);
                    l7 = 2147483647L;
                    iA2 = Long.compare(l1, l7);
                    if (iA2 > 0) { block = 3; continue; }
                case 1:
                    l7 = -2147483648L;
                    iA2 = Long.compare(l1, l7);
                    if (iA2 < 0) { block = 3; continue; }
                case 2:
                    iA0 = (int) l1;
                    iA1 = (int) l3;
                    arg1 = api.kotlinx.datetime.DateTimePeriodKt.buildDateTimePeriod(iA0, iA1, l5);
                    return arg1;
                case 3:
                    arg3 = api.kotlinx.datetime.DateTimeArithmeticException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The number of months between ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " and ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg1 = " does not fit in an Int";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlinx.datetime.DateTimeArithmeticException) arg3).$init$2(arg1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** plus(Lkotlinx/datetime/Instant;ILkotlinx/datetime/DateTimeUnit;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant; */
    public static Object plus(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        l0 = (long) arg2;
        arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, l0, arg3, arg4);
        return arg1;
    }

    /** plus(Lkotlinx/datetime/Instant;JLkotlinx/datetime/DateTimeUnit$TimeBased;)Lkotlinx/datetime/Instant; */
    public static Object plus2(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA3 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                case 1:
                    try {
                        l3 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) arg3).getNanoseconds();
                        l5 = 1000000000L;
                        l1 = arg2;
                        arg3 = api.kotlinx.datetime.internal.MathKt.multiplyAndDivide(l1, l3, l5);
                        l0 = ((api.kotlinx.datetime.internal.DivRemResult) arg3).component1();
                        l2 = ((api.kotlinx.datetime.internal.DivRemResult) arg3).component2();
                        arg3 = api.kotlinx.datetime.Instant.$allocate();
                        arg1 = ((api.kotlinx.datetime.Instant) arg1).getValue();
                        arg1 = ((api.java.time.Instant) arg1).plusSeconds(l0);
                        arg1 = ((api.java.time.Instant) arg1).plusNanos(l2);
                        o0 = "plusNanos(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                        ((api.kotlinx.datetime.Instant) arg3).$init(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 11; continue;
                case 3:
                    arg1 = caughtError;
                    iA3 = (arg1 instanceof api.java.time.DateTimeException ? 1 : 0);
                    if (iA3 != 0) { block = 7; continue; }
                case 4:
                    iA3 = (arg1 instanceof api.java.lang.ArithmeticException ? 1 : 0);
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    throw (Throwable) arg1;
                case 7:
                    l0 = 0L;
                    iA0 = Long.compare(arg2, l0);
                    if (iA0 <= 0) { block = 10; continue; }
                case 8:
                    arg1 = api.kotlinx.datetime.Instant.Companion;
                    arg1 = ((api.kotlinx.datetime.Instant$Companion) arg1).getMAX();
                case 9:
                    arg3 = arg1;
                    block = 11; continue;
                case 10:
                    arg1 = api.kotlinx.datetime.Instant.Companion;
                    arg1 = ((api.kotlinx.datetime.Instant$Companion) arg1).getMIN();
                    block = 9; continue;
                case 11:
                    return arg3;
            }
        }
    }

    /** plus(Lkotlinx/datetime/Instant;JLkotlinx/datetime/DateTimeUnit;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant; */
    public static Object plus3(Object arg1, long arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA4 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "timeZone";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                case 1:
                    try {
                        o0 = api.kotlinx.datetime.InstantJvmKt.atZone(arg1, arg4);
                        i1 = (arg3 instanceof api.kotlinx.datetime.DateTimeUnit$TimeBased ? 1 : 0);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = arg3;
                        o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.DateTimeUnit$TimeBased.class);
                        o0 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, arg2, o0);
                        o0 = ((api.kotlinx.datetime.Instant) o0).getValue();
                        arg4 = ((api.kotlinx.datetime.TimeZone) arg4).getZoneId();
                        ((api.java.time.Instant) o0).atZone(arg4);
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg4 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA4 = (arg3 instanceof api.kotlinx.datetime.DateTimeUnit$DayBased ? 1 : 0);
                        if (iA4 == 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg4 = arg3;
                        arg4 = bridge.Runtime.cast(arg4, api.kotlinx.datetime.DateTimeUnit$DayBased.class);
                        iA4 = ((api.kotlinx.datetime.DateTimeUnit$DayBased) arg4).getDays();
                        l1 = (long) iA4;
                        l1 = api.kotlinx.datetime.internal.MathJvmKt.safeMultiply(arg2, l1);
                        arg4 = ((api.java.time.ZonedDateTime) o0).plusDays(l1);
                        o0 = ((api.java.time.chrono.ChronoZonedDateTime) arg4).toInstant();
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        iA4 = (arg3 instanceof api.kotlinx.datetime.DateTimeUnit$MonthBased ? 1 : 0);
                        if (iA4 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        arg4 = arg3;
                        arg4 = bridge.Runtime.cast(arg4, api.kotlinx.datetime.DateTimeUnit$MonthBased.class);
                        iA4 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) arg4).getMonths();
                        l1 = (long) iA4;
                        l1 = api.kotlinx.datetime.internal.MathJvmKt.safeMultiply(arg2, l1);
                        arg4 = ((api.java.time.ZonedDateTime) o0).plusMonths(l1);
                        o0 = ((api.java.time.chrono.ChronoZonedDateTime) arg4).toInstant();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        arg4 = api.kotlinx.datetime.Instant.$allocate();
                        ((api.kotlinx.datetime.Instant) arg4).$init(o0);
                        return arg4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        arg4 = api.m6.NoWhenBranchMatchedException.$allocate();
                        ((api.m6.NoWhenBranchMatchedException) arg4).$init();
                        throw (Throwable) arg4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    i0 = (arg4 instanceof api.java.time.DateTimeException ? 1 : 0);
                    if (i0 != 0) { block = 13; continue; }
                case 11:
                    i0 = (arg4 instanceof api.java.lang.ArithmeticException ? 1 : 0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    throw (Throwable) arg4;
                case 13:
                    o0 = api.kotlinx.datetime.DateTimeArithmeticException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Instant ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " cannot be represented as local date when adding ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    iA0 = 32;
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    arg1 = " to it";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.kotlinx.datetime.DateTimeArithmeticException) o0).$init(arg1, arg4);
                    throw (Throwable) o0;
            }
        }
    }

    /** plus(Lkotlinx/datetime/Instant;Lkotlinx/datetime/DateTimePeriod;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant; */
    public static Object plus4(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "period";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "timeZone";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                case 1:
                    try {
                        arg1 = api.kotlinx.datetime.InstantJvmKt.atZone(arg1, arg3);
                        iA2 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalMonths();
                        if (iA2 == 0) { block = 4; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        iA2 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalMonths();
                        l0 = (long) iA2;
                        arg1 = ((api.java.time.ZonedDateTime) arg1).plusMonths(l0);
                        block = 4; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA2 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getDays();
                        if (iA2 == 0) { block = 6; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        iA2 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getDays();
                        l0 = (long) iA2;
                        arg1 = ((api.java.time.ZonedDateTime) arg1).plusDays(l0);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        l0 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalNanoseconds();
                        l2 = 0L;
                        iA2 = Long.compare(l0, l2);
                        if (iA2 == 0) { block = 8; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        lA1 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalNanoseconds();
                        arg1 = ((api.java.time.ZonedDateTime) arg1).plusNanos(lA1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.java.time.chrono.ChronoZonedDateTime) arg1).toInstant();
                        arg2 = api.kotlinx.datetime.Instant.$allocate();
                        ((api.kotlinx.datetime.Instant) arg2).$init(arg1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    return arg2;
                case 10:
                    arg2 = api.kotlinx.datetime.DateTimeArithmeticException.$allocate();
                    ((api.kotlinx.datetime.DateTimeArithmeticException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** plus(Lkotlinx/datetime/Instant;Lkotlinx/datetime/DateTimeUnit;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant; */
    public static Object plus5(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        l0 = 1L;
        arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, l0, arg2, arg3);
        return arg1;
    }

    /** until(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/DateTimeUnit;Lkotlinx/datetime/TimeZone;)J */
    public static long until(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0, iA2 = 0;
        long l0 = 0L, lA0 = 0L, lA2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "timeZone";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                case 1:
                    try {
                        o0 = api.kotlinx.datetime.InstantJvmKt.atZone(arg1, arg4);
                        arg4 = api.kotlinx.datetime.InstantJvmKt.atZone(arg2, arg4);
                        i1 = (arg3 instanceof api.kotlinx.datetime.DateTimeUnit$TimeBased ? 1 : 0);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        arg3 = bridge.Runtime.cast(arg3, api.kotlinx.datetime.DateTimeUnit$TimeBased.class);
                        lA0 = api.kotlinx.datetime.InstantKt.until(arg1, arg2, arg3);
                        block = 12; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        i1 = (arg3 instanceof api.kotlinx.datetime.DateTimeUnit$DayBased ? 1 : 0);
                        if (i1 == 0) { block = 6; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o1 = api.java.time.temporal.ChronoUnit.DAYS;
                        l0 = ((api.java.time.ZonedDateTime) o0).until(arg4, o1);
                        arg3 = bridge.Runtime.cast(arg3, api.kotlinx.datetime.DateTimeUnit$DayBased.class);
                        iA2 = ((api.kotlinx.datetime.DateTimeUnit$DayBased) arg3).getDays();
                        lA2 = (long) iA2;
                        lA0 = l0 / lA2;
                        block = 12; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i1 = (arg3 instanceof api.kotlinx.datetime.DateTimeUnit$MonthBased ? 1 : 0);
                        if (i1 == 0) { block = 8; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o1 = api.java.time.temporal.ChronoUnit.MONTHS;
                        l0 = ((api.java.time.ZonedDateTime) o0).until(arg4, o1);
                        arg3 = bridge.Runtime.cast(arg3, api.kotlinx.datetime.DateTimeUnit$MonthBased.class);
                        iA2 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) arg3).getMonths();
                        lA2 = (long) iA2;
                        lA0 = l0 / lA2;
                        block = 12; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        arg3 = api.m6.NoWhenBranchMatchedException.$allocate();
                        ((api.m6.NoWhenBranchMatchedException) arg3).$init();
                        throw (Throwable) arg3;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    arg1 = ((api.kotlinx.datetime.Instant) arg1).getValue();
                    arg2 = ((api.kotlinx.datetime.Instant) arg2).getValue();
                    iA0 = ((api.java.time.Instant) arg1).compareTo(arg2);
                    if (iA0 >= 0) { block = 11; continue; }
                case 10:
                    lA0 = 9223372036854775807L;
                    block = 12; continue;
                case 11:
                    lA0 = -9223372036854775808L;
                case 12:
                    return lA0;
                case 13:
                    arg2 = api.kotlinx.datetime.DateTimeArithmeticException.$allocate();
                    ((api.kotlinx.datetime.DateTimeArithmeticException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
