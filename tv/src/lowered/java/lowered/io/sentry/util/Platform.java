package lowered.io.sentry.util;

/** Platform.java (io.sentry.util.r) */
public final class Platform {
    public static boolean a;
    public static boolean b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "The Android Project";
                        o2 = "java.vendor";
                        o2 = api.java.lang.System.getProperty(o2);
                        i1 = ((api.java.lang.String) o1).$equals(o2);
                        api.io.sentry.util.Platform.a = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    api.io.sentry.util.Platform.a = i0;
                case 4:
                    try {
                        o1 = "java.specification.version";
                        o1 = api.java.lang.System.getProperty(o1);
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        o1 = api.java.lang.Double.valueOf(o1);
                        l1 = Double.doubleToRawLongBits(((api.java.lang.Double) o1).doubleValue());
                        l3 = 4621256167635550208L;
                        i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3));
                        if (i1 < 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        i1 = 1;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        i1 = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        api.io.sentry.util.Platform.b = i1;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        api.io.sentry.util.Platform.b = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    api.io.sentry.util.Platform.b = i0;
                case 12:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Z */
    public static int a() throws Throwable {
        int i0 = 0;
        i0 = api.io.sentry.util.Platform.a;
        return i0;
    }

    /** b()Z */
    public static int b() throws Throwable {
        int i0 = 0;
        i0 = api.io.sentry.util.Platform.b;
        return i0;
    }

    /** c()Z */
    public static int c() throws Throwable {
        int i0 = 0;
        i0 = api.io.sentry.util.Platform.a;
        i0 = i0 ^ 1;
        return i0;
    }
}
