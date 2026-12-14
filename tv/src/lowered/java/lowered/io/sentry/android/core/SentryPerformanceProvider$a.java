package lowered.io.sentry.android.core;

/** io.sentry.android.core.SentryPerformanceProvider$a */
public final class SentryPerformanceProvider$a {
    /** Ljava/util/WeakHashMap; */
    public Object e;
    /** Lio/sentry/android/core/performance/e; */
    public Object i;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object j;
    /** Lio/sentry/android/core/SentryPerformanceProvider; */
    public Object k;

    /** <init>(Lio/sentry/android/core/SentryPerformanceProvider;Lio/sentry/android/core/performance/e;Ljava/util/concurrent/atomic/AtomicBoolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).k = arg1;
        ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).i = arg2;
        ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).j = arg3;
        ((api.io.sentry.android.core.performance.a) self).$init();
        arg1 = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) arg1).$init();
        ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).e = arg1;
        return;
    }

    /** a(Lio/sentry/android/core/SentryPerformanceProvider$a;Ljava/util/concurrent/atomic/AtomicBoolean;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.SentryPerformanceProvider$a) arg1).b(arg2);
        return;
    }

    /** b(Ljava/util/concurrent/atomic/AtomicBoolean;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).compareAndSet(i0, i1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).k;
                    ((api.io.sentry.android.core.SentryPerformanceProvider) arg1).c();
                case 2:
                    return;
            }
        }
    }

    /** onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).i;
                    arg1 = ((api.io.sentry.android.core.performance.e) arg1).j();
                    o0 = api.io.sentry.android.core.performance.e$a.UNKNOWN;
                    if (arg1 != o0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).i;
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = api.io.sentry.android.core.performance.e$a.COLD;
                    block = 4; continue;
                case 3:
                    arg2 = api.io.sentry.android.core.performance.e$a.WARM;
                case 4:
                    ((api.io.sentry.android.core.performance.e) arg1).u(arg2);
                case 5:
                    return;
            }
        }
    }

    /** onActivityDestroyed(Landroid/app/Activity;)V */
    public static void onActivityDestroyed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).e;
        ((api.java.util.WeakHashMap) o0).remove(arg1);
        return;
    }

    /** onActivityPostCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityPostCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).i;
                    arg2 = ((api.io.sentry.android.core.performance.e) arg2).h();
                    iA2 = ((api.io.sentry.android.core.performance.f) arg2).r();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).e;
                    arg2 = ((api.java.util.WeakHashMap) arg2).get(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.android.core.performance.b.class);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.core.performance.b) arg2).e();
                    ((api.io.sentry.android.core.performance.f) o0).w();
                    arg2 = ((api.io.sentry.android.core.performance.b) arg2).e();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ".onCreate";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.io.sentry.android.core.performance.f) arg2).s(arg1);
                case 4:
                    return;
            }
        }
    }

    /** onActivityPostStarted(Landroid/app/Activity;)V */
    public static void onActivityPostStarted(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).e;
                    o0 = ((api.java.util.WeakHashMap) o0).remove(arg1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.performance.b.class);
                    o1 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).i;
                    o1 = ((api.io.sentry.android.core.performance.e) o1).h();
                    i1 = ((api.io.sentry.android.core.performance.f) o1).r();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.io.sentry.android.core.performance.b) o0).f();
                    ((api.io.sentry.android.core.performance.f) o1).w();
                    o1 = ((api.io.sentry.android.core.performance.b) o0).f();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ".onStart";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.io.sentry.android.core.performance.f) o1).s(arg1);
                    arg1 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).i;
                    ((api.io.sentry.android.core.performance.e) arg1).c(o0);
                case 4:
                    return;
            }
        }
    }

    /** onActivityPreCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityPreCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.android.os.SystemClock.uptimeMillis();
                    arg2 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).i;
                    arg2 = ((api.io.sentry.android.core.performance.e) arg2).h();
                    iA2 = ((api.io.sentry.android.core.performance.f) arg2).r();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.io.sentry.android.core.performance.b.$allocate();
                    ((api.io.sentry.android.core.performance.b) arg2).$init();
                    o2 = ((api.io.sentry.android.core.performance.b) arg2).e();
                    ((api.io.sentry.android.core.performance.f) o2).u(l0);
                    o0 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).e;
                    ((api.java.util.WeakHashMap) o0).put(arg1, arg2);
                    return;
            }
        }
    }

    /** onActivityPreStarted(Landroid/app/Activity;)V */
    public static void onActivityPreStarted(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.android.os.SystemClock.uptimeMillis();
                    o2 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).i;
                    o2 = ((api.io.sentry.android.core.performance.e) o2).h();
                    i2 = ((api.io.sentry.android.core.performance.f) o2).r();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).e;
                    arg1 = ((api.java.util.WeakHashMap) o2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.performance.b.class);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.android.core.performance.b) arg1).f();
                    ((api.io.sentry.android.core.performance.f) arg1).u(l0);
                case 4:
                    return;
            }
        }
    }

    /** onActivityStarted(Landroid/app/Activity;)V */
    public static void onActivityStarted(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).j;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.io.sentry.android.core.SentryPerformanceProvider$a) self).j;
                    o1 = api.io.sentry.android.core.x0.$allocate();
                    ((api.io.sentry.android.core.x0) o1).$init(self, o0);
                    o0 = api.io.sentry.android.core.T.$allocate();
                    o2 = api.io.sentry.A0.e();
                    ((api.io.sentry.android.core.T) o0).$init(o2);
                    api.io.sentry.android.core.internal.util.k.f(arg1, o1, o0);
                    return;
            }
        }
    }
}
