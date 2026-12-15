package lowered.io.sentry.android.core;

/** AndroidTransactionProfiler.java (io.sentry.android.core.D) */
public final class AndroidTransactionProfiler {
    /** Landroid/content/Context; */
    public Object a;
    /** Lio/sentry/ILogger; */
    public Object b;
    public String c;
    public boolean d;
    public int e;
    /** Lio/sentry/Y; */
    public Object f;
    /** Lio/sentry/android/core/T; */
    public Object g;
    public boolean h;
    public int i;
    /** Lio/sentry/android/core/internal/util/u; */
    public Object j;
    /** Lio/sentry/W0; */
    public Object k;
    /** Lio/sentry/android/core/B; */
    public Object l;
    public long m;
    public long n;
    /** Ljava/util/Date; */
    public Object o;

    /** <init>(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/T;Lio/sentry/android/core/internal/util/u;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i6 = 0, i7 = 0;
        o4 = ((api.io.sentry.SentryOptions) arg2).getLogger();
        o5 = ((api.io.sentry.SentryOptions) arg2).getProfilingTracesDirPath();
        i6 = ((api.io.sentry.SentryOptions) arg2).isProfilingEnabled();
        i7 = ((api.io.sentry.SentryOptions) arg2).getProfilingTracesHz();
        o8 = ((api.io.sentry.SentryOptions) arg2).getExecutorService();
        o0 = self;
        o1 = arg1;
        o2 = arg3;
        o3 = arg4;
        ((api.io.sentry.android.core.AndroidTransactionProfiler) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** <init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/internal/util/u;Lio/sentry/ILogger;Ljava/lang/String;ZILio/sentry/Y;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).h = i0;
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).i = i0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).l = o0;
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        o0 = "The application context is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).a = arg1;
        arg1 = "ILogger is required";
        arg1 = api.io.sentry.util.Objects.c(arg4, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ILogger.class);
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).b = arg1;
        arg1 = "SentryFrameMetricsCollector is required";
        arg1 = api.io.sentry.util.Objects.c(arg3, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.class);
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).j = arg1;
        arg1 = "The BuildInfoProvider is required.";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.BuildInfoProvider.class);
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).g = arg1;
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).c = arg5;
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).d = arg6;
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).e = arg7;
        arg1 = "The ISentryExecutorService is required.";
        arg1 = api.io.sentry.util.Objects.c(arg8, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ISentryExecutorService.class);
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).f = arg1;
        arg1 = api.io.sentry.DateUtils.c();
        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).o = arg1;
        return;
    }

    /** c()Ljava/util/List; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.AndroidTransactionProfiler.f();
        return o0;
    }

    /** f()Ljava/util/List; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.internal.util.CpuInfoUtils.a();
        o0 = ((api.io.sentry.android.core.internal.util.CpuInfoUtils) o0).c();
        return o0;
    }

    /** a(Lio/sentry/b0;Ljava/util/List;Lio/sentry/q2;)Lio/sentry/V0; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o1 = ((api.io.sentry.ITransaction) arg1).getName();
                        o0 = ((api.io.sentry.ITransaction) arg1).n();
                        o2 = ((api.io.sentry.protocol.SentryId) o0).$toString();
                        arg1 = ((api.io.sentry.ISpan) arg1).q();
                        arg1 = ((api.io.sentry.SpanContext) arg1).k();
                        o3 = ((api.io.sentry.protocol.SentryId) arg1).$toString();
                        i4 = 0;
                        o4 = null;
                        o0 = self;
                        o5 = arg2;
                        o6 = arg3;
                        arg1 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o0).h(o1, o2, o3, i4, o5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lio/sentry/b0;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l1 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).i;
                        if (i0 <= 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).k;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o0 = api.io.sentry.ProfilingTransactionData.$allocate();
                        l1 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).m;
                        o1 = api.java.lang.Long.valueOf(l1);
                        l2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).n;
                        o2 = api.java.lang.Long.valueOf(l2);
                        ((api.io.sentry.ProfilingTransactionData) o0).$init(arg1, o1, o2);
                        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).k = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.io.sentry.ProfilingTransactionData) o0).i();
                    o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).k;
                    o3 = ((api.io.sentry.ProfilingTransactionData) o0).h();
                    o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).k;
                    o4 = ((api.io.sentry.ProfilingTransactionData) o0).j();
                    o0 = api.io.sentry.HubAdapter.a();
                    o7 = ((api.io.sentry.HubAdapter) o0).v();
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).h(o2, o3, o4, i5, o6, o7);
                    block = 4; continue;
                case 2:
                    i0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).i;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + -1;
                    ((api.io.sentry.android.core.AndroidTransactionProfiler) self).i = i0;
                case 4:
                    o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).l;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.io.sentry.android.core.AndroidProfiler) o0).f();
                case 6:
                    return;
            }
        }
    }

    /** d()Landroid/app/ActivityManager$MemoryInfo; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Error getting MemoryInfo.";
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).a;
                        o3 = "activity";
                        o2 = ((api.android.content.Context) o2).getSystemService(o3);
                        o2 = bridge.Runtime.cast(o2, api.android.app.ActivityManager.class);
                        o3 = api.android.app.ActivityManager$MemoryInfo.$allocate();
                        ((api.android.app.ActivityManager$MemoryInfo) o3).$init();
                        if (o2 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.android.app.ActivityManager) o2).getMemoryInfo(o3);
                        return o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o2 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).b;
                        o3 = api.io.sentry.SentryLevel.INFO;
                        i4 = 0;
                        o4 = null;
                        o4 = new api.java.lang.Object[i4];
                        ((api.io.sentry.ILogger) o2).c(o3, o0, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    return o1;
                case 6:
                    o3 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).b;
                    o4 = api.io.sentry.SentryLevel.ERROR;
                    ((api.io.sentry.ILogger) o3).b(o4, o0, o2);
                    return o1;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0;
        long l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).h;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.io.sentry.android.core.AndroidTransactionProfiler) self).h = i0;
                    i0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).d;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).b;
                    o2 = api.io.sentry.SentryLevel.INFO;
                    o3 = "Profiling is disabled in options.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    return;
                case 4:
                    o5 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).c;
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).b;
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Disabling profiling because no profiling traces dir path is defined in options.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    return;
                case 6:
                    i0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).e;
                    if (i0 > 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).b;
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o3 = "Disabling profiling because trace rate is set to %d";
                    ((api.io.sentry.ILogger) o1).c(o2, o3, o0);
                    return;
                case 8:
                    o0 = api.io.sentry.android.core.AndroidProfiler.$allocate();
                    o1 = api.java.util.concurrent.TimeUnit.SECONDS;
                    l2 = 1L;
                    l1 = ((api.java.util.concurrent.TimeUnit) o1).toMicros(l2);
                    i1 = (int) l1;
                    i2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).e;
                    i6 = i1 / i2;
                    o7 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).j;
                    o8 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).f;
                    o9 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).b;
                    o10 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).g;
                    o4 = o0;
                    ((api.io.sentry.android.core.AndroidProfiler) o4).$init(o5, i6, o7, o8, o9, o10);
                    ((api.io.sentry.android.core.AndroidTransactionProfiler) self).l = o0;
                    return;
            }
        }
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).l;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.io.sentry.android.core.AndroidProfiler) o0).j();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    l1 = ((api.io.sentry.android.core.AndroidProfiler$c) o0).a;
                    ((api.io.sentry.android.core.AndroidTransactionProfiler) self).m = l1;
                    l1 = ((api.io.sentry.android.core.AndroidProfiler$c) o0).b;
                    ((api.io.sentry.android.core.AndroidTransactionProfiler) self).n = l1;
                    o0 = ((api.io.sentry.android.core.AndroidProfiler$c) o0).c;
                    ((api.io.sentry.android.core.AndroidTransactionProfiler) self).o = o0;
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lio/sentry/q2;)Lio/sentry/V0; */
    public static Object h(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l9 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o8 = arg3;
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).l;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o3;
                case 4:
                    try {
                        o2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).g;
                        i2 = ((api.io.sentry.android.core.BuildInfoProvider) o2).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    i4 = 22;
                    if (i2 >= i4) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(self);
                    return o3;
                case 7:
                    try {
                        o2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).k;
                        if (o2 == null) { block = 40; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.io.sentry.ProfilingTransactionData) o2).h();
                        o7 = arg2;
                        i2 = ((api.java.lang.String) o2).$equals(o7);
                        if (i2 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        block = 40; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        i2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).i;
                        i4 = 1;
                        if (i2 <= 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        i2 = i2 - i4;
                        ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).i = i2;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).b;
                        o5 = api.io.sentry.SentryLevel.DEBUG;
                        o6 = "Transaction %s (%s) finished.";
                        o9 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o8};
                        ((api.io.sentry.ILogger) o2).c(o5, o6, o9);
                        i2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).i;
                        if (i2 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).k;
                        if (o0 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        l4 = api.android.os.SystemClock.elapsedRealtimeNanos();
                        o2 = api.java.lang.Long.valueOf(l4);
                        l4 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).m;
                        o4 = api.java.lang.Long.valueOf(l4);
                        l5 = api.android.os.Process.getElapsedCpuTime();
                        o5 = api.java.lang.Long.valueOf(l5);
                        l6 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).n;
                        o6 = api.java.lang.Long.valueOf(l6);
                        ((api.io.sentry.ProfilingTransactionData) o0).k(o2, o4, o5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(self);
                    return o3;
                case 17:
                    try {
                        o2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).l;
                        i5 = 0;
                        o5 = null;
                        o6 = arg5;
                        o2 = ((api.io.sentry.android.core.AndroidProfiler) o2).g(i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    bridge.Runtime.unlock(self);
                    return o3;
                case 20:
                    try {
                        l9 = ((api.io.sentry.android.core.AndroidProfiler$b) o2).a;
                        l11 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).m;
                        l9 = l9 - l11;
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init(i4);
                        o4 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).k;
                        if (o4 == null) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 21:
                    try {
                        ((api.java.util.List) o6).add(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 22:
                    try {
                        ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).k = o3;
                        ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).i = i5;
                        o3 = "0";
                        o4 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).d();
                        if (o4 == null) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 23:
                    try {
                        l3 = ((api.android.app.ActivityManager$MemoryInfo) o4).totalMem;
                        o3 = api.java.lang.Long.$toString(l3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 24:
                    try {
                        o17 = o3;
                        o3 = api.android.os.Build.SUPPORTED_ABIS;
                        o4 = ((api.java.util.List) o6).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 25:
                    try {
                        i11 = ((api.java.util.Iterator) o4).hasNext();
                        if (i11 == 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 26:
                    try {
                        o11 = ((api.java.util.Iterator) o4).next();
                        o11 = bridge.Runtime.cast(o11, api.io.sentry.ProfilingTransactionData.class);
                        l12 = ((api.io.sentry.android.core.AndroidProfiler$b) o2).a;
                        o12 = api.java.lang.Long.valueOf(l12);
                        l13 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).m;
                        o13 = api.java.lang.Long.valueOf(l13);
                        l14 = ((api.io.sentry.android.core.AndroidProfiler$b) o2).b;
                        o14 = api.java.lang.Long.valueOf(l14);
                        arg5 = o6;
                        l5 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).n;
                        o5 = api.java.lang.Long.valueOf(l5);
                        ((api.io.sentry.ProfilingTransactionData) o11).k(o12, o13, o14, o5);
                        o6 = arg5;
                        i5 = 0;
                        o5 = null;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 27:
                    try {
                        arg5 = o6;
                        o23 = api.io.sentry.ProfilingTraceData.$allocate();
                        o4 = ((api.io.sentry.android.core.AndroidProfiler$b) o2).c;
                        o5 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).o;
                        o9 = api.java.lang.Long.$toString(l9);
                        o6 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).g;
                        i10 = ((api.io.sentry.android.core.BuildInfoProvider) o6).d();
                        if (o3 == null) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 28:
                    try {
                        i6 = java.lang.reflect.Array.getLength(o3);
                        if (i6 <= 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 29:
                    try {
                        i6 = 0;
                        o6 = null;
                        o3 = ((Object[]) o3)[i6];
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 30:
                    try {
                        o11 = o3;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 31:
                    try {
                        o3 = "";
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 32:
                    try {
                        o12 = api.io.sentry.android.core.C.$allocate();
                        ((api.io.sentry.android.core.C) o12).$init();
                        o3 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).g;
                        o13 = ((api.io.sentry.android.core.BuildInfoProvider) o3).b();
                        o3 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).g;
                        o14 = ((api.io.sentry.android.core.BuildInfoProvider) o3).c();
                        o3 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).g;
                        o15 = ((api.io.sentry.android.core.BuildInfoProvider) o3).e();
                        o3 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).g;
                        o16 = ((api.io.sentry.android.core.BuildInfoProvider) o3).f();
                        o18 = ((api.io.sentry.SentryOptions) arg6).getProguardUuid();
                        o19 = ((api.io.sentry.SentryOptions) arg6).getRelease();
                        o20 = ((api.io.sentry.SentryOptions) arg6).getEnvironment();
                        i3 = ((api.io.sentry.android.core.AndroidProfiler$b) o2).e;
                        if (i3 != 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 33:
                    try {
                        if (arg4 == 0) { block = 35; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 34:
                    try {
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 35:
                    try {
                        o3 = "normal";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 36:
                    try {
                        o21 = o3;
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 37:
                    try {
                        o3 = "timeout";
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 38:
                    try {
                        o6 = ((api.io.sentry.android.core.AndroidProfiler$b) o2).d;
                        o2 = o23;
                        o3 = o4;
                        o4 = o5;
                        o5 = arg5;
                        o22 = o6;
                        o6 = arg1;
                        o7 = arg2;
                        o8 = arg3;
                        ((api.io.sentry.ProfilingTraceData) o2).$init(o3, o4, o5, o6, o7, o8, o9, i10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 39:
                    bridge.Runtime.unlock(self);
                    return o23;
                case 40:
                    try {
                        o2 = ((api.io.sentry.android.core.AndroidTransactionProfiler) o1).b;
                        o4 = api.io.sentry.SentryLevel.INFO;
                        o5 = "Transaction %s (%s) finished, but was not currently being profiled. Skipping";
                        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o8};
                        ((api.io.sentry.ILogger) o2).c(o4, o5, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 41:
                    bridge.Runtime.unlock(self);
                    return o3;
                case 42:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).i;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).g;
                        i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    i1 = 22;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).e();
                        i0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).i;
                        i1 = 1;
                        i0 = i0 + i1;
                        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).i = i0;
                        i2 = 0;
                        o2 = null;
                        if (i0 != i1) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).g();
                        if (i0 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).b;
                        o1 = api.io.sentry.SentryLevel.DEBUG;
                        o3 = "Profiler started.";
                        o2 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).i;
                        i0 = i0 - i1;
                        ((api.io.sentry.android.core.AndroidTransactionProfiler) self).i = i0;
                        o0 = ((api.io.sentry.android.core.AndroidTransactionProfiler) self).b;
                        o1 = api.io.sentry.SentryLevel.WARNING;
                        o3 = "A profile is already running. This profile will be ignored.";
                        o2 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(self);
                    return;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
