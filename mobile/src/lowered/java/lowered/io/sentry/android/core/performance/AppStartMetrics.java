package lowered.io.sentry.android.core.performance;

/** AppStartMetrics.java (io.sentry.android.core.performance.e) */
public final class AppStartMetrics {
    public static long t;
    /** Lio/sentry/android/core/performance/e; */
    public static volatile Object u;
    /** Lio/sentry/android/core/performance/e$a; */
    public Object e;
    public boolean i;
    /** Lio/sentry/android/core/performance/f; */
    public Object j;
    /** Lio/sentry/android/core/performance/f; */
    public Object k;
    /** Lio/sentry/android/core/performance/f; */
    public Object l;
    /** Ljava/util/Map; */
    public Object m;
    /** Ljava/util/List; */
    public Object n;
    /** Lio/sentry/c0; */
    public Object o;
    /** Lio/sentry/X2; */
    public Object p;
    /** Lio/sentry/z1; */
    public Object q;
    public boolean r;
    public boolean s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        long l0 = 0L;
        l0 = api.android.os.SystemClock.uptimeMillis();
        api.io.sentry.android.core.performance.AppStartMetrics.t = l0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter) self).$init();
        o0 = api.io.sentry.android.core.performance.AppStartMetrics$a.UNKNOWN;
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).e = o0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).i = i0;
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).o = o1;
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).p = o1;
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).q = o1;
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).r = i0;
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).s = i0;
        o0 = api.io.sentry.android.core.performance.TimeSpan.$allocate();
        ((api.io.sentry.android.core.performance.TimeSpan) o0).$init();
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).j = o0;
        o0 = api.io.sentry.android.core.performance.TimeSpan.$allocate();
        ((api.io.sentry.android.core.performance.TimeSpan) o0).$init();
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).k = o0;
        o0 = api.io.sentry.android.core.performance.TimeSpan.$allocate();
        ((api.io.sentry.android.core.performance.TimeSpan) o0).$init();
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).l = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).m = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).n = o0;
        i0 = api.io.sentry.android.core.ContextUtils.n();
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).i = i0;
        return;
    }

    /** a(Lio/sentry/android/core/performance/e;Landroid/app/Application;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.performance.AppStartMetrics) arg1).q(arg2);
        return;
    }

    /** b(Lio/sentry/android/core/performance/e;Landroid/app/Application;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.performance.AppStartMetrics) arg1).p(arg2);
        return;
    }

    /** n()Lio/sentry/android/core/performance/e; */
    public static Object n() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.u;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.class;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.io.sentry.android.core.performance.AppStartMetrics.u;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.io.sentry.android.core.performance.AppStartMetrics.$allocate();
                        ((api.io.sentry.android.core.performance.AppStartMetrics) o1).$init();
                        api.io.sentry.android.core.performance.AppStartMetrics.u = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) o1;
                case 8:
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.u;
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/android/core/performance/b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).n;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** d(Landroid/app/Application;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.os.Handler.$allocate();
        o1 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) o0).$init(o1);
        o1 = api.io.sentry.android.core.performance.d.$allocate();
        ((api.io.sentry.android.core.performance.d) o1).$init(self, arg1);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).n;
        ((api.java.util.ArrayList) o0).$init(o1);
        api.java.util.Collections.sort(o0);
        return o0;
    }

    /** f()Lio/sentry/c0; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).o;
        return o0;
    }

    /** g()Lio/sentry/X2; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).p;
        return o0;
    }

    /** h()Lio/sentry/android/core/performance/f; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).j;
        return o0;
    }

    /** i(Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/performance/f; */
    public static Object i(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).isEnablePerformanceV2();
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).h();
                    i0 = ((api.io.sentry.android.core.performance.TimeSpan) arg1).q();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).v(arg1);
                    return arg1;
                case 3:
                    arg1 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).o();
                    arg1 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).v(arg1);
                    return arg1;
            }
        }
    }

    /** j()Lio/sentry/android/core/performance/e$a; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).e;
        return o0;
    }

    /** k()Lio/sentry/android/core/performance/f; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).l;
        return o0;
    }

    /** l()J */
    public static long l(Object self) throws Throwable {
        long l0 = 0L;
        l0 = api.io.sentry.android.core.performance.AppStartMetrics.t;
        return l0;
    }

    /** m()Ljava/util/List; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).m;
        o1 = ((api.java.util.Map) o1).values();
        ((api.java.util.ArrayList) o0).$init(o1);
        api.java.util.Collections.sort(o0);
        return o0;
    }

    /** o()Lio/sentry/android/core/performance/f; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).k;
        return o0;
    }

    /** onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).i;
                    if (iA1 == 0) { block = 8; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).q;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg1 = api.io.sentry.SentryNanotimeDate.$allocate();
                    ((api.io.sentry.SentryNanotimeDate) arg1).$init();
                    ((api.io.sentry.android.core.performance.AppStartMetrics) self).q = arg1;
                    arg1 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).j;
                    lA1 = ((api.io.sentry.android.core.performance.TimeSpan) arg1).l();
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).j;
                    i0 = ((api.io.sentry.android.core.performance.TimeSpan) o0).r();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).j;
                    l0 = ((api.io.sentry.android.core.performance.TimeSpan) o0).i();
                    block = 6; continue;
                case 5:
                    l0 = api.java.lang.System.currentTimeMillis();
                case 6:
                    l0 = l0 - lA1;
                    arg1 = api.java.util.concurrent.TimeUnit.MINUTES;
                    l2 = 1L;
                    lA1 = ((api.java.util.concurrent.TimeUnit) arg1).toMillis(l2);
                    iA1 = Long.compare(l0, lA1);
                    if (iA1 <= 0) { block = 8; continue; }
                case 7:
                    iA1 = 1;
                    ((api.io.sentry.android.core.performance.AppStartMetrics) self).r = iA1;
                case 8:
                    return;
            }
        }
    }

    /** p(Landroid/app/Application;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).q;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.performance.AppStartMetrics) self).i = i0;
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).o;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.io.sentry.ITransactionProfiler) o0).isRunning();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).o;
                    ((api.io.sentry.ITransactionProfiler) o0).close();
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.performance.AppStartMetrics) self).o = o0;
                case 4:
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.u;
                    ((api.android.app.Application) arg1).unregisterActivityLifecycleCallbacks(o0);
                    return;
            }
        }
    }

    /** q(Landroid/app/Application;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).d(arg1);
        return;
    }

    /** r(Landroid/app/Application;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).s;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.io.sentry.android.core.performance.AppStartMetrics) self).s = i0;
                    i1 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).i;
                    if (i1 != 0) { block = 6; continue; }
                case 3:
                    i1 = api.io.sentry.android.core.ContextUtils.n();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    ((api.io.sentry.android.core.performance.AppStartMetrics) self).i = i0;
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.u;
                    ((api.android.app.Application) arg1).registerActivityLifecycleCallbacks(o0);
                    o0 = api.android.os.Handler.$allocate();
                    o1 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) o0).$init(o1);
                    o1 = api.io.sentry.android.core.performance.c.$allocate();
                    ((api.io.sentry.android.core.performance.c) o1).$init(self, arg1);
                    ((api.android.os.Handler) o0).post(o1);
                    return;
            }
        }
    }

    /** s(Lio/sentry/c0;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).o = arg1;
        return;
    }

    /** t(Lio/sentry/X2;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).p = arg1;
        return;
    }

    /** u(Lio/sentry/android/core/performance/e$a;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.core.performance.AppStartMetrics) self).e = arg1;
        return;
    }

    /** v(Lio/sentry/android/core/performance/f;)Lio/sentry/android/core/performance/f; */
    public static Object v(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).r;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.core.performance.AppStartMetrics) self).i;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.io.sentry.android.core.performance.TimeSpan.$allocate();
                    ((api.io.sentry.android.core.performance.TimeSpan) arg1).$init();
                    return arg1;
            }
        }
    }
}
