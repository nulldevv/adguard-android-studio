package io.sentry.util;

/** SampleRateUtils.java */
public final class t {
    public t() {}

    public static boolean a(Double item) {
        return io.sentry.util.t.b(item, true);
    }

    public static boolean b(Double item, boolean flag) {
        if (item != null) {
            boolean flag2 = item.isNaN();
            if (flag2) {
                return false;
            }
            double value = item.doubleValue();
            int value2 = (value == 0.0d ? 0 : value > 0.0d ? 1 : -1);
            if (value2 < 0) {
                return false;
            }
            double value3 = item.doubleValue();
            int value4 = (value3 == 1.0d ? 0 : value3 < 1.0d ? -1 : 1);
            if (value4 > 0) {
                return false;
            }
            return true;
        }
        return flag;
    }

    public static boolean c(Double item) {
        return io.sentry.util.t.b(item, true);
    }

    public static boolean d(Double item) {
        return io.sentry.util.t.e(item, true);
    }

    public static boolean e(Double item, boolean flag) {
        return io.sentry.util.t.b(item, flag);
    }
}
