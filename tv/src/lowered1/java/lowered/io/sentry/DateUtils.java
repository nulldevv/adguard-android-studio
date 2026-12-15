package lowered.io.sentry;

/** DateUtils.java (io.sentry.j) */
public final class DateUtils {

    /** a(Ljava/util/Date;)J */
    public static long a(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.java.util.Date) arg1).getTime();
        l0 = api.io.sentry.DateUtils.h(l0);
        return l0;
    }

    /** b(Ljava/util/Date;)D */
    public static double b(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.java.util.Date) arg1).getTime();
        l0 = Double.doubleToRawLongBits((double) l0);
        l0 = Double.doubleToRawLongBits(api.io.sentry.DateUtils.i(Double.longBitsToDouble(l0)));
        return Double.longBitsToDouble(l0);
    }

    /** c()Ljava/util/Date; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a;
        o0 = api.java.util.Calendar.getInstance$2(o0);
        o0 = ((api.java.util.Calendar) o0).getTime();
        return o0;
    }

    /** d(J)Ljava/util/Date; */
    public static Object d(long arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a;
        o0 = api.java.util.Calendar.getInstance$2(o0);
        ((api.java.util.Calendar) o0).setTimeInMillis(arg1);
        oA0 = ((api.java.util.Calendar) o0).getTime();
        return oA0;
    }

    /** e(Ljava/lang/String;)Ljava/util/Date; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.text.ParsePosition.$allocate();
                        i1 = 0;
                        o1 = null;
                        ((api.java.text.ParsePosition) o0).$init(i1);
                        arg1 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.f(arg1, o0);
                    } catch (caught.api.java.text.ParseException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "timestamp is not ISO format ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/util/Date; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.math.BigDecimal.$allocate();
                        ((api.java.math.BigDecimal) o0).$init$2(arg1);
                        o1 = api.java.math.RoundingMode.DOWN;
                        i2 = 3;
                        o0 = ((api.java.math.BigDecimal) o0).setScale(i2, o1);
                        o0 = ((api.java.math.BigDecimal) o0).movePointRight(i2);
                        l0 = ((api.java.math.BigDecimal) o0).longValue();
                        arg1 = api.io.sentry.DateUtils.d(l0);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "timestamp is not millis format ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** g(Ljava/util/Date;)Ljava/lang/String; */
    public static Object g(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.b(arg1, i0);
        return arg1;
    }

    /** h(J)J */
    public static long h(long arg1) throws Throwable {
        long l0 = 0L;
        l0 = 1000000L;
        arg1 = arg1 * l0;
        return arg1;
    }

    /** i(D)D */
    public static double i(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L;
        l0 = 4652007308841189376L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(bits0);
    }

    /** j(J)Ljava/util/Date; */
    public static Object j(long arg1) throws Throwable {
        Object oA0 = null;
        arg1 = Double.doubleToRawLongBits((double) arg1);
        arg1 = Double.doubleToRawLongBits(api.io.sentry.DateUtils.k(Double.longBitsToDouble(arg1)));
        oA0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(arg1));
        arg1 = ((api.java.lang.Double) oA0).longValue();
        oA0 = api.io.sentry.DateUtils.d(arg1);
        return oA0;
    }

    /** k(D)D */
    public static double k(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L;
        l0 = 4696837146684686336L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(bits0);
    }

    /** l(J)D */
    public static double l(long arg1) throws Throwable {
        long l0 = 0L;
        arg1 = Double.doubleToRawLongBits((double) arg1);
        l0 = 4741671816366391296L;
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) / Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(arg1);
    }

    /** m(J)J */
    public static long m(long arg1) throws Throwable {
        long l0 = 0L;
        l0 = 1000000000L;
        arg1 = arg1 * l0;
        return arg1;
    }

    /** n(Lio/sentry/z1;)Ljava/util/Date; */
    public static Object n(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = api.io.sentry.DateUtils.o(arg1);
                    return arg1;
            }
        }
    }

    /** o(Lio/sentry/z1;)Ljava/util/Date; */
    public static Object o(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.SentryDate) arg1).j();
        arg1 = api.io.sentry.DateUtils.j(l0);
        return arg1;
    }
}
