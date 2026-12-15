package lowered.io.sentry.android.core;

/** AndroidProfiler.java (io.sentry.android.core.B) */
public final class AndroidProfiler {
    public long a;
    /** Ljava/io/File; */
    public Object b;
    public int c;
    /** Ljava/util/concurrent/Future; */
    public Object d;
    /** Ljava/io/File; */
    public Object e;
    public String f;
    /** Lio/sentry/android/core/internal/util/t; */
    public Object g;
    /** Ljava/util/ArrayDeque; */
    public Object h;
    /** Ljava/util/ArrayDeque; */
    public Object i;
    /** Ljava/util/ArrayDeque; */
    public Object j;
    /** Ljava/util/Map; */
    public Object k;
    /** Lio/sentry/android/core/T; */
    public Object l;
    /** Lio/sentry/Y; */
    public Object m;
    /** Lio/sentry/ILogger; */
    public Object n;
    public boolean o;

    /** <init>(Ljava/lang/String;ILio/sentry/android/core/internal/util/t;Lio/sentry/Y;Lio/sentry/ILogger;Lio/sentry/android/core/T;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = 0L;
        ((api.io.sentry.android.core.AndroidProfiler) self).a = l0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.AndroidProfiler) self).d = o0;
        ((api.io.sentry.android.core.AndroidProfiler) self).e = o0;
        o0 = api.java.util.ArrayDeque.$allocate();
        ((api.java.util.ArrayDeque) o0).$init();
        ((api.io.sentry.android.core.AndroidProfiler) self).h = o0;
        o0 = api.java.util.ArrayDeque.$allocate();
        ((api.java.util.ArrayDeque) o0).$init();
        ((api.io.sentry.android.core.AndroidProfiler) self).i = o0;
        o0 = api.java.util.ArrayDeque.$allocate();
        ((api.java.util.ArrayDeque) o0).$init();
        ((api.io.sentry.android.core.AndroidProfiler) self).j = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.io.sentry.android.core.AndroidProfiler) self).k = o0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.AndroidProfiler) self).o = i0;
        o0 = api.java.io.File.$allocate();
        o1 = "TracesFilesDirPath is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.java.io.File) o0).$init(arg1);
        ((api.io.sentry.android.core.AndroidProfiler) self).b = o0;
        ((api.io.sentry.android.core.AndroidProfiler) self).c = arg2;
        arg1 = "Logger is required";
        arg1 = api.io.sentry.util.Objects.c(arg5, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ILogger.class);
        ((api.io.sentry.android.core.AndroidProfiler) self).n = arg1;
        arg1 = "ExecutorService is required.";
        arg1 = api.io.sentry.util.Objects.c(arg4, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ISentryExecutorService.class);
        ((api.io.sentry.android.core.AndroidProfiler) self).m = arg1;
        arg1 = "SentryFrameMetricsCollector is required";
        arg1 = api.io.sentry.util.Objects.c(arg3, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.class);
        ((api.io.sentry.android.core.AndroidProfiler) self).g = arg1;
        arg1 = "The BuildInfoProvider is required.";
        arg1 = api.io.sentry.util.Objects.c(arg6, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.BuildInfoProvider.class);
        ((api.io.sentry.android.core.AndroidProfiler) self).l = arg1;
        return;
    }

    /** a(Lio/sentry/android/core/B;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.io.sentry.android.core.AndroidProfiler) arg1).h();
        return;
    }

    /** b(Lio/sentry/android/core/B;)J */
    public static long b(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.android.core.AndroidProfiler) arg1).a;
        return l0;
    }

    /** c(Lio/sentry/android/core/B;)Ljava/util/ArrayDeque; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.core.AndroidProfiler) arg1).j;
        return arg1;
    }

    /** d(Lio/sentry/android/core/B;)Ljava/util/ArrayDeque; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.core.AndroidProfiler) arg1).i;
        return arg1;
    }

    /** e(Lio/sentry/android/core/B;)Ljava/util/ArrayDeque; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.core.AndroidProfiler) arg1).h;
        return arg1;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).d;
                        i1 = 0;
                        o1 = null;
                        i2 = 1;
                        if (o0 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.java.util.concurrent.Future) o0).cancel(i2);
                        ((api.io.sentry.android.core.AndroidProfiler) self).d = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.io.sentry.android.core.AndroidProfiler) self).o;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.io.sentry.android.core.AndroidProfiler) self).g(i2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** g(ZLjava/util/List;)Lio/sentry/android/core/B$b; */
    public static Object g(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null, o11 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i9 = 0;
        long l5 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.io.sentry.android.core.AndroidProfiler) self).o;
                        i1 = 0;
                        o1 = null;
                        i2 = 0;
                        o2 = null;
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        oA1 = ((api.io.sentry.android.core.AndroidProfiler) self).n;
                        arg2 = api.io.sentry.SentryLevel.WARNING;
                        o0 = "Profiler not running";
                        o2 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) oA1).c(arg2, o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 4:
                    oA1 = caughtError;
                    block = 29; continue;
                case 5:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).l;
                        i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    i3 = 21;
                    if (i0 >= i3) { block = 8; continue; }
                case 7:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 8:
                    try {
                        api.android.os.Debug.stopMethodTracing();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        ((api.io.sentry.android.core.AndroidProfiler) self).o = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    block = 14; continue;
                case 11:
                    o0 = caughtError;
                case 12:
                    try {
                        o3 = ((api.io.sentry.android.core.AndroidProfiler) self).n;
                        o4 = api.io.sentry.SentryLevel.ERROR;
                        o5 = "Error while stopping profiling: ";
                        ((api.io.sentry.ILogger) o3).b(o4, o5, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 13:
                    block = 9; continue;
                case 14:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).g;
                        o3 = ((api.io.sentry.android.core.AndroidProfiler) self).f;
                        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).n(o3);
                        l5 = api.android.os.SystemClock.elapsedRealtimeNanos();
                        l7 = api.android.os.Process.getElapsedCpuTime();
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).e;
                        if (o0 != null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        oA1 = ((api.io.sentry.android.core.AndroidProfiler) self).n;
                        arg2 = api.io.sentry.SentryLevel.ERROR;
                        o0 = "Trace file does not exists";
                        o2 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) oA1).c(arg2, o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 17:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).i;
                        i0 = ((api.java.util.ArrayDeque) o0).isEmpty();
                        if (i0 != 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 18:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).k;
                        o2 = "slow_frame_renders";
                        o3 = api.io.sentry.profilemeasurements.ProfileMeasurement.$allocate();
                        o4 = "nanosecond";
                        o9 = ((api.io.sentry.android.core.AndroidProfiler) self).i;
                        ((api.io.sentry.profilemeasurements.ProfileMeasurement) o3).$init(o4, o9);
                        ((api.java.util.Map) o0).put(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 19:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).j;
                        i0 = ((api.java.util.ArrayDeque) o0).isEmpty();
                        if (i0 != 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 20:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).k;
                        o2 = "frozen_frame_renders";
                        o3 = api.io.sentry.profilemeasurements.ProfileMeasurement.$allocate();
                        o4 = "nanosecond";
                        o9 = ((api.io.sentry.android.core.AndroidProfiler) self).j;
                        ((api.io.sentry.profilemeasurements.ProfileMeasurement) o3).$init(o4, o9);
                        ((api.java.util.Map) o0).put(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).h;
                        i0 = ((api.java.util.ArrayDeque) o0).isEmpty();
                        if (i0 != 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 22:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).k;
                        o2 = "screen_frame_rates";
                        o3 = api.io.sentry.profilemeasurements.ProfileMeasurement.$allocate();
                        o4 = "hz";
                        o9 = ((api.io.sentry.android.core.AndroidProfiler) self).h;
                        ((api.io.sentry.profilemeasurements.ProfileMeasurement) o3).$init(o4, o9);
                        ((api.java.util.Map) o0).put(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 23:
                    try {
                        ((api.io.sentry.android.core.AndroidProfiler) self).i(arg2);
                        arg2 = ((api.io.sentry.android.core.AndroidProfiler) self).d;
                        if (arg2 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 24:
                    try {
                        i0 = 1;
                        ((api.java.util.concurrent.Future) arg2).cancel(i0);
                        ((api.io.sentry.android.core.AndroidProfiler) self).d = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 25:
                    try {
                        arg2 = api.io.sentry.android.core.AndroidProfiler$b.$allocate();
                        o10 = ((api.io.sentry.android.core.AndroidProfiler) self).e;
                        o11 = ((api.io.sentry.android.core.AndroidProfiler) self).k;
                        o4 = arg2;
                        i9 = arg1;
                        ((api.io.sentry.android.core.AndroidProfiler$b) o4).$init(l5, l7, i9, o10, o11);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 26:
                    bridge.Runtime.unlock(self);
                    return arg2;
                case 27:
                    oA1 = caughtError;
                case 28:
                    try {
                        ((api.io.sentry.android.core.AndroidProfiler) self).o = i2;
                        throw (Throwable) oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 29:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.core.AndroidProfiler) self).g(i0, o1);
        return;
    }

    /** i(Ljava/util/List;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AndroidProfiler) self).l;
                    i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    i1 = 21;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l0 = api.android.os.SystemClock.elapsedRealtimeNanos();
                    l2 = ((api.io.sentry.android.core.AndroidProfiler) self).a;
                    l0 = l0 - l2;
                    o2 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    l3 = api.java.lang.System.currentTimeMillis();
                    l2 = ((api.java.util.concurrent.TimeUnit) o2).toNanos(l3);
                    l0 = l0 - l2;
                    if (arg1 == null) { block = 24; continue; }
                case 3:
                    o2 = api.java.util.ArrayDeque.$allocate();
                    i3 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayDeque) o2).$init(i3);
                    o3 = api.java.util.ArrayDeque.$allocate();
                    i4 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayDeque) o3).$init(i4);
                    o4 = api.java.util.ArrayDeque.$allocate();
                    i5 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayDeque) o4).$init(i5);
                    bridge.Runtime.lock(arg1);
                case 4:
                    try {
                        o5 = ((api.java.util.List) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i6 = ((api.java.util.Iterator) o5).hasNext();
                        if (i6 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o6 = ((api.java.util.Iterator) o5).next();
                        o6 = bridge.Runtime.cast(o6, api.io.sentry.PerformanceCollectionData.class);
                        o7 = ((api.io.sentry.PerformanceCollectionData) o6).c();
                        o6 = ((api.io.sentry.PerformanceCollectionData) o6).d();
                        if (o7 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o8 = api.io.sentry.profilemeasurements.ProfileMeasurementValue.$allocate();
                        o9 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        l10 = ((api.io.sentry.CpuCollectionData) o7).b();
                        l9 = ((api.java.util.concurrent.TimeUnit) o9).toNanos(l10);
                        l9 = l9 + l0;
                        o9 = api.java.lang.Long.valueOf(l9);
                        l10 = Double.doubleToRawLongBits(((api.io.sentry.CpuCollectionData) o7).a());
                        o7 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l10));
                        ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) o8).$init(o9, o7);
                        ((api.java.util.ArrayDeque) o4).add(o8);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        l7 = -1L;
                        if (o6 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        l9 = ((api.io.sentry.MemoryCollectionData) o6).b();
                        i9 = Long.compare(l9, l7);
                        if (i9 <= 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o9 = api.io.sentry.profilemeasurements.ProfileMeasurementValue.$allocate();
                        o10 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        l11 = ((api.io.sentry.MemoryCollectionData) o6).a();
                        l10 = ((api.java.util.concurrent.TimeUnit) o10).toNanos(l11);
                        l10 = l10 + l0;
                        o10 = api.java.lang.Long.valueOf(l10);
                        l11 = ((api.io.sentry.MemoryCollectionData) o6).b();
                        o11 = api.java.lang.Long.valueOf(l11);
                        ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) o9).$init(o10, o11);
                        ((api.java.util.ArrayDeque) o2).add(o9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        if (o6 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        l9 = ((api.io.sentry.MemoryCollectionData) o6).c();
                        i7 = Long.compare(l9, l7);
                        if (i7 <= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        o7 = api.io.sentry.profilemeasurements.ProfileMeasurementValue.$allocate();
                        o8 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        l9 = ((api.io.sentry.MemoryCollectionData) o6).a();
                        l8 = ((api.java.util.concurrent.TimeUnit) o8).toNanos(l9);
                        l8 = l8 + l0;
                        o8 = api.java.lang.Long.valueOf(l8);
                        l9 = ((api.io.sentry.MemoryCollectionData) o6).c();
                        o6 = api.java.lang.Long.valueOf(l9);
                        ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) o7).$init(o8, o6);
                        ((api.java.util.ArrayDeque) o3).add(o7);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    iA1 = ((api.java.util.ArrayDeque) o4).isEmpty();
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    arg1 = ((api.io.sentry.android.core.AndroidProfiler) self).k;
                    o0 = "cpu_usage";
                    o1 = api.io.sentry.profilemeasurements.ProfileMeasurement.$allocate();
                    o5 = "percent";
                    ((api.io.sentry.profilemeasurements.ProfileMeasurement) o1).$init(o5, o4);
                    ((api.java.util.Map) arg1).put(o0, o1);
                case 18:
                    iA1 = ((api.java.util.ArrayDeque) o2).isEmpty();
                    if (iA1 != 0) { block = 20; continue; }
                case 19:
                    arg1 = ((api.io.sentry.android.core.AndroidProfiler) self).k;
                    o0 = "memory_footprint";
                    o1 = api.io.sentry.profilemeasurements.ProfileMeasurement.$allocate();
                    o4 = "byte";
                    ((api.io.sentry.profilemeasurements.ProfileMeasurement) o1).$init(o4, o2);
                    ((api.java.util.Map) arg1).put(o0, o1);
                case 20:
                    iA1 = ((api.java.util.ArrayDeque) o3).isEmpty();
                    if (iA1 != 0) { block = 24; continue; }
                case 21:
                    arg1 = ((api.io.sentry.android.core.AndroidProfiler) self).k;
                    o0 = "memory_native_footprint";
                    o1 = api.io.sentry.profilemeasurements.ProfileMeasurement.$allocate();
                    o2 = "byte";
                    ((api.io.sentry.profilemeasurements.ProfileMeasurement) o1).$init(o2, o3);
                    ((api.java.util.Map) arg1).put(o0, o1);
                    block = 24; continue;
                case 22:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    throw (Throwable) o0;
                case 24:
                    return;
            }
        }
    }

    /** j()Lio/sentry/android/core/B$c; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l3 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.io.sentry.android.core.AndroidProfiler) self).c;
                        i1 = 0;
                        o1 = null;
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.io.sentry.android.core.AndroidProfiler) self).n;
                        o3 = api.io.sentry.SentryLevel.WARNING;
                        o4 = "Disabling profiling because intervaUs is set to %d";
                        o0 = api.java.lang.Integer.valueOf(i0);
                        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                        ((api.io.sentry.ILogger) o2).c(o3, o4, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 4:
                    o0 = caughtError;
                    block = 22; continue;
                case 5:
                    try {
                        i0 = ((api.io.sentry.android.core.AndroidProfiler) self).o;
                        i2 = 0;
                        o2 = null;
                        if (i0 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).n;
                        o3 = api.io.sentry.SentryLevel.WARNING;
                        o4 = "Profiling has already started...";
                        o2 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) o0).c(o3, o4, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 8:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).l;
                        i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    i3 = 21;
                    if (i0 >= i3) { block = 11; continue; }
                case 10:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 11:
                    try {
                        o0 = api.java.io.File.$allocate();
                        o3 = ((api.io.sentry.android.core.AndroidProfiler) self).b;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = api.java.util.UUID.randomUUID();
                        ((api.java.lang.StringBuilder) o4).append$2(o5);
                        o5 = ".trace";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.java.io.File) o0).$init(o3, o4);
                        ((api.io.sentry.android.core.AndroidProfiler) self).e = o0;
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).k;
                        ((api.java.util.Map) o0).clear();
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).h;
                        ((api.java.util.ArrayDeque) o0).clear();
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).i;
                        ((api.java.util.ArrayDeque) o0).clear();
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).j;
                        ((api.java.util.ArrayDeque) o0).clear();
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).g;
                        o3 = api.io.sentry.android.core.AndroidProfiler$a.$allocate();
                        ((api.io.sentry.android.core.AndroidProfiler$a) o3).$init(self);
                        o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).m(o3);
                        ((api.io.sentry.android.core.AndroidProfiler) self).f = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).m;
                        o3 = api.io.sentry.android.core.A.$allocate();
                        ((api.io.sentry.android.core.A) o3).$init(self);
                        l4 = 30000L;
                        o0 = ((api.io.sentry.ISentryExecutorService) o0).b(o3, l4);
                        ((api.io.sentry.android.core.AndroidProfiler) self).d = o0;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    block = 16; continue;
                case 14:
                    o0 = caughtError;
                case 15:
                    try {
                        o3 = ((api.io.sentry.android.core.AndroidProfiler) self).n;
                        o4 = api.io.sentry.SentryLevel.ERROR;
                        o5 = "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?";
                        ((api.io.sentry.ILogger) o3).b(o4, o5, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    try {
                        l3 = api.android.os.SystemClock.elapsedRealtimeNanos();
                        ((api.io.sentry.android.core.AndroidProfiler) self).a = l3;
                        o10 = api.io.sentry.DateUtils.c();
                        l8 = api.android.os.Process.getElapsedCpuTime();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidProfiler) self).e;
                        o0 = ((api.java.io.File) o0).getPath();
                        i3 = ((api.io.sentry.android.core.AndroidProfiler) self).c;
                        i4 = 0x2dc6c0;
                        api.android.os.Debug.startMethodTracingSampling(o0, i4, i3);
                        i0 = 1;
                        ((api.io.sentry.android.core.AndroidProfiler) self).o = i0;
                        o0 = api.io.sentry.android.core.AndroidProfiler$c.$allocate();
                        l6 = ((api.io.sentry.android.core.AndroidProfiler) self).a;
                        o5 = o0;
                        ((api.io.sentry.android.core.AndroidProfiler$c) o5).$init(l6, l8, o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 19:
                    o0 = caughtError;
                case 20:
                    try {
                        ((api.io.sentry.android.core.AndroidProfiler) self).g(i2, o1);
                        o3 = ((api.io.sentry.android.core.AndroidProfiler) self).n;
                        o4 = api.io.sentry.SentryLevel.ERROR;
                        o5 = "Unable to start a profile: ";
                        ((api.io.sentry.ILogger) o3).b(o4, o5, o0);
                        ((api.io.sentry.android.core.AndroidProfiler) self).o = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 22:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
