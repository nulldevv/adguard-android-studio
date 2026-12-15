package lowered.kotlinx.datetime;

/** LocalDate.kt (kotlinx.datetime.LocalDateJvmKt) */
public final class LocalDateJvmKt {
    public static long maxEpochDay;
    public static long minEpochDay;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = api.java.time.LocalDate.MIN;
        l0 = ((api.java.time.LocalDate) o0).toEpochDay();
        api.kotlinx.datetime.LocalDateJvmKt.minEpochDay = l0;
        o0 = api.java.time.LocalDate.MAX;
        l0 = ((api.java.time.LocalDate) o0).toEpochDay();
        api.kotlinx.datetime.LocalDateJvmKt.maxEpochDay = l0;
        return;
    }

    /** daysUntil(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/LocalDate;)I */
    public static int daysUntil(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long lA0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
        arg2 = ((api.kotlinx.datetime.LocalDate) arg2).getValue();
        o0 = api.java.time.temporal.ChronoUnit.DAYS;
        lA0 = ((api.java.time.LocalDate) arg1).until(arg2, o0);
        iA0 = api.kotlinx.datetime.internal.MathKt.clampToInt(lA0);
        return iA0;
    }

    /** minus(Lkotlinx/datetime/LocalDate;ILkotlinx/datetime/DateTimeUnit$DateBased;)Lkotlinx/datetime/LocalDate; */
    public static Object minus(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        l0 = (long) arg2;
        l0 = -l0;
        arg1 = api.kotlinx.datetime.LocalDateJvmKt.plus(arg1, l0, arg3);
        return arg1;
    }

    /** monthsUntil(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/LocalDate;)I */
    public static int monthsUntil(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long lA0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
        arg2 = ((api.kotlinx.datetime.LocalDate) arg2).getValue();
        o0 = api.java.time.temporal.ChronoUnit.MONTHS;
        lA0 = ((api.java.time.LocalDate) arg1).until(arg2, o0);
        iA0 = api.kotlinx.datetime.internal.MathKt.clampToInt(lA0);
        return iA0;
    }

    /** ofEpochDayChecked(J)Ljava/time/LocalDate; */
    public static Object ofEpochDayChecked(long epochDay) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.kotlinx.datetime.LocalDateJvmKt.minEpochDay;
                    l2 = api.kotlinx.datetime.LocalDateJvmKt.maxEpochDay;
                    i2 = Long.compare(epochDay, l2);
                    if (i2 > 0) { block = 3; continue; }
                case 1:
                    i0 = Long.compare(l0, epochDay);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    oA0 = api.java.time.LocalDate.ofEpochDay(epochDay);
                    oA1 = "ofEpochDay(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA0, oA1);
                    return oA0;
                case 3:
                    o0 = api.java.time.DateTimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The resulting day ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(epochDay);
                    oA0 = " is out of supported LocalDate range.";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.time.DateTimeException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** periodUntil(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/LocalDate;)Lkotlinx/datetime/DatePeriod; */
    public static Object periodUntil(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
                    o1 = ((api.kotlinx.datetime.LocalDate) arg2).getValue();
                    o2 = api.java.time.temporal.ChronoUnit.MONTHS;
                    l2 = ((api.java.time.LocalDate) o0).until(o1, o2);
                    o0 = ((api.java.time.LocalDate) o0).plusMonths(l2);
                    o4 = "plusMonths(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    o4 = api.java.time.temporal.ChronoUnit.DAYS;
                    l0 = ((api.java.time.LocalDate) o0).until(o1, o4);
                    l4 = 2147483647L;
                    i4 = Long.compare(l2, l4);
                    if (i4 > 0) { block = 3; continue; }
                case 1:
                    l4 = -2147483648L;
                    i4 = Long.compare(l2, l4);
                    if (i4 < 0) { block = 3; continue; }
                case 2:
                    arg1 = api.kotlinx.datetime.DatePeriod.$allocate();
                    iA1 = (int) l2;
                    i0 = (int) l0;
                    ((api.kotlinx.datetime.DatePeriod) arg1).$init(iA1, i0);
                    return arg1;
                case 3:
                    o0 = api.kotlinx.datetime.DateTimeArithmeticException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The number of months between ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " and ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg1 = " does not fit in an Int";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.kotlinx.datetime.DateTimeArithmeticException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** plus(Lkotlinx/datetime/LocalDate;ILkotlinx/datetime/DateTimeUnit$DateBased;)Lkotlinx/datetime/LocalDate; */
    public static Object plus(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        l0 = (long) arg2;
        arg1 = api.kotlinx.datetime.LocalDateJvmKt.plus(arg1, l0, arg3);
        return arg1;
    }

    /** plus(Lkotlinx/datetime/LocalDate;JLkotlinx/datetime/DateTimeUnit$DateBased;)Lkotlinx/datetime/LocalDate; */
    public static Object plus2(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                case 1:
                    try {
                        i0 = (arg3 instanceof api.kotlinx.datetime.DateTimeUnit$DayBased ? 1 : 0);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = arg3;
                        o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.DateTimeUnit$DayBased.class);
                        i0 = ((api.kotlinx.datetime.DateTimeUnit$DayBased) o0).getDays();
                        l0 = (long) i0;
                        l0 = api.kotlinx.datetime.internal.MathJvmKt.safeMultiply(arg2, l0);
                        o2 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
                        l2 = ((api.java.time.LocalDate) o2).toEpochDay();
                        l0 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(l2, l0);
                        o0 = api.kotlinx.datetime.LocalDateJvmKt.ofEpochDayChecked(l0);
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = (arg3 instanceof api.kotlinx.datetime.DateTimeUnit$MonthBased ? 1 : 0);
                        if (i0 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
                        o1 = arg3;
                        o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.DateTimeUnit$MonthBased.class);
                        i1 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) o1).getMonths();
                        l1 = (long) i1;
                        l1 = api.kotlinx.datetime.internal.MathJvmKt.safeMultiply(arg2, l1);
                        o0 = ((api.java.time.LocalDate) o0).plusMonths(l1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o1 = api.kotlinx.datetime.LocalDate.$allocate();
                        ((api.kotlinx.datetime.LocalDate) o1).$init(o0);
                        return o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                        ((api.e7.NoWhenBranchMatchedException) o0).$init();
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    i1 = (o0 instanceof api.java.time.DateTimeException ? 1 : 0);
                    if (i1 != 0) { block = 11; continue; }
                case 9:
                    i1 = (o0 instanceof api.java.lang.ArithmeticException ? 1 : 0);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    throw (Throwable) o0;
                case 11:
                    o1 = api.kotlinx.datetime.DateTimeArithmeticException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The result of adding ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    oA1 = " of ";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append$2(arg3);
                    oA1 = " to ";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = " is out of LocalDate range.";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlinx.datetime.DateTimeArithmeticException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** plus(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/DatePeriod;)Lkotlinx/datetime/LocalDate; */
    public static Object plus3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "period";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                case 1:
                    try {
                        o0 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
                        i1 = ((api.kotlinx.datetime.DatePeriod) arg2).getTotalMonths();
                        if (i1 == 0) { block = 3; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.kotlinx.datetime.DatePeriod) arg2).getTotalMonths();
                        l1 = (long) i1;
                        o0 = ((api.java.time.LocalDate) o0).plusMonths(l1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.kotlinx.datetime.DatePeriod) arg2).getDays();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        iA1 = ((api.kotlinx.datetime.DatePeriod) arg2).getDays();
                        l1 = (long) iA1;
                        o0 = ((api.java.time.LocalDate) o0).plusDays(l1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg2 = api.kotlinx.datetime.LocalDate.$allocate();
                        ((api.kotlinx.datetime.LocalDate) arg2).$init(o0);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg2;
                case 7:
                    arg2 = api.kotlinx.datetime.DateTimeArithmeticException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The result of adding ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " to ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " is out of LocalDate range.";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlinx.datetime.DateTimeArithmeticException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** plus(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/DateTimeUnit$DateBased;)Lkotlinx/datetime/LocalDate; */
    public static Object plus4(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        l0 = 1L;
        arg1 = api.kotlinx.datetime.LocalDateJvmKt.plus(arg1, l0, arg2);
        return arg1;
    }

    /** until(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/DateTimeUnit$DateBased;)I */
    public static int until(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA2 = 0;
        long l0 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = (arg3 instanceof api.kotlinx.datetime.DateTimeUnit$MonthBased ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
                    arg2 = ((api.kotlinx.datetime.LocalDate) arg2).getValue();
                    o0 = api.java.time.temporal.ChronoUnit.MONTHS;
                    lA0 = ((api.java.time.LocalDate) arg1).until(arg2, o0);
                    arg3 = bridge.Runtime.cast(arg3, api.kotlinx.datetime.DateTimeUnit$MonthBased.class);
                    iA2 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) arg3).getMonths();
                    l0 = (long) iA2;
                    lA0 = lA0 / l0;
                    iA0 = api.kotlinx.datetime.internal.MathKt.clampToInt(lA0);
                    block = 4; continue;
                case 2:
                    i0 = (arg3 instanceof api.kotlinx.datetime.DateTimeUnit$DayBased ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
                    arg2 = ((api.kotlinx.datetime.LocalDate) arg2).getValue();
                    o0 = api.java.time.temporal.ChronoUnit.DAYS;
                    lA0 = ((api.java.time.LocalDate) arg1).until(arg2, o0);
                    arg3 = bridge.Runtime.cast(arg3, api.kotlinx.datetime.DateTimeUnit$DayBased.class);
                    iA2 = ((api.kotlinx.datetime.DateTimeUnit$DayBased) arg3).getDays();
                    l0 = (long) iA2;
                    lA0 = lA0 / l0;
                    iA0 = api.kotlinx.datetime.internal.MathKt.clampToInt(lA0);
                case 4:
                    return iA0;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** yearsUntil(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/LocalDate;)I */
    public static int yearsUntil(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long lA0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
        arg2 = ((api.kotlinx.datetime.LocalDate) arg2).getValue();
        o0 = api.java.time.temporal.ChronoUnit.YEARS;
        lA0 = ((api.java.time.LocalDate) arg1).until(arg2, o0);
        iA0 = api.kotlinx.datetime.internal.MathKt.clampToInt(lA0);
        return iA0;
    }
}
