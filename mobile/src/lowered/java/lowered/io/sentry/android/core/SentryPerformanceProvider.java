package lowered.io.sentry.android.core;

/** SentryPerformanceProvider.java (io.sentry.android.core.SentryPerformanceProvider) */
public final class SentryPerformanceProvider {
    public static long m;
    /** Landroid/app/Application; */
    public Object i;
    /** Landroid/app/Application$ActivityLifecycleCallbacks; */
    public Object j;
    /** Lio/sentry/ILogger; */
    public Object k;
    /** Lio/sentry/android/core/T; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        long l0 = 0L;
        l0 = api.android.os.SystemClock.uptimeMillis();
        api.io.sentry.android.core.SentryPerformanceProvider.m = l0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.io.sentry.android.core.EmptySecureContentProvider) self).$init();
        o0 = api.io.sentry.android.core.AndroidLogger.$allocate();
        ((api.io.sentry.android.core.AndroidLogger) o0).$init();
        ((api.io.sentry.android.core.SentryPerformanceProvider) self).k = o0;
        o1 = api.io.sentry.android.core.BuildInfoProvider.$allocate();
        ((api.io.sentry.android.core.BuildInfoProvider) o1).$init(o0);
        ((api.io.sentry.android.core.SentryPerformanceProvider) self).l = o1;
        return;
    }

    /** a(Lio/sentry/android/core/performance/e;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.android.content.ContentProvider) self).getContext();
                    i0 = 0;
                    o0 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).k;
                    o1 = api.io.sentry.SentryLevel.FATAL;
                    o2 = "App. Context from ContentProvider is null";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg1).c(o1, o2, o0);
                    return;
                case 2:
                    o2 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).l;
                    i2 = ((api.io.sentry.android.core.BuildInfoProvider) o2).d();
                    i3 = 21;
                    if (i2 >= i3) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.io.sentry.android.core.AndroidOptionsInitializer.d(o1);
                    o3 = api.java.io.File.$allocate();
                    o4 = "app_start_profiling_config";
                    ((api.java.io.File) o3).$init(o2, o4);
                    i2 = ((api.java.io.File) o3).exists();
                    if (i2 == 0) { block = 35; continue; }
                case 5:
                    i2 = ((api.java.io.File) o3).canRead();
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    block = 35; continue;
                case 7:
                    try {
                        o9 = api.java.io.BufferedReader.$allocate();
                        o2 = api.java.io.InputStreamReader.$allocate();
                        o4 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o4).$init(o3);
                        ((api.java.io.InputStreamReader) o2).$init(o4);
                        ((api.java.io.BufferedReader) o9).$init(o2);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        o2 = api.io.sentry.JsonSerializer.$allocate();
                        o3 = api.io.sentry.SentryOptions.empty();
                        ((api.io.sentry.JsonSerializer) o2).$init(o3);
                        o3 = api.io.sentry.SentryAppStartProfilingOptions.class;
                        o2 = ((api.io.sentry.JsonSerializer) o2).c(o9, o3);
                        o2 = bridge.Runtime.cast(o2, api.io.sentry.SentryAppStartProfilingOptions.class);
                        if (o2 != null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).k;
                        o1 = api.io.sentry.SentryLevel.WARNING;
                        o2 = "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.";
                        o0 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) arg1).c(o1, o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    try {
                        ((api.java.io.Reader) o9).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    return;
                case 12:
                    arg1 = caughtError;
                    block = 33; continue;
                case 13:
                    arg1 = caughtError;
                    block = 34; continue;
                case 14:
                    arg1 = caughtError;
                    block = 28; continue;
                case 15:
                    try {
                        i3 = ((api.io.sentry.SentryAppStartProfilingOptions) o2).f();
                        if (i3 != 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).k;
                        o1 = api.io.sentry.SentryLevel.INFO;
                        o2 = "Profiling is not enabled. App start profiling will not start.";
                        o0 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) arg1).c(o1, o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    try {
                        ((api.java.io.Reader) o9).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    return;
                case 19:
                    try {
                        o3 = api.io.sentry.TracesSamplingDecision.$allocate();
                        i4 = ((api.io.sentry.SentryAppStartProfilingOptions) o2).g();
                        o4 = api.java.lang.Boolean.valueOf(i4);
                        o5 = ((api.io.sentry.SentryAppStartProfilingOptions) o2).d();
                        i6 = ((api.io.sentry.SentryAppStartProfilingOptions) o2).e();
                        o6 = api.java.lang.Boolean.valueOf(i6);
                        o7 = ((api.io.sentry.SentryAppStartProfilingOptions) o2).a();
                        ((api.io.sentry.TracesSamplingDecision) o3).$init(o4, o5, o6, o7);
                        ((api.io.sentry.android.core.performance.AppStartMetrics) arg1).t(o3);
                        o4 = ((api.io.sentry.TracesSamplingDecision) o3).b();
                        i4 = ((api.java.lang.Boolean) o4).booleanValue();
                        if (i4 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 20:
                    try {
                        o3 = ((api.io.sentry.TracesSamplingDecision) o3).d();
                        i3 = ((api.java.lang.Boolean) o3).booleanValue();
                        if (i3 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 21:
                    try {
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 22:
                    try {
                        o3 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).k;
                        o4 = api.io.sentry.SentryLevel.DEBUG;
                        o5 = "App start profiling started.";
                        o0 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) o3).c(o4, o5, o0);
                        o10 = api.io.sentry.android.core.AndroidTransactionProfiler.$allocate();
                        o3 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).l;
                        o4 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.$allocate();
                        o0 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).k;
                        o5 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).l;
                        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o4).$init(o1, o0, o5);
                        o5 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).k;
                        o6 = ((api.io.sentry.SentryAppStartProfilingOptions) o2).b();
                        i7 = ((api.io.sentry.SentryAppStartProfilingOptions) o2).f();
                        i8 = ((api.io.sentry.SentryAppStartProfilingOptions) o2).c();
                        o11 = api.io.sentry.SentryExecutorService.$allocate();
                        ((api.io.sentry.SentryExecutorService) o11).$init();
                        o0 = o10;
                        o2 = o3;
                        o3 = o4;
                        o4 = o5;
                        o5 = o6;
                        i6 = i7;
                        i7 = i8;
                        o8 = o11;
                        ((api.io.sentry.android.core.AndroidTransactionProfiler) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8);
                        ((api.io.sentry.android.core.performance.AppStartMetrics) arg1).s(o10);
                        ((api.io.sentry.ITransactionProfiler) o10).start();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 23:
                    try {
                        ((api.java.io.Reader) o9).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 24:
                    block = 35; continue;
                case 25:
                    try {
                        arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).k;
                        o1 = api.io.sentry.SentryLevel.DEBUG;
                        o2 = "App start profiling was not sampled. It will not start.";
                        o0 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) arg1).c(o1, o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 26:
                    try {
                        ((api.java.io.Reader) o9).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 27:
                    return;
                case 28:
                    try {
                        ((api.java.io.Reader) o9).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    block = 32; continue;
                case 30:
                    o0 = caughtError;
                case 31:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 32:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 33:
                    o0 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).k;
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error reading app start profiling config file. ";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    block = 35; continue;
                case 34:
                    o0 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).k;
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "App start profiling config file not found. ";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 35:
                    return;
            }
        }
    }

    /** attachInfo(Landroid/content/Context;Landroid/content/pm/ProviderInfo;)V */
    public static void attachInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.SentryPerformanceProvider.class;
                    o0 = ((api.java.lang.Class) o0).getName();
                    o1 = ((api.android.content.pm.ProviderInfo) arg2).authority;
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.content.ContentProvider) self).$parent$attachInfo(arg1, arg2);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "An applicationId is required to fulfill the manifest placeholder.";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Landroid/content/Context;Lio/sentry/android/core/performance/e;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) arg2).o();
                    l1 = api.io.sentry.android.core.SentryPerformanceProvider.m;
                    ((api.io.sentry.android.core.performance.TimeSpan) o0).u(l1);
                    o0 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).l;
                    i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    i1 = 24;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg1 instanceof api.android.app.Application ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Application.class);
                    ((api.io.sentry.android.core.SentryPerformanceProvider) self).i = arg1;
                case 4:
                    arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).i;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    arg1 = ((api.io.sentry.android.core.performance.AppStartMetrics) arg2).h();
                    l0 = api.android.os.Process.getStartUptimeMillis();
                    ((api.io.sentry.android.core.performance.TimeSpan) arg1).u(l0);
                    arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).i;
                    ((api.io.sentry.android.core.performance.AppStartMetrics) arg2).r(arg1);
                    arg1 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).$init(i0);
                    o0 = api.io.sentry.android.core.SentryPerformanceProvider$a.$allocate();
                    ((api.io.sentry.android.core.SentryPerformanceProvider$a) o0).$init(self, arg2, arg1);
                    ((api.io.sentry.android.core.SentryPerformanceProvider) self).j = o0;
                    arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).i;
                    ((api.android.app.Application) arg1).registerActivityLifecycleCallbacks(o0);
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                        o1 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).o();
                        ((api.io.sentry.android.core.performance.TimeSpan) o1).w();
                        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).h();
                        ((api.io.sentry.android.core.performance.TimeSpan) o0).w();
                        o0 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).i;
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.android.core.SentryPerformanceProvider) self).j;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.android.app.Application) o0).unregisterActivityLifecycleCallbacks(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    block = 7; continue;
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getType(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object getType(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** onCreate()Z */
    public static int onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
        o1 = ((api.android.content.ContentProvider) self).getContext();
        ((api.io.sentry.android.core.SentryPerformanceProvider) self).b(o1, o0);
        ((api.io.sentry.android.core.SentryPerformanceProvider) self).a(o0);
        i0 = 1;
        return i0;
    }

    /** shutdown()V */
    public static void shutdown(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                        o1 = ((api.io.sentry.android.core.performance.AppStartMetrics) o1).f();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.io.sentry.ITransactionProfiler) o1).close();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }
}
