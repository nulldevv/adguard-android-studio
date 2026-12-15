package lowered.io.sentry.android.core.internal.util;

/** SentryFrameMetricsCollector.java (io.sentry.android.core.internal.util.u) */
public final class SentryFrameMetricsCollector {
    public static long u;
    public static long v;
    /** Lio/sentry/android/core/T; */
    public Object e;
    /** Ljava/util/Set; */
    public Object i;
    /** Lio/sentry/ILogger; */
    public Object j;
    /** Landroid/os/Handler; */
    public Object k;
    /** Ljava/lang/ref/WeakReference; */
    public Object l;
    /** Ljava/util/Map; */
    public Object m;
    public boolean n;
    /** Lio/sentry/android/core/internal/util/u$c; */
    public Object o;
    /** Landroid/view/Window$OnFrameMetricsAvailableListener; */
    public Object p;
    /** Landroid/view/Choreographer; */
    public Object q;
    /** Ljava/lang/reflect/Field; */
    public Object r;
    public long s;
    public long t;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L, l1 = 0L;
        o0 = api.java.util.concurrent.TimeUnit.SECONDS;
        l1 = 1L;
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toNanos(l1);
        api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.u = l0;
        o0 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
        l1 = 700L;
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toNanos(l1);
        api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.v = l0;
        return;
    }

    /** <init>(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector$a.$allocate();
        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector$a) o0).$init();
        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;Lio/sentry/android/core/internal/util/u$c;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA4 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArraySet) o0).$init();
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).i = o0;
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).m = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).n = i0;
                    l0 = 0L;
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).s = l0;
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).t = l0;
                    arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
                    o0 = "The context is required";
                    arg1 = api.io.sentry.util.Objects.c(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
                    o0 = "Logger is required";
                    o0 = api.io.sentry.util.Objects.c(arg2, o0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.ILogger.class);
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).j = o0;
                    o0 = "BuildInfoProvider is required";
                    o0 = api.io.sentry.util.Objects.c(arg3, o0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.BuildInfoProvider.class);
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).e = o0;
                    o0 = "WindowFrameMetricsManager is required";
                    arg4 = api.io.sentry.util.Objects.c(arg4, o0);
                    arg4 = bridge.Runtime.cast(arg4, api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector$c.class);
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).o = arg4;
                    iA4 = (arg1 instanceof api.android.app.Application ? 1 : 0);
                    if (iA4 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA4 = ((api.io.sentry.android.core.BuildInfoProvider) arg3).d();
                    i0 = 24;
                    if (iA4 >= i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    iA4 = 1;
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).n = iA4;
                    o0 = api.android.os.HandlerThread.$allocate();
                    o1 = "io.sentry.android.core.internal.util.SentryFrameMetricsCollector";
                    ((api.android.os.HandlerThread) o0).$init(o1);
                    o1 = api.io.sentry.android.core.internal.util.r.$allocate();
                    ((api.io.sentry.android.core.internal.util.r) o1).$init(arg2);
                    ((api.java.lang.Thread) o0).setUncaughtExceptionHandler(o1);
                    ((api.java.lang.Thread) o0).start();
                    o1 = api.android.os.Handler.$allocate();
                    o0 = ((api.android.os.HandlerThread) o0).getLooper();
                    ((api.android.os.Handler) o1).$init(o0);
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).k = o1;
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Application.class);
                    ((api.android.app.Application) arg1).registerActivityLifecycleCallbacks(self);
                    arg1 = api.android.os.Handler.$allocate();
                    o0 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) arg1).$init(o0);
                    o0 = api.io.sentry.android.core.internal.util.s.$allocate();
                    ((api.io.sentry.android.core.internal.util.s) o0).$init(self, arg2);
                    ((api.android.os.Handler) arg1).post(o0);
                case 5:
                    try {
                        arg1 = api.android.view.Choreographer.class;
                        o0 = "mLastFrameTimeNanos";
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredField(o0);
                        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).r = arg1;
                        ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(iA4);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    arg4 = api.io.sentry.SentryLevel.ERROR;
                    o0 = "Unable to get the frame timestamp from the choreographer: ";
                    ((api.io.sentry.ILogger) arg2).b(arg4, o0, arg1);
                case 8:
                    arg1 = api.io.sentry.android.core.internal.util.t.$allocate();
                    ((api.io.sentry.android.core.internal.util.t) arg1).$init(self, arg3);
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).p = arg1;
                    return;
            }
        }
    }

    /** a(Lio/sentry/android/core/internal/util/u;Lio/sentry/ILogger;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) arg1).j(arg2);
        return;
    }

    /** b(Lio/sentry/ILogger;Ljava/lang/Thread;Ljava/lang/Throwable;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.i(arg1, arg2, arg3);
        return;
    }

    /** c(Lio/sentry/android/core/internal/util/u;Lio/sentry/android/core/T;Landroid/view/Window;Landroid/view/FrameMetrics;I)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) arg1).k(arg2, arg3, arg4, arg5);
        return;
    }

    /** g(J)Z */
    public static int g(long arg1) throws Throwable {
        Object oA0 = null;
        int iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.v;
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

    /** h(JJ)Z */
    public static int h(long arg1, long arg2) throws Throwable {
        Object oA0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = Long.compare(arg1, arg2);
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

    /** i(Lio/sentry/ILogger;Ljava/lang/Thread;Ljava/lang/Throwable;)V */
    public static void i(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        arg2 = api.io.sentry.SentryLevel.ERROR;
        o0 = "Error during frames measurements.";
        ((api.io.sentry.ILogger) arg1).b(arg2, o0, arg3);
        return;
    }

    /** d(Landroid/view/FrameMetrics;)J */
    public static long d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = 0;
        o0 = null;
        l0 = ((api.android.view.FrameMetrics) arg1).getMetric(i0);
        i2 = 1;
        l2 = ((api.android.view.FrameMetrics) arg1).getMetric(i2);
        l0 = l0 + l2;
        i2 = 2;
        l2 = ((api.android.view.FrameMetrics) arg1).getMetric(i2);
        l0 = l0 + l2;
        i2 = 3;
        l2 = ((api.android.view.FrameMetrics) arg1).getMetric(i2);
        l0 = l0 + l2;
        i2 = 4;
        l2 = ((api.android.view.FrameMetrics) arg1).getMetric(i2);
        l0 = l0 + l2;
        i2 = 5;
        l2 = ((api.android.view.FrameMetrics) arg1).getMetric(i2);
        l0 = l0 + l2;
        return l0;
    }

    /** e(Landroid/view/FrameMetrics;)J */
    public static long e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).e;
                    i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    i1 = 26;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    l0 = ((api.android.view.FrameMetrics) arg1).getMetric(i0);
                    return l0;
                case 2:
                    l0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).f();
                    return l0;
            }
        }
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).q;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).r;
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    try {
                        o0 = ((api.java.lang.reflect.Field) o1).get(o0);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                        if (o0 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        l0 = ((api.java.lang.Long) o0).longValue();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return l0;
                case 5:
                    l0 = -1L;
                    return l0;
            }
        }
    }

    /** j(Lio/sentry/ILogger;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.view.Choreographer.getInstance();
                        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).q = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.";
                    ((api.io.sentry.ILogger) arg1).b(o1, o2, o0);
                case 3:
                    return;
            }
        }
    }

    /** k(Lio/sentry/android/core/T;Landroid/view/Window;Landroid/view/FrameMetrics;I)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o20 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i14 = 0, i15 = 0, i16 = 0, i19 = 0;
        long l1 = 0L, l2 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l17 = 0L, l21 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg3;
                    l2 = api.java.lang.System.nanoTime();
                    i4 = ((api.io.sentry.android.core.BuildInfoProvider) arg1).d();
                    i5 = 30;
                    if (i4 < i5) { block = 2; continue; }
                case 1:
                    o4 = ((api.android.view.Window) arg2).getContext();
                    o4 = api.io.sentry.android.core.internal.util.q.a(o4);
                    i4 = Float.floatToRawIntBits(((api.android.view.Display) o4).getRefreshRate());
                    block = 3; continue;
                case 2:
                    o4 = ((api.android.view.Window) arg2).getWindowManager();
                    o4 = ((api.android.view.WindowManager) o4).getDefaultDisplay();
                    i4 = Float.floatToRawIntBits(((api.android.view.Display) o4).getRefreshRate());
                case 3:
                    l5 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.u;
                    i7 = Float.floatToRawIntBits((float) l5);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i4));
                    l7 = (long) Float.intBitsToFloat(i7);
                    l14 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).d(o1);
                    l7 = l14 - l7;
                    l9 = 0L;
                    l17 = api.java.lang.Math.max(l9, l7);
                    l7 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).e(o1);
                    i1 = Long.compare(l7, l9);
                    if (i1 >= 0) { block = 5; continue; }
                case 4:
                    l7 = l2 - l14;
                case 5:
                    l1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).t;
                    l1 = api.java.lang.Math.max(l7, l1);
                    l7 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).s;
                    i3 = Long.compare(l1, l7);
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).s = l1;
                    l7 = l1 + l14;
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).t = l7;
                    i3 = Float.floatToRawIntBits((float) l5);
                    i5 = 0x3f800000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i5));
                    l5 = (long) Float.intBitsToFloat(i3);
                    i3 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.h(l14, l5);
                    if (i3 == 0) { block = 11; continue; }
                case 8:
                    i5 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.g(l14);
                    if (i5 == 0) { block = 11; continue; }
                case 9:
                    i5 = 1;
                case 10:
                    i19 = i5;
                    block = 12; continue;
                case 11:
                    i5 = 0;
                    o5 = null;
                    block = 10; continue;
                case 12:
                    o5 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).m;
                    o5 = ((api.java.util.Map) o5).values();
                    o20 = ((api.java.util.Collection) o5).iterator();
                case 13:
                    i5 = ((api.java.util.Iterator) o20).hasNext();
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    o5 = ((api.java.util.Iterator) o20).next();
                    o5 = bridge.Runtime.cast(o5, api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector$b.class);
                    l8 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).t;
                    l6 = l1;
                    l10 = l14;
                    l12 = l17;
                    l21 = l14;
                    i14 = i3;
                    i15 = i19;
                    i16 = i4;
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector$b) o5).d(l6, l8, l10, l12, i14, i15, Float.intBitsToFloat(i16));
                    l14 = l21;
                    block = 13; continue;
                case 15:
                    return;
            }
        }
    }

    /** l(Landroid/view/Window;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).l;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).l = o0;
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).p();
                    return;
            }
        }
    }

    /** m(Lio/sentry/android/core/internal/util/u$b;)Ljava/lang/String; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).n;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.util.UUID.randomUUID();
                    o0 = ((api.java.util.UUID) o0).$toString();
                    o1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).m;
                    ((api.java.util.Map) o1).put(o0, arg1);
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).p();
                    return o0;
            }
        }
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).n;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).m;
                    ((api.java.util.Map) o0).remove(arg1);
                case 4:
                    arg1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).l;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.Window.class);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    if (arg1 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).m;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).o(arg1);
                case 10:
                    return;
            }
        }
    }

    /** o(Landroid/view/Window;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).i;
                    i0 = ((api.java.util.Set) o0).contains(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).e;
                    i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    i1 = 24;
                    if (i0 < i1) { block = 5; continue; }
                case 2:
                    try {
                        o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).o;
                        o1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).p;
                        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector$c) o0).b(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).j;
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Failed to remove frameMetricsAvailableListener";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                case 5:
                    o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).i;
                    ((api.java.util.Set) o0).remove(arg1);
                case 6:
                    return;
            }
        }
    }

    /** onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** onActivityDestroyed(Landroid/app/Activity;)V */
    public static void onActivityDestroyed(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onActivityPaused(Landroid/app/Activity;)V */
    public static void onActivityPaused(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onActivityResumed(Landroid/app/Activity;)V */
    public static void onActivityResumed(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivitySaveInstanceState(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** onActivityStarted(Landroid/app/Activity;)V */
    public static void onActivityStarted(Object self, Object arg1) throws Throwable {
        arg1 = ((api.android.app.Activity) arg1).getWindow();
        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).l(arg1);
        return;
    }

    /** onActivityStopped(Landroid/app/Activity;)V */
    public static void onActivityStopped(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) arg1).getWindow();
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).o(o0);
                    o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).l;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    arg1 = ((api.android.app.Activity) arg1).getWindow();
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).l = arg1;
                case 3:
                    return;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.Window.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 11; continue; }
                case 4:
                    i1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).n;
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    o1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).i;
                    i1 = ((api.java.util.Set) o1).contains(o0);
                    if (i1 != 0) { block = 11; continue; }
                case 7:
                    o1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).m;
                    i1 = ((api.java.util.Map) o1).isEmpty();
                    if (i1 != 0) { block = 11; continue; }
                case 8:
                    o1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).e;
                    i1 = ((api.io.sentry.android.core.BuildInfoProvider) o1).d();
                    i2 = 24;
                    if (i1 < i2) { block = 11; continue; }
                case 9:
                    o1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).k;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).i;
                    ((api.java.util.Set) o1).add(o0);
                    o1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).o;
                    o2 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).p;
                    o3 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) self).k;
                    ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector$c) o1).a(o0, o2, o3);
                case 11:
                    return;
            }
        }
    }
}
