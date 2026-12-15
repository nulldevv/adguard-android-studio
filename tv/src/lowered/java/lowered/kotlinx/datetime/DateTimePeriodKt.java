package lowered.kotlinx.datetime;

/** DateTimePeriod.kt (kotlinx.datetime.DateTimePeriodKt) */
public final class DateTimePeriodKt {

    /** DateTimePeriod(IIIIIIJ)Lkotlinx/datetime/DateTimePeriod; */
    public static Object DateTimePeriod(int years, int months, int days, int hours, int minutes, int seconds, long nanoseconds) throws Throwable {
        Object oA0 = null;
        long lA3 = 0L;
        years = api.kotlinx.datetime.DateTimePeriodKt.totalMonths(years, months);
        lA3 = api.kotlinx.datetime.DateTimePeriodKt.totalNanoseconds(hours, minutes, seconds, nanoseconds);
        oA0 = api.kotlinx.datetime.DateTimePeriodKt.buildDateTimePeriod(years, days, lA3);
        return oA0;
    }

    /** DateTimePeriod$default(IIIIIIJILjava/lang/Object;)Lkotlinx/datetime/DateTimePeriod; */
    public static Object DateTimePeriod$default(int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, iA9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA9 = arg8 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA9 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                case 2:
                    iA9 = arg8 & 2;
                    if (iA9 == 0) { block = 4; continue; }
                case 3:
                    arg2 = i0;
                case 4:
                    iA9 = arg8 & 4;
                    if (iA9 == 0) { block = 6; continue; }
                case 5:
                    arg3 = i0;
                case 6:
                    iA9 = arg8 & 8;
                    if (iA9 == 0) { block = 8; continue; }
                case 7:
                    arg4 = i0;
                case 8:
                    iA9 = arg8 & 16;
                    if (iA9 == 0) { block = 10; continue; }
                case 9:
                    arg5 = i0;
                case 10:
                    iA9 = arg8 & 32;
                    if (iA9 == 0) { block = 12; continue; }
                case 11:
                    arg6 = i0;
                case 12:
                    arg8 = arg8 & 64;
                    if (arg8 == 0) { block = 14; continue; }
                case 13:
                    arg7 = 0L;
                case 14:
                    oA0 = api.kotlinx.datetime.DateTimePeriodKt.DateTimePeriod(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
                    return oA0;
            }
        }
    }

    /** access$totalMonths(II)I */
    public static int access$totalMonths(int arg1, int arg2) throws Throwable {
        arg1 = api.kotlinx.datetime.DateTimePeriodKt.totalMonths(arg1, arg2);
        return arg1;
    }

    /** buildDateTimePeriod(IIJ)Lkotlinx/datetime/DateTimePeriod; */
    public static Object buildDateTimePeriod(int totalMonths, int days, long totalNanoseconds) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(totalNanoseconds, l0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.kotlinx.datetime.DateTimePeriodImpl.$allocate();
                    ((api.kotlinx.datetime.DateTimePeriodImpl) o0).$init(totalMonths, days, totalNanoseconds);
                    block = 3; continue;
                case 2:
                    o0 = api.kotlinx.datetime.DatePeriod.$allocate();
                    ((api.kotlinx.datetime.DatePeriod) o0).$init(totalMonths, days);
                case 3:
                    return o0;
            }
        }
    }

    /** buildDateTimePeriod$default(IIJILjava/lang/Object;)Lkotlinx/datetime/DateTimePeriod; */
    public static Object buildDateTimePeriod$default(int arg1, int arg2, long arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg2 = i0;
                case 4:
                    oA0 = api.kotlinx.datetime.DateTimePeriodKt.buildDateTimePeriod(arg1, arg2, arg3);
                    return oA0;
            }
        }
    }

    /** plus(Lkotlinx/datetime/DatePeriod;Lkotlinx/datetime/DatePeriod;)Lkotlinx/datetime/DatePeriod; */
    public static Object plus(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.kotlinx.datetime.DatePeriod.$allocate();
        i1 = ((api.kotlinx.datetime.DatePeriod) arg1).getTotalMonths();
        i2 = ((api.kotlinx.datetime.DatePeriod) arg2).getTotalMonths();
        i1 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(i1, i2);
        iA0 = ((api.kotlinx.datetime.DatePeriod) arg1).getDays();
        iA1 = ((api.kotlinx.datetime.DatePeriod) arg2).getDays();
        iA0 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(iA0, iA1);
        ((api.kotlinx.datetime.DatePeriod) o0).$init(i1, iA0);
        return o0;
    }

    /** plus(Lkotlinx/datetime/DateTimePeriod;Lkotlinx/datetime/DateTimePeriod;)Lkotlinx/datetime/DateTimePeriod; */
    public static Object plus2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L, lA0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = ((api.kotlinx.datetime.DateTimePeriod) arg1).getTotalMonths();
        i1 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalMonths();
        i0 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(i0, i1);
        i1 = ((api.kotlinx.datetime.DateTimePeriod) arg1).getDays();
        i2 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getDays();
        i1 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(i1, i2);
        l2 = ((api.kotlinx.datetime.DateTimePeriod) arg1).getTotalNanoseconds();
        lA0 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getTotalNanoseconds();
        lA0 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(l2, lA0);
        arg1 = api.kotlinx.datetime.DateTimePeriodKt.buildDateTimePeriod(i0, i1, lA0);
        return arg1;
    }

    /** toDatePeriod(Ljava/lang/String;)Lkotlinx/datetime/DatePeriod; */
    public static Object toDatePeriod(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.kotlinx.datetime.DatePeriod.Companion;
        arg1 = ((api.kotlinx.datetime.DatePeriod$Companion) o0).parse(arg1);
        return arg1;
    }

    /** toDateTimePeriod(Ljava/lang/String;)Lkotlinx/datetime/DateTimePeriod; */
    public static Object toDateTimePeriod(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.kotlinx.datetime.DateTimePeriod.Companion;
        arg1 = ((api.kotlinx.datetime.DateTimePeriod$Companion) o0).parse(arg1);
        return arg1;
    }

    /** toDateTimePeriod-LRDsOJo(J)Lkotlinx/datetime/DateTimePeriod; */
    public static Object toDateTimePeriod2(long arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, oA0 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        long l2 = 0L;
        l2 = api.W7.Duration$b.getInWholeNanoseconds(arg1);
        i4 = 3;
        i5 = 0;
        o5 = null;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        oA0 = api.kotlinx.datetime.DateTimePeriodKt.buildDateTimePeriod$default(i0, i1, l2, i4, o5);
        return oA0;
    }

    /** totalMonths(II)I */
    public static int totalMonths(int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = (long) arg1;
                    i2 = 12;
                    l2 = (long) i2;
                    l0 = l0 * l2;
                    l2 = (long) arg2;
                    l0 = l0 + l2;
                    l2 = -2147483648L;
                    i2 = Long.compare(l2, l0);
                    if (i2 > 0) { block = 3; continue; }
                case 1:
                    l2 = 2147483647L;
                    i2 = Long.compare(l0, l2);
                    if (i2 > 0) { block = 3; continue; }
                case 2:
                    arg1 = (int) l0;
                    return arg1;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The total number of months in ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = " years and ";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA0 = " months overflows an Int";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** totalNanoseconds(IIIJ)J */
    public static long totalNanoseconds(int arg1, int arg2, int arg3, long arg4) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                    i1 = arg2;
                    i2 = arg3;
                    l3 = arg4;
                    l5 = (long) i0;
                    i7 = 60;
                    l7 = (long) i7;
                    l5 = l5 * l7;
                    l9 = (long) i1;
                    l5 = l5 + l9;
                    l5 = l5 * l7;
                    i7 = 0x3b9aca00;
                    l7 = (long) i7;
                    l9 = l3 / l7;
                    l5 = l5 + l9;
                    l9 = (long) i2;
                    l11 = l5 + l9;
                case 1:
                    try {
                        l15 = l3 % l7;
                        l13 = 1000000000L;
                        l0 = api.kotlinx.datetime.internal.MathKt.multiplyAndAdd(l11, l13, l15);
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return l0;
                case 3:
                    o5 = api.java.lang.IllegalArgumentException.$allocate();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "The total number of nanoseconds in ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i0);
                    o0 = " hours, ";
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    ((api.java.lang.StringBuilder) o6).append(i1);
                    o0 = " minutes, ";
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    ((api.java.lang.StringBuilder) o6).append(i2);
                    o0 = " seconds, and ";
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    ((api.java.lang.StringBuilder) o6).append(l3);
                    o0 = " nanoseconds overflows a Long";
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.java.lang.IllegalArgumentException) o5).$init(o0);
                    throw (Throwable) o5;
            }
        }
    }
}
