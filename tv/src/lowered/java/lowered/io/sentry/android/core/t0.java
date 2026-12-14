package lowered.io.sentry.android.core;

/** io.sentry.android.core.t0 */
public final class t0 {
    public static long a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        long l0 = 0L;
        l0 = api.android.os.SystemClock.uptimeMillis();
        api.io.sentry.android.core.t0.a = l0;
        return;
    }

    /** a(Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void a(Object arg1) throws Throwable {
        api.io.sentry.android.core.t0.h(arg1);
        return;
    }

    /** b(Ljava/util/concurrent/atomic/AtomicBoolean;Lio/sentry/V;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.android.core.t0.j(arg1, arg2);
        return;
    }

    /** c(Lio/sentry/ILogger;Landroid/content/Context;Lio/sentry/r1$a;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.io.sentry.android.core.t0.i(arg1, arg2, arg3, arg4);
        return;
    }

    /** d(Lio/sentry/q2;ZZ)V */
    public static void d(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.io.sentry.q2) arg1).getIntegrations();
                    o2 = ((api.java.util.List) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.f0.class);
                    if (arg2 == 0) { block = 5; continue; }
                case 3:
                    i4 = (o3 instanceof api.io.sentry.android.fragment.FragmentLifecycleIntegration ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.List) o1).add(o3);
                case 5:
                    if (arg3 == 0) { block = 1; continue; }
                case 6:
                    i4 = (o3 instanceof api.io.sentry.android.timber.SentryTimberIntegration ? 1 : 0);
                    if (i4 == 0) { block = 1; continue; }
                case 7:
                    ((api.java.util.List) o0).add(o3);
                    block = 1; continue;
                case 8:
                    arg2 = ((api.java.util.List) o1).size();
                    arg3 = 0;
                    oA2 = null;
                    i2 = 1;
                    if (arg2 <= i2) { block = 12; continue; }
                case 9:
                    arg2 = arg3;
                case 10:
                    i3 = ((api.java.util.List) o1).size();
                    i3 = i3 - i2;
                    if (arg2 >= i3) { block = 12; continue; }
                case 11:
                    o3 = ((api.java.util.List) o1).get(arg2);
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.f0.class);
                    o4 = ((api.io.sentry.q2) arg1).getIntegrations();
                    ((api.java.util.List) o4).remove(o3);
                    arg2 = arg2 + 1;
                    block = 10; continue;
                case 12:
                    arg2 = ((api.java.util.List) o0).size();
                    if (arg2 <= i2) { block = 15; continue; }
                case 13:
                    arg2 = ((api.java.util.List) o0).size();
                    arg2 = arg2 - i2;
                    if (arg3 >= arg2) { block = 15; continue; }
                case 14:
                    oA1 = ((api.java.util.List) o0).get(arg3);
                    oA1 = bridge.Runtime.cast(oA1, api.io.sentry.f0.class);
                    o1 = ((api.io.sentry.q2) arg1).getIntegrations();
                    ((api.java.util.List) o1).remove(oA1);
                    arg3 = arg3 + 1;
                    block = 13; continue;
                case 15:
                    return;
            }
        }
    }

    /** e(Landroid/content/Context;Lio/sentry/ILogger;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.q0.$allocate();
        ((api.io.sentry.android.core.q0) o0).$init();
        api.io.sentry.android.core.t0.f(arg1, arg2, o0);
        return;
    }

    /** f(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/r1$a;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.t0.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.io.sentry.android.core.SentryAndroidOptions.class;
                        o1 = api.io.sentry.O0.a(o1);
                        o2 = api.io.sentry.android.core.r0.$allocate();
                        ((api.io.sentry.android.core.r0) o2).$init(arg2, arg1, arg3);
                        iA0 = 1;
                        api.io.sentry.r1.s(o1, o2, iA0);
                        arg1 = api.io.sentry.r1.p();
                        iA2 = api.io.sentry.android.core.W.n();
                        if (iA2 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        arg3 = ((api.io.sentry.O) arg1).v();
                        iA2 = ((api.io.sentry.q2) arg3).isEnableAutoSessionTracking();
                        if (iA2 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        arg3 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                        i1 = 0;
                        o1 = null;
                        ((api.java.util.concurrent.atomic.AtomicBoolean) arg3).$init(i1);
                        o1 = api.io.sentry.android.core.s0.$allocate();
                        ((api.io.sentry.android.core.s0) o1).$init(arg3);
                        ((api.io.sentry.O) arg1).s(o1);
                        iA2 = ((api.java.util.concurrent.atomic.AtomicBoolean) arg3).get();
                        if (iA2 != 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.io.sentry.O) arg1).p();
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        arg1 = ((api.io.sentry.O) arg1).v();
                        arg1 = ((api.io.sentry.q2) arg1).getReplayController();
                        ((api.io.sentry.Z0) arg1).start();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return;
                case 12:
                    try {
                        arg3 = api.io.sentry.h2.FATAL;
                        o1 = "Fatal error during SentryAndroid.init(...)";
                        ((api.io.sentry.ILogger) arg2).b(arg3, o1, arg1);
                        arg2 = api.java.lang.RuntimeException.$allocate();
                        arg3 = "Failed to initialize Sentry\'s SDK";
                        ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        arg3 = api.io.sentry.h2.FATAL;
                        o1 = "Fatal error during SentryAndroid.init(...)";
                        ((api.io.sentry.ILogger) arg2).b(arg3, o1, arg1);
                        arg2 = api.java.lang.RuntimeException.$allocate();
                        arg3 = "Failed to initialize Sentry\'s SDK";
                        ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        arg3 = api.io.sentry.h2.FATAL;
                        o1 = "Fatal error during SentryAndroid.init(...)";
                        ((api.io.sentry.ILogger) arg2).b(arg3, o1, arg1);
                        arg2 = api.java.lang.RuntimeException.$allocate();
                        arg3 = "Failed to initialize Sentry\'s SDK";
                        ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        arg3 = api.io.sentry.h2.FATAL;
                        o1 = "Fatal error during SentryAndroid.init(...)";
                        ((api.io.sentry.ILogger) arg2).b(arg3, o1, arg1);
                        arg2 = api.java.lang.RuntimeException.$allocate();
                        arg3 = "Failed to initialize Sentry\'s SDK";
                        ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(Landroid/content/Context;Lio/sentry/r1$a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.u.$allocate();
        ((api.io.sentry.android.core.u) o0).$init();
        api.io.sentry.android.core.t0.f(arg1, o0, arg2);
        return;
    }

    /** h(Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void h(Object arg1) throws Throwable {
        return;
    }

    /** i(Lio/sentry/ILogger;Landroid/content/Context;Lio/sentry/r1$a;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0;
        long l1 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o8 = arg2;
                    o9 = arg4;
                    o1 = api.io.sentry.android.core.h0.$allocate();
                    ((api.io.sentry.android.core.h0) o1).$init();
                    o2 = "timber.log.Timber";
                    i2 = ((api.io.sentry.android.core.h0) o1).b(o2, o9);
                    o3 = "androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks";
                    i3 = ((api.io.sentry.android.core.h0) o1).b(o3, o9);
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i3 == 0) { block = 3; continue; }
                case 1:
                    o3 = "io.sentry.android.fragment.FragmentLifecycleIntegration";
                    i3 = ((api.io.sentry.android.core.h0) o1).b(o3, o9);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i10 = i5;
                    block = 4; continue;
                case 3:
                    i10 = i4;
                case 4:
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = "io.sentry.android.timber.SentryTimberIntegration";
                    i2 = ((api.io.sentry.android.core.h0) o1).b(o2, o9);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    i11 = i5;
                    block = 8; continue;
                case 7:
                    i11 = i4;
                case 8:
                    o2 = "io.sentry.android.replay.ReplayIntegration";
                    i7 = ((api.io.sentry.android.core.h0) o1).b(o2, o9);
                    o12 = api.io.sentry.android.core.T.$allocate();
                    ((api.io.sentry.android.core.T) o12).$init(arg1);
                    o13 = api.io.sentry.android.core.h0.$allocate();
                    ((api.io.sentry.android.core.h0) o13).$init();
                    o14 = api.io.sentry.android.core.h.$allocate();
                    ((api.io.sentry.android.core.h) o14).$init(o13, o9);
                    api.io.sentry.android.core.z.k(o9, o8, arg1, o12);
                    o0 = arg2;
                    o1 = arg4;
                    o2 = o12;
                    o3 = o13;
                    o4 = o14;
                    i5 = i10;
                    i6 = i11;
                    api.io.sentry.android.core.z.g(o0, o1, o2, o3, o4, i5, i6, i7);
                case 9:
                    try {
                        ((api.io.sentry.r1$a) arg3).a(arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = caughtError;
                    o1 = o0;
                    o0 = ((api.io.sentry.q2) arg4).getLogger();
                    o2 = api.io.sentry.h2.ERROR;
                    o3 = "Error in the \'OptionsConfiguration.configure\' callback.";
                    ((api.io.sentry.ILogger) o0).b(o2, o3, o1);
                case 12:
                    o0 = api.io.sentry.android.core.performance.e.n();
                    i1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg4).isEnablePerformanceV2();
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    i1 = ((api.io.sentry.android.core.T) o12).d();
                    i2 = 24;
                    if (i1 < i2) { block = 16; continue; }
                case 14:
                    o1 = ((api.io.sentry.android.core.performance.e) o0).h();
                    i2 = ((api.io.sentry.android.core.performance.f) o1).o();
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    l2 = api.android.os.Process.getStartUptimeMillis();
                    ((api.io.sentry.android.core.performance.f) o1).u(l2);
                case 16:
                    o1 = ((api.android.content.Context) arg2).getApplicationContext();
                    i1 = (o1 instanceof api.android.app.Application ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o1 = ((api.android.content.Context) arg2).getApplicationContext();
                    o1 = bridge.Runtime.cast(o1, api.android.app.Application.class);
                    ((api.io.sentry.android.core.performance.e) o0).r(o1);
                case 18:
                    o0 = ((api.io.sentry.android.core.performance.e) o0).o();
                    i1 = ((api.io.sentry.android.core.performance.f) o0).o();
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    l1 = api.io.sentry.android.core.t0.a;
                    ((api.io.sentry.android.core.performance.f) o0).u(l1);
                case 20:
                    api.io.sentry.android.core.z.f(o9, o8, o12, o13, o14);
                    api.io.sentry.android.core.t0.d(o9, i10, i11);
                    return;
            }
        }
    }

    /** j(Ljava/util/concurrent/atomic/AtomicBoolean;Lio/sentry/V;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.io.sentry.V) arg2).f();
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.io.sentry.F2) arg2).k();
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).set(iA1);
                case 3:
                    return;
            }
        }
    }
}
