package lowered.O8;

/** Duration.kt (O8.b) */
public final class Duration$b {
    /** LO8/b$a; */
    public static Object e;
    public static long i;
    public static long j;
    public static long k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l0 = 0L;
        o0 = api.O8.Duration$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O8.Duration$a) o0).$init(o1);
        api.O8.Duration$b.e = o0;
        l0 = 0L;
        l0 = api.O8.Duration$b.f(l0);
        api.O8.Duration$b.i = l0;
        l0 = 4611686018427387903L;
        l0 = api.O8.Duration$d.b(l0);
        api.O8.Duration$b.j = l0;
        l0 = -4611686018427387903L;
        l0 = api.O8.Duration$d.b(l0);
        api.O8.Duration$b.k = l0;
        return;
    }

    /** c()J */
    public static long c() throws Throwable {
        long l0 = 0L;
        l0 = api.O8.Duration$b.i;
        return l0;
    }

    /** d(JJJ)J */
    public static long d(long arg1, long arg2, long arg3) throws Throwable {
        Object oA2 = null;
        int iA2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.O8.Duration$d.g(arg3);
                    l0 = arg2 + arg1;
                    oA2 = api.z7.PrimitiveRanges$k.$allocate();
                    l2 = -4611686018426L;
                    l4 = 4611686018426L;
                    ((api.z7.PrimitiveRanges$k) oA2).$init(l2, l4);
                    iA2 = ((api.z7.PrimitiveRanges$k) oA2).h(l0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.O8.Duration$d.f(arg1);
                    arg3 = arg3 - arg1;
                    arg1 = api.O8.Duration$d.f(l0);
                    arg1 = arg1 + arg3;
                    arg1 = api.O8.Duration$d.d(arg1);
                    block = 3; continue;
                case 2:
                    l2 = -4611686018427387903L;
                    l4 = 4611686018427387903L;
                    arg1 = api.z7.l.k(l0, l2, l4);
                    arg1 = api.O8.Duration$d.b(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** e(JJ)I */
    public static int e(long arg1, long arg2) throws Throwable {
        int i0 = 0, i2 = 0, iA0 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = arg1 ^ arg2;
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 < 0) { block = 6; continue; }
                case 1:
                    i0 = (int) l0;
                    i0 = i0 & 1;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = (int) arg1;
                    i0 = i0 & 1;
                    iA2 = (int) arg2;
                    iA2 = iA2 & 1;
                    i0 = i0 - iA2;
                    iA0 = api.O8.Duration$b.s(arg1);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    i0 = -i0;
                case 5:
                    return i0;
                case 6:
                    iA0 = api.kotlin.jvm.internal.Intrinsics.j(arg1, arg2);
                    return iA0;
            }
        }
    }

    /** f(J)J */
    public static long f(long rawValue) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.O8.DurationJvm.getDurationAssertionsEnabled();
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    i0 = api.O8.Duration$b.q(rawValue);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = api.z7.PrimitiveRanges$k.$allocate();
                    l1 = -4611686018426999999L;
                    l3 = 4611686018426999999L;
                    ((api.z7.PrimitiveRanges$k) o0).$init(l1, l3);
                    l1 = api.O8.Duration$b.getValue(rawValue);
                    i0 = ((api.z7.PrimitiveRanges$k) o0).h(l1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    rawValue = api.O8.Duration$b.getValue(rawValue);
                    ((api.java.lang.StringBuilder) o1).append(rawValue);
                    oA0 = " ns is out of nanoseconds range";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) o0).$init(oA0);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.z7.PrimitiveRanges$k.$allocate();
                    l1 = -4611686018427387903L;
                    l3 = 4611686018427387903L;
                    ((api.z7.PrimitiveRanges$k) o0).$init(l1, l3);
                    l1 = api.O8.Duration$b.getValue(rawValue);
                    i0 = ((api.z7.PrimitiveRanges$k) o0).h(l1);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    o0 = api.z7.PrimitiveRanges$k.$allocate();
                    l1 = -4611686018426L;
                    l3 = 4611686018426L;
                    ((api.z7.PrimitiveRanges$k) o0).$init(l1, l3);
                    l1 = api.O8.Duration$b.getValue(rawValue);
                    i0 = ((api.z7.PrimitiveRanges$k) o0).h(l1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    rawValue = api.O8.Duration$b.getValue(rawValue);
                    ((api.java.lang.StringBuilder) o1).append(rawValue);
                    oA0 = " ms is denormalized";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) o0).$init(oA0);
                    throw (Throwable) o0;
                case 9:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    rawValue = api.O8.Duration$b.getValue(rawValue);
                    ((api.java.lang.StringBuilder) o1).append(rawValue);
                    oA0 = " ms is out of milliseconds range";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) o0).$init(oA0);
                    throw (Throwable) o0;
                case 10:
                    return rawValue;
            }
        }
    }

    /** i(J)J */
    public static long getInWholeHours(long arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O8.DurationUnitJvm$e.HOURS;
        arg1 = api.O8.Duration$b.y(arg1, o0);
        return arg1;
    }

    /** j(J)J */
    public static long getInWholeNanoseconds(long arg1) throws Throwable {
        int iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.O8.Duration$b.getValue(arg1);
                    iA0 = api.O8.Duration$b.q(arg1);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    arg1 = 9223372036854L;
                    iA0 = Long.compare(l0, arg1);
                    if (iA0 <= 0) { block = 4; continue; }
                case 3:
                    l0 = 9223372036854775807L;
                    block = 7; continue;
                case 4:
                    arg1 = -9223372036854L;
                    iA0 = Long.compare(l0, arg1);
                    if (iA0 >= 0) { block = 6; continue; }
                case 5:
                    l0 = -9223372036854775808L;
                    block = 7; continue;
                case 6:
                    l0 = api.O8.Duration$d.f(l0);
                case 7:
                    return l0;
            }
        }
    }

    /** k(J)J */
    public static long getInWholeSeconds(long arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O8.DurationUnitJvm$e.SECONDS;
        arg1 = api.O8.Duration$b.y(arg1, o0);
        return arg1;
    }

    /** l(J)I */
    public static int getNanosecondsComponent(long arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.O8.Duration$b.r(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    oA0 = null;
                    block = 6; continue;
                case 2:
                    i0 = api.O8.Duration$b.p(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = api.O8.Duration$b.getValue(arg1);
                    i0 = 1000;
                    l0 = (long) i0;
                    arg1 = arg1 % l0;
                    arg1 = api.O8.Duration$d.f(arg1);
                case 4:
                    iA0 = (int) arg1;
                    block = 6; continue;
                case 5:
                    arg1 = api.O8.Duration$b.getValue(arg1);
                    i0 = 0x3b9aca00;
                    l0 = (long) i0;
                    arg1 = arg1 % l0;
                    block = 4; continue;
                case 6:
                    return iA0;
            }
        }
    }

    /** m(J)LO8/e; */
    public static Object getStorageUnit(long arg1) throws Throwable {
        Object oA0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.O8.Duration$b.q(arg1);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    oA0 = api.O8.DurationUnitJvm$e.NANOSECONDS;
                    block = 3; continue;
                case 2:
                    oA0 = api.O8.DurationUnitJvm$e.MILLISECONDS;
                case 3:
                    return oA0;
            }
        }
    }

    /** n(J)J */
    public static long getValue(long arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = arg1 >> i0;
        return arg1;
    }

    /** o(J)Z */
    public static int o(long arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.O8.Duration$b.r(arg1);
        iA0 = iA0 ^ 1;
        return iA0;
    }

    /** p(J)Z */
    public static int p(long arg1) throws Throwable {
        Object oA1 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = (int) arg1;
                    iA1 = 1;
                    iA0 = iA0 & iA1;
                    if (iA0 != iA1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** q(J)Z */
    public static int q(long arg1) throws Throwable {
        Object oA1 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = (int) arg1;
                    iA1 = 1;
                    iA0 = iA0 & iA1;
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** r(J)Z */
    public static int r(long arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.O8.Duration$b.j;
                    i0 = Long.compare(arg1, l0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    l0 = api.O8.Duration$b.k;
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    oA0 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** s(J)Z */
    public static int s(long arg1) throws Throwable {
        Object oA0 = null;
        int iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 >= 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    oA0 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** t(J)Z */
    public static int t(long arg1) throws Throwable {
        Object oA0 = null;
        int iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 <= 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    oA0 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** u(JJ)J */
    public static long u(long arg1, long arg2) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA2 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.O8.Duration$b.r(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = api.O8.Duration$b.o(arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    arg2 = arg2 ^ arg1;
                    l0 = 0L;
                    iA2 = Long.compare(arg2, l0);
                    if (iA2 < 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "Summing infinite durations of different signs yields an undefined result.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 5:
                    return arg1;
                case 6:
                    i0 = api.O8.Duration$b.r(arg2);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return arg2;
                case 8:
                    i0 = (int) arg1;
                    i0 = i0 & 1;
                    i1 = (int) arg2;
                    i1 = i1 & 1;
                    if (i0 != i1) { block = 12; continue; }
                case 9:
                    l0 = api.O8.Duration$b.getValue(arg1);
                    arg2 = api.O8.Duration$b.getValue(arg2);
                    l0 = l0 + arg2;
                    iA0 = api.O8.Duration$b.q(arg1);
                    if (iA0 == 0) { block = 11; continue; }
                case 10:
                    arg1 = api.O8.Duration$d.e(l0);
                    block = 15; continue;
                case 11:
                    arg1 = api.O8.Duration$d.c(l0);
                    block = 15; continue;
                case 12:
                    i0 = api.O8.Duration$b.p(arg1);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    l3 = api.O8.Duration$b.getValue(arg1);
                    l5 = api.O8.Duration$b.getValue(arg2);
                    l1 = arg1;
                    arg1 = api.O8.Duration$b.d(l1, l3, l5);
                    block = 15; continue;
                case 14:
                    l2 = api.O8.Duration$b.getValue(arg2);
                    l4 = api.O8.Duration$b.getValue(arg1);
                    l0 = arg1;
                    arg1 = api.O8.Duration$b.d(l0, l2, l4);
                case 15:
                    return arg1;
            }
        }
    }

    /** v(JD)J */
    public static long v(long arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.v7.a.c(Double.longBitsToDouble(bits1));
                    l1 = Double.doubleToRawLongBits((double) i0);
                    i1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l1), Double.longBitsToDouble(bits1));
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.O8.Duration$b.w(arg1, i0);
                    return arg1;
                case 2:
                    o0 = api.O8.Duration$b.getStorageUnit(arg1);
                    arg1 = Double.doubleToRawLongBits(api.O8.Duration$b.x(arg1, o0));
                    arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) * Double.longBitsToDouble(bits1));
                    arg1 = api.O8.Duration$d.o(Double.longBitsToDouble(arg1), o0);
                    return arg1;
            }
        }
    }

    /** w(JI)J */
    public static long w(long arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i7 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2;
                    i1 = api.O8.Duration$b.r(arg1);
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    l0 = arg1;
                    block = 5; continue;
                case 4:
                    l0 = api.O8.Duration$b.z(arg1);
                case 5:
                    return l0;
                case 6:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Multiplying infinite duration by zero yields an undefined result.";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    l0 = api.O8.Duration$b.i;
                    return l0;
                case 9:
                    l1 = api.O8.Duration$b.getValue(arg1);
                    l3 = (long) i0;
                    l5 = l1 * l3;
                    i7 = api.O8.Duration$b.q(arg1);
                    l8 = 4611686018427387903L;
                    l10 = -4611686018427387903L;
                    if (i7 == 0) { block = 20; continue; }
                case 10:
                    o7 = api.z7.PrimitiveRanges$k.$allocate();
                    l12 = -2147483647L;
                    l14 = 2147483647L;
                    ((api.z7.PrimitiveRanges$k) o7).$init(l12, l14);
                    i7 = ((api.z7.PrimitiveRanges$k) o7).h(l1);
                    if (i7 == 0) { block = 12; continue; }
                case 11:
                    l0 = api.O8.Duration$d.d(l5);
                    block = 25; continue;
                case 12:
                    l12 = l5 / l3;
                    i7 = Long.compare(l12, l1);
                    if (i7 != 0) { block = 14; continue; }
                case 13:
                    l0 = api.O8.Duration$d.e(l5);
                    block = 25; continue;
                case 14:
                    l5 = api.O8.Duration$d.g(l1);
                    l12 = api.O8.Duration$d.f(l5);
                    l12 = l1 - l12;
                    l14 = l5 * l3;
                    l12 = l12 * l3;
                    l12 = api.O8.Duration$d.g(l12);
                    l12 = l12 + l14;
                    l3 = l14 / l3;
                    i3 = Long.compare(l3, l5);
                    if (i3 != 0) { block = 17; continue; }
                case 15:
                    l3 = l12 ^ l14;
                    l5 = 0L;
                    i3 = Long.compare(l3, l5);
                    if (i3 < 0) { block = 17; continue; }
                case 16:
                    o0 = api.z7.PrimitiveRanges$k.$allocate();
                    ((api.z7.PrimitiveRanges$k) o0).$init(l10, l8);
                    l0 = api.z7.l.l(l12, o0);
                    l0 = api.O8.Duration$d.b(l0);
                    block = 25; continue;
                case 17:
                    i1 = api.v7.a.b(l1);
                    i0 = api.v7.a.a(arg2);
                    i1 = i1 * i0;
                    if (i1 <= 0) { block = 19; continue; }
                case 18:
                    l0 = api.O8.Duration$b.j;
                    block = 25; continue;
                case 19:
                    l0 = api.O8.Duration$b.k;
                    block = 25; continue;
                case 20:
                    l3 = l5 / l3;
                    i3 = Long.compare(l3, l1);
                    if (i3 != 0) { block = 22; continue; }
                case 21:
                    o0 = api.z7.PrimitiveRanges$k.$allocate();
                    ((api.z7.PrimitiveRanges$k) o0).$init(l10, l8);
                    l0 = api.z7.l.l(l5, o0);
                    l0 = api.O8.Duration$d.b(l0);
                    block = 25; continue;
                case 22:
                    i1 = api.v7.a.b(l1);
                    i0 = api.v7.a.a(arg2);
                    i1 = i1 * i0;
                    if (i1 <= 0) { block = 24; continue; }
                case 23:
                    l0 = api.O8.Duration$b.j;
                    block = 25; continue;
                case 24:
                    l0 = api.O8.Duration$b.k;
                case 25:
                    return l0;
            }
        }
    }

    /** x(JLO8/e;)D */
    public static double x(long arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    l0 = api.O8.Duration$b.j;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 9218868437227405312L;
                    block = 5; continue;
                case 2:
                    l0 = api.O8.Duration$b.k;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = -4503599627370496L;
                    block = 5; continue;
                case 4:
                    l0 = api.O8.Duration$b.getValue(arg1);
                    l0 = Double.doubleToRawLongBits((double) l0);
                    oA0 = api.O8.Duration$b.getStorageUnit(arg1);
                    arg1 = Double.doubleToRawLongBits(api.O8.DurationUnitJvm$f.a(Double.longBitsToDouble(l0), oA0, arg2));
                case 5:
                    return Double.longBitsToDouble(arg1);
            }
        }
    }

    /** y(JLO8/e;)J */
    public static long y(long arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    l0 = api.O8.Duration$b.j;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 9223372036854775807L;
                    block = 5; continue;
                case 2:
                    l0 = api.O8.Duration$b.k;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = -9223372036854775808L;
                    block = 5; continue;
                case 4:
                    l0 = api.O8.Duration$b.getValue(arg1);
                    oA0 = api.O8.Duration$b.getStorageUnit(arg1);
                    arg1 = api.O8.DurationUnitJvm$f.b(l0, oA0, arg2);
                case 5:
                    return arg1;
            }
        }
    }

    /** z(J)J */
    public static long z(long arg1) throws Throwable {
        int iA0 = 0;
        long l0 = 0L;
        l0 = api.O8.Duration$b.getValue(arg1);
        l0 = -l0;
        iA0 = (int) arg1;
        iA0 = iA0 & 1;
        arg1 = api.O8.Duration$d.a(l0, iA0);
        return arg1;
    }
}
