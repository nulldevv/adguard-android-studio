package lowered.io.sentry.android.core;

/** AndroidCpuCollector.java (io.sentry.android.core.s) */
public final class AndroidCpuCollector {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public double f;
    /** Ljava/io/File; */
    public Object g;
    /** Lio/sentry/ILogger; */
    public Object h;
    /** Lio/sentry/android/core/T; */
    public Object i;
    public boolean j;
    /** Ljava/util/regex/Pattern; */
    public Object k;

    /** <init>(Lio/sentry/ILogger;Lio/sentry/android/core/T;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = 0L;
        ((api.io.sentry.android.core.AndroidCpuCollector) self).a = l0;
        ((api.io.sentry.android.core.AndroidCpuCollector) self).b = l0;
        l0 = 1L;
        ((api.io.sentry.android.core.AndroidCpuCollector) self).c = l0;
        ((api.io.sentry.android.core.AndroidCpuCollector) self).d = l0;
        l2 = 1000000000L;
        ((api.io.sentry.android.core.AndroidCpuCollector) self).e = l2;
        l2 = 4741671816366391296L;
        l0 = Double.doubleToRawLongBits((double) l0);
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l0));
        ((api.io.sentry.android.core.AndroidCpuCollector) self).f = Double.longBitsToDouble(l2);
        o0 = api.java.io.File.$allocate();
        o1 = "/proc/self/stat";
        ((api.java.io.File) o0).$init(o1);
        ((api.io.sentry.android.core.AndroidCpuCollector) self).g = o0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.AndroidCpuCollector) self).j = i0;
        o0 = "[\n\t\r ]";
        o0 = api.java.util.regex.Pattern.compile(o0);
        ((api.io.sentry.android.core.AndroidCpuCollector) self).k = o0;
        o0 = "Logger is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ILogger.class);
        ((api.io.sentry.android.core.AndroidCpuCollector) self).h = arg1;
        arg1 = "BuildInfoProvider is required.";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.BuildInfoProvider.class);
        ((api.io.sentry.android.core.AndroidCpuCollector) self).i = arg1;
        return;
    }

    /** c(Lio/sentry/S0;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AndroidCpuCollector) self).i;
                    i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    i1 = 21;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.core.AndroidCpuCollector) self).j;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    l0 = api.android.os.SystemClock.elapsedRealtimeNanos();
                    l2 = ((api.io.sentry.android.core.AndroidCpuCollector) self).a;
                    l2 = l0 - l2;
                    ((api.io.sentry.android.core.AndroidCpuCollector) self).a = l0;
                    l0 = ((api.io.sentry.android.core.AndroidCpuCollector) self).d();
                    l4 = ((api.io.sentry.android.core.AndroidCpuCollector) self).b;
                    l4 = l0 - l4;
                    ((api.io.sentry.android.core.AndroidCpuCollector) self).b = l0;
                    l0 = Double.doubleToRawLongBits((double) l4);
                    l2 = Double.doubleToRawLongBits((double) l2);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
                    o2 = api.io.sentry.CpuCollectionData.$allocate();
                    l3 = api.java.lang.System.currentTimeMillis();
                    l5 = ((api.io.sentry.android.core.AndroidCpuCollector) self).d;
                    l5 = Double.doubleToRawLongBits((double) l5);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l5));
                    l5 = 4636737291354636288L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l5));
                    ((api.io.sentry.CpuCollectionData) o2).$init(l3, Double.longBitsToDouble(l0));
                    ((api.io.sentry.PerformanceCollectionData) arg1).a(o2);
                case 4:
                    return;
            }
        }
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i7 = 0, i9 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidCpuCollector) self).g;
                        o0 = api.io.sentry.util.FileUtils.c(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.android.core.AndroidCpuCollector) self).j = i1;
                    o1 = ((api.io.sentry.android.core.AndroidCpuCollector) self).h;
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Unable to read /proc/self/stat file. Disabling cpu collection.";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    l1 = 0L;
                    if (o0 == null) { block = 10; continue; }
                case 4:
                    o0 = ((api.java.lang.String) o0).trim();
                    o3 = ((api.io.sentry.android.core.AndroidCpuCollector) self).k;
                    o0 = ((api.java.util.regex.Pattern) o3).split(o0);
                    i3 = 13;
                case 5:
                    try {
                        o3 = ((Object[]) o0)[i3];
                        l3 = api.java.lang.Long.parseLong(o3);
                        i5 = 14;
                        o5 = ((Object[]) o0)[i5];
                        l5 = api.java.lang.Long.parseLong(o5);
                        i7 = 15;
                        o7 = ((Object[]) o0)[i7];
                        l7 = api.java.lang.Long.parseLong(o7);
                        i9 = 16;
                        o0 = ((Object[]) o0)[i9];
                        l9 = api.java.lang.Long.parseLong(o0);
                        l3 = l3 + l5;
                        l3 = l3 + l7;
                        l3 = l3 + l9;
                        l3 = Double.doubleToRawLongBits((double) l3);
                        l0 = Double.doubleToRawLongBits(((api.io.sentry.android.core.AndroidCpuCollector) self).f);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.ArrayIndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l0));
                    l0 = (long) Double.longBitsToDouble(l3);
                    return l0;
                case 7:
                    o0 = caughtError;
                    block = 9; continue;
                case 8:
                    o0 = caughtError;
                case 9:
                    o3 = ((api.io.sentry.android.core.AndroidCpuCollector) self).h;
                    o4 = api.io.sentry.SentryLevel.ERROR;
                    o5 = "Error parsing /proc/self/stat file.";
                    ((api.io.sentry.ILogger) o3).b(o4, o5, o0);
                case 10:
                    return l1;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AndroidCpuCollector) self).i;
                    i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    i1 = 21;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.AndroidCpuCollector) self).j = i0;
                    return;
                case 2:
                    i0 = 1;
                    ((api.io.sentry.android.core.AndroidCpuCollector) self).j = i0;
                    i0 = api.android.system.OsConstants._SC_CLK_TCK;
                    l0 = api.android.system.Os.sysconf(i0);
                    ((api.io.sentry.android.core.AndroidCpuCollector) self).c = l0;
                    i0 = api.android.system.OsConstants._SC_NPROCESSORS_CONF;
                    l0 = api.android.system.Os.sysconf(i0);
                    ((api.io.sentry.android.core.AndroidCpuCollector) self).d = l0;
                    l0 = ((api.io.sentry.android.core.AndroidCpuCollector) self).c;
                    l0 = Double.doubleToRawLongBits((double) l0);
                    l2 = 4741671816366391296L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l0));
                    ((api.io.sentry.android.core.AndroidCpuCollector) self).f = Double.longBitsToDouble(l2);
                    l0 = ((api.io.sentry.android.core.AndroidCpuCollector) self).d();
                    ((api.io.sentry.android.core.AndroidCpuCollector) self).b = l0;
                    return;
            }
        }
    }
}
