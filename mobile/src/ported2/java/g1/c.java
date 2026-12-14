package g1;

/** ReduceStrategyExtensions.kt */
public final class c {
    private c() {}

    public static final long a(g1.b item, long value, int value2, boolean flag) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(value);
        calendar.add(5, value2);
        long value3 = calendar.getTimeInMillis();
        boolean flag2 = (flag ^ true);
        long value4 = (long) (flag2 ? 1 : 0);
        return (value3 - value4);
    }

    public static long b(g1.b item, long value, int value2, boolean flag, int value3, Object object) {
        int value4 = (value3 & 2);
        if (value4 == 0) {
            int value5 = (value3 & 4);
            if (value5 == 0) {
                return g1.c.a(item, value, value2, flag);
            }
            return g1.c.a(item, value, value2, false);
        }
        int value6 = (value3 & 4);
        if (value6 == 0) {
            return g1.c.a(item, value, 1, flag);
        }
        return g1.c.a(item, value, 1, false);
    }

    public static final long c(g1.b item, long value, int value2, boolean flag) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(value);
        calendar.add(10, value2);
        long value3 = calendar.getTimeInMillis();
        boolean flag2 = (flag ^ true);
        long value4 = (long) (flag2 ? 1 : 0);
        return (value3 - value4);
    }

    public static long d(g1.b item, long value, int value2, boolean flag, int value3, Object object) {
        int value4 = (value3 & 2);
        if (value4 == 0) {
            int value5 = (value3 & 4);
            if (value5 == 0) {
                return g1.c.c(item, value, value2, flag);
            }
            return g1.c.c(item, value, value2, false);
        }
        int value6 = (value3 & 4);
        if (value6 == 0) {
            return g1.c.c(item, value, 1, flag);
        }
        return g1.c.c(item, value, 1, false);
    }

    public static final long e(g1.b item, long value, int value2, boolean flag) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(value);
        calendar.add(2, value2);
        long value3 = calendar.getTimeInMillis();
        boolean flag2 = (flag ^ true);
        long value4 = (long) (flag2 ? 1 : 0);
        return (value3 - value4);
    }

    public static long f(g1.b item, long value, int value2, boolean flag, int value3, Object object) {
        int value4 = (value3 & 2);
        if (value4 == 0) {
            int value5 = (value3 & 4);
            if (value5 == 0) {
                return g1.c.e(item, value, value2, flag);
            }
            return g1.c.e(item, value, value2, false);
        }
        int value6 = (value3 & 4);
        if (value6 == 0) {
            return g1.c.e(item, value, 1, flag);
        }
        return g1.c.e(item, value, 1, false);
    }

    public static final long g(g1.b item, long value, int value2, boolean flag) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(value);
        int value3 = (value2 * 6);
        calendar.add(10, value3);
        long value4 = calendar.getTimeInMillis();
        boolean flag2 = (flag ^ true);
        long value5 = (long) (flag2 ? 1 : 0);
        return (value4 - value5);
    }

    public static long h(g1.b item, long value, int value2, boolean flag, int value3, Object object) {
        int value4 = (value3 & 2);
        if (value4 == 0) {
            int value5 = (value3 & 4);
            if (value5 == 0) {
                return g1.c.g(item, value, value2, flag);
            }
            return g1.c.g(item, value, value2, false);
        }
        int value6 = (value3 & 4);
        if (value6 == 0) {
            return g1.c.g(item, value, 1, flag);
        }
        return g1.c.g(item, value, 1, false);
    }
}
