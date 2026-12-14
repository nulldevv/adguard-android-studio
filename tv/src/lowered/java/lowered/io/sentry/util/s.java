package lowered.io.sentry.util;

/** io.sentry.util.s */
public final class s {
    /** Ljava/util/concurrent/atomic/AtomicLong; */
    public static Object i;
    /** Ljava/util/concurrent/atomic/AtomicLong; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        o0 = api.java.util.concurrent.atomic.AtomicLong.$allocate();
        l1 = 8682522807148012L;
        ((api.java.util.concurrent.atomic.AtomicLong) o0).$init(l1);
        api.io.sentry.util.s.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        long l0 = 0L, l2 = 0L;
        l0 = api.io.sentry.util.s.e();
        l2 = api.java.lang.System.nanoTime();
        l0 = l0 ^ l2;
        ((api.io.sentry.util.s) self).$init(l0);
        return;
    }

    /** <init>(J)V */
    public static void initialize$2(Object self, long arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicLong.$allocate();
        arg1 = api.io.sentry.util.s.a(arg1);
        ((api.java.util.concurrent.atomic.AtomicLong) o0).$init(arg1);
        ((api.io.sentry.util.s) self).e = o0;
        return;
    }

    /** a(J)J */
    public static long a(long arg1) throws Throwable {
        long l0 = 0L;
        l0 = 25214903917L;
        arg1 = arg1 ^ l0;
        l0 = 281474976710655L;
        arg1 = arg1 & l0;
        return arg1;
    }

    /** e()J */
    public static long e() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.util.s.i;
                    l1 = ((api.java.util.concurrent.atomic.AtomicLong) o0).get();
                    l3 = 1181783497276652981L;
                    l3 = l3 * l1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicLong) o0).compareAndSet(l1, l3);
                    if (i0 == 0) { block = 0; continue; }
                case 1:
                    return l3;
            }
        }
    }

    /** b(I)I */
    public static int b(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.util.s) self).e;
                case 1:
                    l1 = ((api.java.util.concurrent.atomic.AtomicLong) o0).get();
                    l3 = 25214903917L;
                    l3 = l3 * l1;
                    l5 = 11L;
                    l3 = l3 + l5;
                    l5 = 281474976710655L;
                    l3 = l3 & l5;
                    i1 = ((api.java.util.concurrent.atomic.AtomicLong) o0).compareAndSet(l1, l3);
                    if (i1 == 0) { block = 1; continue; }
                case 2:
                    arg1 = 48 - arg1;
                    l0 = l3 >>> arg1;
                    arg1 = (int) l0;
                    return arg1;
            }
        }
    }

    /** c()D */
    public static double c(Object self) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = 26;
        i0 = ((api.io.sentry.util.s) self).b(i0);
        l0 = (long) i0;
        i2 = 27;
        l0 = l0 << i2;
        i2 = ((api.io.sentry.util.s) self).b(i2);
        l2 = (long) i2;
        l0 = l0 + l2;
        l0 = Double.doubleToRawLongBits((double) l0);
        l2 = 4368491638549381120L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** d()F */
    public static float d(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 24;
        i0 = ((api.io.sentry.util.s) self).b(i0);
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = 0x4b800000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }
}
