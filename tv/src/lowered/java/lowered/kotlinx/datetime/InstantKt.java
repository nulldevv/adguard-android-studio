package lowered.kotlinx.datetime;

/** Instant.kt (kotlinx.datetime.InstantKt) */
public final class InstantKt {
    public static final long DISTANT_FUTURE_SECONDS = 3093527980800L;
    public static final long DISTANT_PAST_SECONDS = -3217862419201L;

    /** daysUntil(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/TimeZone;)I */
    public static int daysUntil(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long lA0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.kotlinx.datetime.DateTimeUnit.Companion;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$Companion) o0).getDAY();
        lA0 = api.kotlinx.datetime.InstantJvmKt.until(arg1, arg2, o0, arg3);
        iA0 = api.kotlinx.datetime.internal.MathKt.clampToInt(lA0);
        return iA0;
    }

    /** format(Lkotlinx/datetime/Instant;Lkotlinx/datetime/format/DateTimeFormat;Lkotlinx/datetime/UtcOffset;)Ljava/lang/String; */
    public static Object format(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "format";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "offset";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.kotlinx.datetime.InstantKt$format$1.$allocate();
        ((api.kotlinx.datetime.InstantKt$format$1) o0).$init(arg1, arg3);
        arg1 = api.kotlinx.datetime.format.DateTimeComponentsKt.format(arg2, o0);
        return arg1;
    }

    /** format$default(Lkotlinx/datetime/Instant;Lkotlinx/datetime/format/DateTimeFormat;Lkotlinx/datetime/UtcOffset;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object format$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.kotlinx.datetime.UtcOffset.Companion;
                    arg3 = ((api.kotlinx.datetime.UtcOffset$Companion) arg3).getZERO();
                case 2:
                    arg1 = api.kotlinx.datetime.InstantKt.format(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** isDistantFuture(Lkotlinx/datetime/Instant;)Z */
    public static int isDistantFuture(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.kotlinx.datetime.Instant.Companion;
                    o0 = ((api.kotlinx.datetime.Instant$Companion) o0).getDISTANT_FUTURE();
                    iA0 = ((api.kotlinx.datetime.Instant) arg1).compareTo(o0);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isDistantPast(Lkotlinx/datetime/Instant;)Z */
    public static int isDistantPast(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.kotlinx.datetime.Instant.Companion;
                    o0 = ((api.kotlinx.datetime.Instant$Companion) o0).getDISTANT_PAST();
                    iA0 = ((api.kotlinx.datetime.Instant) arg1).compareTo(o0);
                    if (iA0 > 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** minus(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/DateTimeUnit$TimeBased;)J */
    public static long minus(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        long lA0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        lA0 = api.kotlinx.datetime.InstantKt.until(arg2, arg1, arg3);
        return lA0;
    }

    /** minus(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/DateTimeUnit;Lkotlinx/datetime/TimeZone;)J */
    public static long minus2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        long lA0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        lA0 = api.kotlinx.datetime.InstantJvmKt.until(arg2, arg1, arg3, arg4);
        return lA0;
    }

    /** minus(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/DateTimePeriod; */
    public static Object minus3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        arg1 = api.kotlinx.datetime.InstantJvmKt.periodUntil(arg2, arg1, arg3);
        return arg1;
    }

    /** minus(Lkotlinx/datetime/Instant;ILkotlinx/datetime/DateTimeUnit$TimeBased;)Lkotlinx/datetime/Instant; */
    public static Object minus4(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        l0 = (long) arg2;
        arg1 = api.kotlinx.datetime.InstantKt.minus(arg1, l0, arg3);
        return arg1;
    }

    /** minus(Lkotlinx/datetime/Instant;JLkotlinx/datetime/DateTimeUnit$TimeBased;)Lkotlinx/datetime/Instant; */
    public static Object minus5(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    l0 = -9223372036854775808L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = -arg2;
                    arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    l0 = 1L;
                    arg2 = arg2 + l0;
                    arg2 = -arg2;
                    arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, arg2, arg3);
                    iA1 = 1;
                    arg1 = api.kotlinx.datetime.InstantKt.plus(arg1, iA1, arg3);
                case 3:
                    return arg1;
            }
        }
    }

    /** minus(Lkotlinx/datetime/Instant;JLkotlinx/datetime/DateTimeUnit;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant; */
    public static Object minus6(Object arg1, long arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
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
                    l0 = -9223372036854775808L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = -arg2;
                    arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, arg2, arg3, arg4);
                    block = 3; continue;
                case 2:
                    l0 = 1L;
                    arg2 = arg2 + l0;
                    arg2 = -arg2;
                    arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, arg2, arg3, arg4);
                    iA1 = 1;
                    arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, iA1, arg3, arg4);
                case 3:
                    return arg1;
            }
        }
    }

    /** minus(Lkotlinx/datetime/Instant;Lkotlinx/datetime/DateTimePeriod;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant; */
    public static Object minus7(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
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
                    l0 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalNanoseconds();
                    l2 = -9223372036854775808L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalMonths();
                    i0 = -i0;
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getDays();
                    i1 = -i1;
                    l2 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalNanoseconds();
                    l2 = -l2;
                    arg2 = api.kotlinx.datetime.DateTimePeriodKt.buildDateTimePeriod(i0, i1, l2);
                    arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    i0 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalMonths();
                    i0 = -i0;
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getDays();
                    i1 = -i1;
                    l2 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalNanoseconds();
                    l4 = 1L;
                    l2 = l2 + l4;
                    l2 = -l2;
                    arg2 = api.kotlinx.datetime.DateTimePeriodKt.buildDateTimePeriod(i0, i1, l2);
                    arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, arg2, arg3);
                    arg2 = api.kotlinx.datetime.DateTimeUnit.Companion;
                    arg2 = ((api.kotlinx.datetime.DateTimeUnit$Companion) arg2).getNANOSECOND();
                    iA2 = 1;
                    arg1 = api.kotlinx.datetime.InstantKt.plus(arg1, iA2, arg2);
                case 3:
                    return arg1;
            }
        }
    }

    /** minus(Lkotlinx/datetime/Instant;Lkotlinx/datetime/DateTimeUnit$TimeBased;)Lkotlinx/datetime/Instant; */
    public static Object minus8(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        l0 = -1L;
        arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, l0, arg2);
        return arg1;
    }

    /** minus(Lkotlinx/datetime/Instant;Lkotlinx/datetime/DateTimeUnit;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant; */
    public static Object minus9(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        i0 = -1;
        arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, i0, arg2, arg3);
        return arg1;
    }

    /** monthsUntil(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/TimeZone;)I */
    public static int monthsUntil(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long lA0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.kotlinx.datetime.DateTimeUnit.Companion;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$Companion) o0).getMONTH();
        lA0 = api.kotlinx.datetime.InstantJvmKt.until(arg1, arg2, o0, arg3);
        iA0 = api.kotlinx.datetime.internal.MathKt.clampToInt(lA0);
        return iA0;
    }

    /** plus(Lkotlinx/datetime/Instant;ILkotlinx/datetime/DateTimeUnit$TimeBased;)Lkotlinx/datetime/Instant; */
    public static Object plus(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        l0 = (long) arg2;
        arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, l0, arg3);
        return arg1;
    }

    /** plus(Lkotlinx/datetime/Instant;Lkotlinx/datetime/DateTimeUnit$TimeBased;)Lkotlinx/datetime/Instant; */
    public static Object plus2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        l0 = 1L;
        arg1 = api.kotlinx.datetime.InstantJvmKt.plus(arg1, l0, arg2);
        return arg1;
    }

    /** toInstant(Ljava/lang/String;)Lkotlinx/datetime/Instant; */
    public static Object toInstant(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.kotlinx.datetime.Instant.Companion;
        i1 = 0;
        o1 = null;
        i2 = 2;
        arg1 = api.kotlinx.datetime.Instant$Companion.parse$default(o0, arg1, o1, i2, o1);
        return arg1;
    }

    /** until(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/DateTimeUnit$TimeBased;)J */
    public static long until(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, lA0 = 0L;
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
                case 1:
                    try {
                        l0 = ((api.kotlinx.datetime.Instant) arg2).getEpochSeconds();
                        l2 = ((api.kotlinx.datetime.Instant) arg1).getEpochSeconds();
                        l4 = l0 - l2;
                        i0 = ((api.kotlinx.datetime.Instant) arg2).getNanosecondsOfSecond();
                        i1 = ((api.kotlinx.datetime.Instant) arg1).getNanosecondsOfSecond();
                        i0 = i0 - i1;
                        l8 = (long) i0;
                        l10 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) arg3).getNanoseconds();
                        l6 = 1000000000L;
                        lA0 = api.kotlinx.datetime.internal.MathKt.multiplyAddAndDivide(l4, l6, l8, l10);
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    iA0 = ((api.kotlinx.datetime.Instant) arg1).compareTo(arg2);
                    if (iA0 >= 0) { block = 5; continue; }
                case 4:
                    lA0 = 9223372036854775807L;
                    block = 6; continue;
                case 5:
                    lA0 = -9223372036854775808L;
                case 6:
                    return lA0;
            }
        }
    }

    /** yearsUntil(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/TimeZone;)I */
    public static int yearsUntil(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long lA0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.kotlinx.datetime.DateTimeUnit.Companion;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$Companion) o0).getYEAR();
        lA0 = api.kotlinx.datetime.InstantJvmKt.until(arg1, arg2, o0, arg3);
        iA0 = api.kotlinx.datetime.internal.MathKt.clampToInt(lA0);
        return iA0;
    }
}
