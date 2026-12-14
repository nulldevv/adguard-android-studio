package lowered.W7;

/** W7.d */
public final class d {

    /** a(JI)J */
    public static long a(long arg1, int arg2) throws Throwable {
        arg1 = api.W7.d.h(arg1, arg2);
        return arg1;
    }

    /** b(J)J */
    public static long b(long arg1) throws Throwable {
        arg1 = api.W7.d.i(arg1);
        return arg1;
    }

    /** c(J)J */
    public static long c(long arg1) throws Throwable {
        arg1 = api.W7.d.j(arg1);
        return arg1;
    }

    /** d(J)J */
    public static long d(long arg1) throws Throwable {
        arg1 = api.W7.d.k(arg1);
        return arg1;
    }

    /** e(J)J */
    public static long e(long arg1) throws Throwable {
        arg1 = api.W7.d.l(arg1);
        return arg1;
    }

    /** f(J)J */
    public static long f(long arg1) throws Throwable {
        arg1 = api.W7.d.m(arg1);
        return arg1;
    }

    /** g(J)J */
    public static long g(long arg1) throws Throwable {
        arg1 = api.W7.d.n(arg1);
        return arg1;
    }

    /** h(JI)J */
    public static long h(long arg1, int arg2) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 1;
        arg1 = arg1 << i0;
        l0 = (long) arg2;
        arg1 = arg1 + l0;
        arg1 = api.W7.b.g(arg1);
        return arg1;
    }

    /** i(J)J */
    public static long i(long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 1;
        arg1 = arg1 << i0;
        l0 = 1L;
        arg1 = arg1 + l0;
        arg1 = api.W7.b.g(arg1);
        return arg1;
    }

    /** j(J)J */
    public static long j(long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H6.k.$allocate();
                    l1 = -4611686018426L;
                    l3 = 4611686018426L;
                    ((api.H6.k) o0).$init(l1, l3);
                    i0 = ((api.H6.k) o0).h(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.W7.d.m(arg1);
                    arg1 = api.W7.d.k(arg1);
                    block = 3; continue;
                case 2:
                    l2 = -4611686018427387903L;
                    l4 = 4611686018427387903L;
                    l0 = arg1;
                    arg1 = api.H6.l.j(l0, l2, l4);
                    arg1 = api.W7.d.i(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** k(J)J */
    public static long k(long arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = arg1 << i0;
        arg1 = api.W7.b.g(arg1);
        return arg1;
    }

    /** l(J)J */
    public static long l(long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H6.k.$allocate();
                    l1 = -4611686018426999999L;
                    l3 = 4611686018426999999L;
                    ((api.H6.k) o0).$init(l1, l3);
                    i0 = ((api.H6.k) o0).h(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.W7.d.k(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.W7.d.n(arg1);
                    arg1 = api.W7.d.i(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** m(J)J */
    public static long m(long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 0xf4240;
        l0 = (long) i0;
        arg1 = arg1 * l0;
        return arg1;
    }

    /** n(J)J */
    public static long n(long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 0xf4240;
        l0 = (long) i0;
        arg1 = arg1 / l0;
        return arg1;
    }

    /** o(DLW7/e;)J */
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
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.W7.e.NANOSECONDS;
                    l0 = Double.doubleToRawLongBits(api.W7.f.a(Double.longBitsToDouble(bits0), arg2, o0));
                    i2 = api.java.lang.Double.isNaN(Double.longBitsToDouble(l0));
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 5; continue; }
                case 1:
                    l0 = api.D6.a.e(Double.longBitsToDouble(l0));
                    o2 = api.H6.k.$allocate();
                    l3 = -4611686018426999999L;
                    l5 = 4611686018426999999L;
                    ((api.H6.k) o2).$init(l3, l5);
                    i2 = ((api.H6.k) o2).h(l0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    bits0 = api.W7.d.k(l0);
                    block = 4; continue;
                case 3:
                    o0 = api.W7.e.MILLISECONDS;
                    bits0 = Double.doubleToRawLongBits(api.W7.f.a(Double.longBitsToDouble(bits0), arg2, o0));
                    bits0 = api.D6.a.e(Double.longBitsToDouble(bits0));
                    bits0 = api.W7.d.j(bits0);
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

    /** p(ILW7/e;)J */
    public static long p(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        long l0 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.W7.e.SECONDS;
                    i0 = ((api.java.lang.Enum) arg2).compareTo(o0);
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    l0 = (long) arg1;
                    oA0 = api.W7.e.NANOSECONDS;
                    lA0 = api.W7.f.c(l0, arg2, oA0);
                    lA0 = api.W7.d.k(lA0);
                    block = 3; continue;
                case 2:
                    l0 = (long) arg1;
                    lA0 = api.W7.d.q(l0, arg2);
                case 3:
                    return lA0;
            }
        }
    }

    /** q(JLW7/e;)J */
    public static long q(long arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.W7.e.NANOSECONDS;
                    l1 = 4611686018426999999L;
                    l1 = api.W7.f.c(l1, o0, arg2);
                    o3 = api.H6.k.$allocate();
                    l4 = -l1;
                    ((api.H6.k) o3).$init(l4, l1);
                    i1 = ((api.H6.k) o3).h(arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.W7.f.c(arg1, arg2, o0);
                    arg1 = api.W7.d.k(arg1);
                    return arg1;
                case 2:
                    o0 = api.W7.e.MILLISECONDS;
                    l1 = api.W7.f.b(arg1, arg2, o0);
                    l3 = -4611686018427387903L;
                    l5 = 4611686018427387903L;
                    arg1 = api.H6.l.j(l1, l3, l5);
                    arg1 = api.W7.d.i(arg1);
                    return arg1;
            }
        }
    }
}
