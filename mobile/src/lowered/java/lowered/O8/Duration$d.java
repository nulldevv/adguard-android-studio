package lowered.O8;

/** Duration.kt (O8.d) */
public final class Duration$d {

    /** a(JI)J */
    public static long a(long arg1, int arg2) throws Throwable {
        arg1 = api.O8.Duration$d.h(arg1, arg2);
        return arg1;
    }

    /** b(J)J */
    public static long b(long arg1) throws Throwable {
        arg1 = api.O8.Duration$d.i(arg1);
        return arg1;
    }

    /** c(J)J */
    public static long c(long arg1) throws Throwable {
        arg1 = api.O8.Duration$d.j(arg1);
        return arg1;
    }

    /** d(J)J */
    public static long d(long arg1) throws Throwable {
        arg1 = api.O8.Duration$d.k(arg1);
        return arg1;
    }

    /** e(J)J */
    public static long e(long arg1) throws Throwable {
        arg1 = api.O8.Duration$d.l(arg1);
        return arg1;
    }

    /** f(J)J */
    public static long f(long arg1) throws Throwable {
        arg1 = api.O8.Duration$d.m(arg1);
        return arg1;
    }

    /** g(J)J */
    public static long g(long arg1) throws Throwable {
        arg1 = api.O8.Duration$d.n(arg1);
        return arg1;
    }

    /** h(JI)J */
    public static long h(long normalValue, int unitDiscriminator) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 1;
        normalValue = normalValue << i0;
        l0 = (long) unitDiscriminator;
        normalValue = normalValue + l0;
        normalValue = api.O8.Duration$b.f(normalValue);
        return normalValue;
    }

    /** i(J)J */
    public static long i(long normalMillis) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 1;
        normalMillis = normalMillis << i0;
        l0 = 1L;
        normalMillis = normalMillis + l0;
        normalMillis = api.O8.Duration$b.f(normalMillis);
        return normalMillis;
    }

    /** j(J)J */
    public static long j(long millis) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z7.PrimitiveRanges$k.$allocate();
                    l1 = -4611686018426L;
                    l3 = 4611686018426L;
                    ((api.z7.PrimitiveRanges$k) o0).$init(l1, l3);
                    i0 = ((api.z7.PrimitiveRanges$k) o0).h(millis);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    millis = api.O8.Duration$d.m(millis);
                    millis = api.O8.Duration$d.k(millis);
                    block = 3; continue;
                case 2:
                    l2 = -4611686018427387903L;
                    l4 = 4611686018427387903L;
                    l0 = millis;
                    millis = api.z7.l.k(l0, l2, l4);
                    millis = api.O8.Duration$d.i(millis);
                case 3:
                    return millis;
            }
        }
    }

    /** k(J)J */
    public static long k(long normalNanos) throws Throwable {
        int i0 = 0;
        i0 = 1;
        normalNanos = normalNanos << i0;
        normalNanos = api.O8.Duration$b.f(normalNanos);
        return normalNanos;
    }

    /** l(J)J */
    public static long l(long nanos) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z7.PrimitiveRanges$k.$allocate();
                    l1 = -4611686018426999999L;
                    l3 = 4611686018426999999L;
                    ((api.z7.PrimitiveRanges$k) o0).$init(l1, l3);
                    i0 = ((api.z7.PrimitiveRanges$k) o0).h(nanos);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    nanos = api.O8.Duration$d.k(nanos);
                    block = 3; continue;
                case 2:
                    nanos = api.O8.Duration$d.n(nanos);
                    nanos = api.O8.Duration$d.i(nanos);
                case 3:
                    return nanos;
            }
        }
    }

    /** m(J)J */
    public static long m(long millis) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 0xf4240;
        l0 = (long) i0;
        millis = millis * l0;
        return millis;
    }

    /** n(J)J */
    public static long n(long nanos) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 0xf4240;
        l0 = (long) i0;
        nanos = nanos / l0;
        return nanos;
    }

    /** o(DLO8/e;)J */
    public static long o(double arg1, Object arg2) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o2 = null, oA0 = null, oA1 = null;
        int i2 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.O8.DurationUnitJvm$e.NANOSECONDS;
                    l0 = Double.doubleToRawLongBits(api.O8.DurationUnitJvm$f.a(Double.longBitsToDouble(bits0), arg2, o0));
                    i2 = api.java.lang.Double.isNaN(Double.longBitsToDouble(l0));
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 5; continue; }
                case 1:
                    l0 = api.v7.a.e(Double.longBitsToDouble(l0));
                    o2 = api.z7.PrimitiveRanges$k.$allocate();
                    l3 = -4611686018426999999L;
                    l5 = 4611686018426999999L;
                    ((api.z7.PrimitiveRanges$k) o2).$init(l3, l5);
                    i2 = ((api.z7.PrimitiveRanges$k) o2).h(l0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    bits0 = api.O8.Duration$d.k(l0);
                    block = 4; continue;
                case 3:
                    o0 = api.O8.DurationUnitJvm$e.MILLISECONDS;
                    bits0 = Double.doubleToRawLongBits(api.O8.DurationUnitJvm$f.a(Double.longBitsToDouble(bits0), arg2, o0));
                    bits0 = api.v7.a.e(Double.longBitsToDouble(bits0));
                    bits0 = api.O8.Duration$d.j(bits0);
                case 4:
                    return bits0;
                case 5:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "Duration value cannot be NaN.";
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** p(ILO8/e;)J */
    public static long p(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        long l0 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.O8.DurationUnitJvm$e.SECONDS;
                    i0 = ((api.java.lang.Enum) arg2).compareTo(o0);
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    l0 = (long) arg1;
                    oA0 = api.O8.DurationUnitJvm$e.NANOSECONDS;
                    lA0 = api.O8.DurationUnitJvm$f.c(l0, arg2, oA0);
                    lA0 = api.O8.Duration$d.k(lA0);
                    block = 3; continue;
                case 2:
                    l0 = (long) arg1;
                    lA0 = api.O8.Duration$d.q(l0, arg2);
                case 3:
                    return lA0;
            }
        }
    }

    /** q(JLO8/e;)J */
    public static long q(long arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.O8.DurationUnitJvm$e.NANOSECONDS;
                    l1 = 4611686018426999999L;
                    l1 = api.O8.DurationUnitJvm$f.c(l1, o0, arg2);
                    o3 = api.z7.PrimitiveRanges$k.$allocate();
                    l4 = -l1;
                    ((api.z7.PrimitiveRanges$k) o3).$init(l4, l1);
                    i1 = ((api.z7.PrimitiveRanges$k) o3).h(arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.O8.DurationUnitJvm$f.c(arg1, arg2, o0);
                    arg1 = api.O8.Duration$d.k(arg1);
                    return arg1;
                case 2:
                    o0 = api.O8.DurationUnitJvm$e.MILLISECONDS;
                    l1 = api.O8.DurationUnitJvm$f.b(arg1, arg2, o0);
                    l3 = -4611686018427387903L;
                    l5 = 4611686018427387903L;
                    arg1 = api.z7.l.k(l1, l3, l5);
                    arg1 = api.O8.Duration$d.i(arg1);
                    return arg1;
            }
        }
    }
}
