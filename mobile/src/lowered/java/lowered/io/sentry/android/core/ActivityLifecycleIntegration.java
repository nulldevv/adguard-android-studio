package lowered.io.sentry.android.core;

/** ActivityLifecycleIntegration.java (io.sentry.android.core.ActivityLifecycleIntegration) */
public final class ActivityLifecycleIntegration {
    /** Landroid/app/Application; */
    public Object e;
    /** Lio/sentry/android/core/T; */
    public Object i;
    /** Lio/sentry/O; */
    public Object j;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    /** Lio/sentry/B; */
    public Object p;
    /** Lio/sentry/a0; */
    public Object q;
    /** Ljava/util/WeakHashMap; */
    public Object r;
    /** Ljava/util/WeakHashMap; */
    public Object s;
    /** Lio/sentry/z1; */
    public Object t;
    /** Landroid/os/Handler; */
    public Object u;
    /** Ljava/util/concurrent/Future; */
    public Object v;
    /** Ljava/util/WeakHashMap; */
    public Object w;
    /** Lio/sentry/android/core/h; */
    public Object x;

    /** <init>(Landroid/app/Application;Lio/sentry/android/core/T;Lio/sentry/android/core/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l = i0;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).m = i0;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).o = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).p = o0;
                    o1 = api.java.util.WeakHashMap.$allocate();
                    ((api.java.util.WeakHashMap) o1).$init();
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).r = o1;
                    o1 = api.java.util.WeakHashMap.$allocate();
                    ((api.java.util.WeakHashMap) o1).$init();
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).s = o1;
                    o1 = api.io.sentry.SentryNanotimeDate.$allocate();
                    o2 = api.java.util.Date.$allocate();
                    l3 = 0L;
                    ((api.java.util.Date) o2).$init(l3);
                    ((api.io.sentry.SentryNanotimeDate) o1).$init(o2, l3);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).t = o1;
                    o1 = api.android.os.Handler.$allocate();
                    o2 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) o1).$init(o2);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).u = o1;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).v = o0;
                    o0 = api.java.util.WeakHashMap.$allocate();
                    ((api.java.util.WeakHashMap) o0).$init();
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).w = o0;
                    o0 = "Application is required";
                    arg1 = api.io.sentry.util.Objects.c(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Application.class);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).e = arg1;
                    arg1 = "BuildInfoProvider is required";
                    arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.BuildInfoProvider.class);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).i = arg1;
                    arg1 = "ActivityFramesTracker is required";
                    arg1 = api.io.sentry.util.Objects.c(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.ActivityFramesTracker.class);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).x = arg1;
                    iA1 = ((api.io.sentry.android.core.BuildInfoProvider) arg2).d();
                    iA2 = 29;
                    if (iA1 < iA2) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).n = iA1;
                case 2:
                    return;
            }
        }
    }

    /** D(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/a0;Lio/sentry/a0;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) arg1).e1(arg2, arg3);
        return;
    }

    /** K(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/b0;Lio/sentry/V;)V */
    public static void K(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) arg1).i1(arg2, arg3);
        return;
    }

    /** N(Lio/sentry/android/core/ActivityLifecycleIntegration;Ljava/lang/ref/WeakReference;Ljava/lang/String;Lio/sentry/b0;)V */
    public static void N(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) arg1).g1(arg2, arg3, arg4);
        return;
    }

    /** R(Lio/sentry/b0;Lio/sentry/V;Lio/sentry/b0;)V */
    public static void R(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.io.sentry.android.core.ActivityLifecycleIntegration.b1(arg1, arg2, arg3);
        return;
    }

    /** S0(Landroid/app/Activity;)Ljava/lang/String; */
    public static Object S0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.java.lang.Class) arg1).getSimpleName();
        return arg1;
    }

    /** X(Ljava/lang/String;Lio/sentry/V;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.android.core.ActivityLifecycleIntegration.d1(arg1, arg2);
        return;
    }

    /** b1(Lio/sentry/b0;Lio/sentry/V;Lio/sentry/b0;)V */
    public static void b1(Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != arg1) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.IScope) arg2).e();
                case 2:
                    return;
            }
        }
    }

    /** d1(Ljava/lang/String;Lio/sentry/V;)V */
    public static void d1(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.IScope) arg2).q(arg1);
        return;
    }

    /** f(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/a0;Lio/sentry/a0;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) arg1).f1(arg2, arg3);
        return;
    }

    /** i(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/a0;Lio/sentry/a0;)V */
    public static void i(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) arg1).h1(arg2, arg3);
        return;
    }

    /** n(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/b0;Lio/sentry/V;)V */
    public static void n(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) arg1).c1(arg2, arg3);
        return;
    }

    /** p(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/V;Lio/sentry/b0;Lio/sentry/b0;)V */
    public static void p(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) arg1).a1(arg2, arg3, arg4);
        return;
    }

    /** E0(Lio/sentry/a0;)V */
    public static void E0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.io.sentry.ISpan) arg1).d();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.io.sentry.ISpan) arg1).j();
                case 3:
                    return;
            }
        }
    }

    /** I0(Lio/sentry/a0;Lio/sentry/z1;)V */
    public static void I0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).P0(arg1, arg2, o0);
        return;
    }

    /** P0(Lio/sentry/a0;Lio/sentry/z1;Lio/sentry/P2;)V */
    public static void P0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.io.sentry.ISpan) arg1).d();
                    if (i0 != 0) { block = 8; continue; }
                case 2:
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    arg3 = ((api.io.sentry.ISpan) arg1).r();
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    arg3 = ((api.io.sentry.ISpan) arg1).r();
                    block = 7; continue;
                case 6:
                    arg3 = api.io.sentry.SpanStatus.OK;
                case 7:
                    ((api.io.sentry.ISpan) arg1).u(arg3, arg2);
                case 8:
                    return;
            }
        }
    }

    /** Q0(Lio/sentry/a0;Lio/sentry/P2;)V */
    public static void Q0(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.io.sentry.ISpan) arg1).d();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.io.sentry.ISpan) arg1).h(arg2);
                case 3:
                    return;
            }
        }
    }

    /** R0(Lio/sentry/b0;Lio/sentry/a0;Lio/sentry/a0;)V */
    public static void R0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.io.sentry.ISpan) arg1).d();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.io.sentry.SpanStatus.DEADLINE_EXCEEDED;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).Q0(arg2, o0);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).x0(arg3, arg2);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l0();
                    arg2 = ((api.io.sentry.ISpan) arg1).r();
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.io.sentry.SpanStatus.OK;
                case 5:
                    ((api.io.sentry.ISpan) arg1).h(arg2);
                    arg2 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    arg3 = api.io.sentry.android.core.m.$allocate();
                    ((api.io.sentry.android.core.m) arg3).$init(self, arg1);
                    ((api.io.sentry.IHub) arg2).s(arg3);
                case 7:
                    return;
            }
        }
    }

    /** T0(Z)Ljava/lang/String; */
    public static Object T0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = "Cold Start";
                    return oA1;
                case 2:
                    oA1 = "Warm Start";
                    return oA1;
            }
        }
    }

    /** U0(Z)Ljava/lang/String; */
    public static Object U0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = "app.start.cold";
                    return oA1;
                case 2:
                    oA1 = "app.start.warm";
                    return oA1;
            }
        }
    }

    /** V0(Lio/sentry/a0;)Ljava/lang/String; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.ISpan) arg1).getDescription();
                    o1 = " - Deadline Exceeded";
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i2 = ((api.java.lang.String) o0).endsWith(o1);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.io.sentry.ISpan) arg1).getDescription();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** W0(Ljava/lang/String;)Ljava/lang/String; */
    public static Object W0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = " full display";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** X0(Ljava/lang/String;)Ljava/lang/String; */
    public static Object X0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = " initial display";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** Y0(Lio/sentry/android/core/SentryAndroidOptions;)Z */
    public static int Y0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.SentryOptions) arg1).isTracingEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).isEnableAutoActivityLifecycleTracing();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** Z0(Landroid/app/Activity;)Z */
    public static int Z0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).w;
        iA1 = ((api.java.util.WeakHashMap) o0).containsKey(arg1);
        return iA1;
    }

    /** a1(Lio/sentry/V;Lio/sentry/b0;Lio/sentry/b0;)V */
    public static void a1(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.IScope) arg1).x(arg2);
                    block = 4; continue;
                case 2:
                    arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg3 = api.io.sentry.SentryLevel.DEBUG;
                    arg2 = ((api.io.sentry.ITransaction) arg2).getName();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    o0 = "Transaction \'%s\' won\'t be bound to the Scope since there\'s one already in there.";
                    ((api.io.sentry.ILogger) arg1).c(arg3, o0, arg2);
                case 4:
                    return;
            }
        }
    }

    /** c1(Lio/sentry/b0;Lio/sentry/V;)V */
    public static void c1(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).p0(arg2, arg1);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).e;
                    ((api.android.app.Application) o0).unregisterActivityLifecycleCallbacks(self);
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "ActivityLifecycleIntegration removed.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                case 2:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).x;
                    ((api.io.sentry.android.core.ActivityFramesTracker) o0).p();
                    return;
            }
        }
    }

    /** e1(Lio/sentry/a0;Lio/sentry/a0;)V */
    public static void e1(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j1(arg1, arg2);
        return;
    }

    /** f0(Lio/sentry/V;Lio/sentry/b0;)V */
    public static void f0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.r.$allocate();
        ((api.io.sentry.android.core.r) o0).$init(self, arg1, arg2);
        ((api.io.sentry.IScope) arg1).w(o0);
        return;
    }

    /** f1(Lio/sentry/a0;Lio/sentry/a0;)V */
    public static void f1(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j1(arg1, arg2);
        return;
    }

    /** g1(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lio/sentry/b0;)V */
    public static void g1(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).x;
                    arg3 = ((api.io.sentry.ITransaction) arg3).n();
                    ((api.io.sentry.android.core.ActivityFramesTracker) arg2).n(arg1, arg3);
                    block = 4; continue;
                case 2:
                    arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg3 = api.io.sentry.SentryLevel.WARNING;
                    o0 = "Unable to track activity frames as the Activity %s has been destroyed.";
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    ((api.io.sentry.ILogger) arg1).c(arg3, o0, arg2);
                case 4:
                    return;
            }
        }
    }

    /** h1(Lio/sentry/a0;Lio/sentry/a0;)V */
    public static void h1(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).x0(arg1, arg2);
        return;
    }

    /** i1(Lio/sentry/b0;Lio/sentry/V;)V */
    public static void i1(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).f0(arg2, arg1);
        return;
    }

    /** j1(Lio/sentry/a0;Lio/sentry/a0;)V */
    public static void j1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    o1 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).h();
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).o();
                    i2 = ((api.io.sentry.android.core.performance.TimeSpan) o1).q();
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.io.sentry.android.core.performance.TimeSpan) o1).p();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    ((api.io.sentry.android.core.performance.TimeSpan) o1).w();
                case 3:
                    i1 = ((api.io.sentry.android.core.performance.TimeSpan) o0).q();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    i1 = ((api.io.sentry.android.core.performance.TimeSpan) o0).p();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.io.sentry.android.core.performance.TimeSpan) o0).w();
                case 6:
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).s0();
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    if (o0 == null) { block = 12; continue; }
                case 7:
                    if (arg2 == null) { block = 12; continue; }
                case 8:
                    o0 = ((api.io.sentry.SentryOptions) o0).getDateProvider();
                    o0 = ((api.io.sentry.SentryDateProvider) o0).now();
                    o1 = ((api.io.sentry.ISpan) arg2).x();
                    l1 = ((api.io.sentry.SentryDate) o0).d(o1);
                    o3 = api.java.util.concurrent.TimeUnit.NANOSECONDS;
                    l1 = ((api.java.util.concurrent.TimeUnit) o3).toMillis(l1);
                    o3 = api.java.lang.Long.valueOf(l1);
                    o4 = api.io.sentry.MeasurementUnit$a.MILLISECOND;
                    o5 = "time_to_initial_display";
                    ((api.io.sentry.ISpan) arg2).k(o5, o3, o4);
                    if (arg1 == null) { block = 11; continue; }
                case 9:
                    i3 = ((api.io.sentry.ISpan) arg1).d();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    ((api.io.sentry.ISpan) arg1).f(o0);
                    arg1 = api.java.lang.Long.valueOf(l1);
                    o1 = "time_to_full_display";
                    ((api.io.sentry.ISpan) arg2).k(o1, arg1, o4);
                case 11:
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).I0(arg2, o0);
                    block = 13; continue;
                case 12:
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).E0(arg2);
                case 13:
                    return;
            }
        }
    }

    /** k1(Landroid/os/Bundle;)V */
    public static void k1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                    l1 = 0L;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).t;
                    l3 = ((api.io.sentry.SentryDate) o0).j();
                    i0 = Long.compare(l3, l1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                    o0 = ((api.io.sentry.IHub) o0).v();
                    o0 = ((api.io.sentry.SentryOptions) o0).getDateProvider();
                    o0 = ((api.io.sentry.SentryDateProvider) o0).now();
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).t = o0;
                    block = 5; continue;
                case 3:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).t;
                    l3 = ((api.io.sentry.SentryDate) o0).j();
                    i0 = Long.compare(l3, l1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.io.sentry.android.core.AndroidDateUtils.a();
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).t = o0;
                case 5:
                    i0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).o;
                    if (i0 != 0) { block = 12; continue; }
                case 6:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    if (o0 == null) { block = 12; continue; }
                case 7:
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnablePerformanceV2();
                    if (i0 != 0) { block = 12; continue; }
                case 8:
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.io.sentry.android.core.performance.AppStartMetrics$a.COLD;
                    block = 11; continue;
                case 10:
                    arg1 = api.io.sentry.android.core.performance.AppStartMetrics$a.WARM;
                case 11:
                    ((api.io.sentry.android.core.performance.AppStartMetrics) o0).u(arg1);
                case 12:
                    return;
            }
        }
    }

    /** l0()V */
    public static void l0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).v;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.Future) o0).cancel(i1);
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).v = o0;
                case 2:
                    return;
            }
        }
    }

    /** l1(Lio/sentry/a0;)V */
    public static void l1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.ISpan) arg1).q();
                    o0 = "auto.ui.activity";
                    ((api.io.sentry.SpanContext) arg1).m(o0);
                case 2:
                    return;
            }
        }
    }

    /** m1(Landroid/app/Activity;)V */
    public static void m1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    o1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                    if (o1 == null) { block = 32; continue; }
                case 1:
                    i1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).Z0(arg1);
                    if (i1 != 0) { block = 32; continue; }
                case 2:
                    i1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).w;
                    o1 = api.io.sentry.NoOpTransaction.y();
                    ((api.java.util.WeakHashMap) o0).put(arg1, o1);
                    arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                    api.io.sentry.util.TracingUtils.h(arg1);
                    block = 32; continue;
                case 4:
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).n1();
                    o1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).S0(arg1);
                    o2 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    o3 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    o2 = ((api.io.sentry.android.core.performance.AppStartMetrics) o2).i(o3);
                    i3 = api.io.sentry.android.core.ContextUtils.n();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    if (i3 == 0) { block = 10; continue; }
                case 5:
                    i3 = ((api.io.sentry.android.core.performance.TimeSpan) o2).q();
                    if (i3 == 0) { block = 10; continue; }
                case 6:
                    o2 = ((api.io.sentry.android.core.performance.TimeSpan) o2).k();
                    o3 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    o3 = ((api.io.sentry.android.core.performance.AppStartMetrics) o3).j();
                    o7 = api.io.sentry.android.core.performance.AppStartMetrics$a.COLD;
                    if (o3 != o7) { block = 8; continue; }
                case 7:
                    i3 = i6;
                    block = 9; continue;
                case 8:
                    i3 = i4;
                case 9:
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    block = 11; continue;
                case 10:
                    o2 = o5;
                    o3 = o2;
                case 11:
                    o7 = api.io.sentry.TransactionOptions.$allocate();
                    ((api.io.sentry.TransactionOptions) o7).$init();
                    l8 = 30000L;
                    o10 = api.java.lang.Long.valueOf(l8);
                    ((api.io.sentry.TransactionOptions) o7).n(o10);
                    o10 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    i10 = ((api.io.sentry.android.core.SentryAndroidOptions) o10).isEnableActivityLifecycleTracingAutoFinish();
                    if (i10 == 0) { block = 13; continue; }
                case 12:
                    o10 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    o10 = ((api.io.sentry.SentryOptions) o10).getIdleTimeout();
                    ((api.io.sentry.TransactionOptions) o7).o(o10);
                    ((api.io.sentry.SpanOptions) o7).d(i6);
                case 13:
                    ((api.io.sentry.TransactionOptions) o7).r(i6);
                    o10 = api.io.sentry.android.core.o.$allocate();
                    ((api.io.sentry.android.core.o) o10).$init(self, o0, o1);
                    ((api.io.sentry.TransactionOptions) o7).q(o10);
                    i0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).o;
                    if (i0 != 0) { block = 17; continue; }
                case 14:
                    if (o2 == null) { block = 17; continue; }
                case 15:
                    if (o3 == null) { block = 17; continue; }
                case 16:
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).g();
                    o10 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    ((api.io.sentry.android.core.performance.AppStartMetrics) o10).t(o5);
                    o5 = o0;
                    o0 = o2;
                    block = 18; continue;
                case 17:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).t;
                case 18:
                    ((api.io.sentry.TransactionOptions) o7).p(o0);
                    if (o5 == null) { block = 20; continue; }
                case 19:
                    i4 = i6;
                case 20:
                    ((api.io.sentry.TransactionOptions) o7).m(i4);
                    o4 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                    o6 = api.io.sentry.TransactionContext.$allocate();
                    o10 = api.io.sentry.protocol.TransactionNameSource.COMPONENT;
                    o11 = "ui.load";
                    ((api.io.sentry.TransactionContext) o6).$init(o1, o10, o11, o5);
                    o4 = ((api.io.sentry.IHub) o4).q(o6, o7);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l1(o4);
                    i5 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).o;
                    if (i5 != 0) { block = 24; continue; }
                case 21:
                    if (o2 == null) { block = 24; continue; }
                case 22:
                    if (o3 == null) { block = 24; continue; }
                case 23:
                    i5 = ((api.java.lang.Boolean) o3).booleanValue();
                    o5 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).U0(i5);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    o3 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).T0(i3);
                    o6 = api.io.sentry.Instrumenter.SENTRY;
                    o2 = ((api.io.sentry.ISpan) o4).i(o5, o3, o2, o6);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).q = o2;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l1(o2);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).s0();
                case 24:
                    o2 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).X0(o1);
                    o3 = api.io.sentry.Instrumenter.SENTRY;
                    o5 = "ui.load.initial_display";
                    o2 = ((api.io.sentry.ISpan) o4).i(o5, o2, o0, o3);
                    o5 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).r;
                    ((api.java.util.WeakHashMap) o5).put(arg1, o2);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l1(o2);
                    i5 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).m;
                    if (i5 == 0) { block = 31; continue; }
                case 25:
                    o5 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).p;
                    if (o5 == null) { block = 31; continue; }
                case 26:
                    o5 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    if (o5 == null) { block = 31; continue; }
                case 27:
                    o5 = "ui.load.full_display";
                    o1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).W0(o1);
                    o0 = ((api.io.sentry.ISpan) o4).i(o5, o1, o0, o3);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l1(o0);
                case 28:
                    try {
                        o1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).s;
                        ((api.java.util.WeakHashMap) o1).put(arg1, o0);
                        o1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                        o1 = ((api.io.sentry.SentryOptions) o1).getExecutorService();
                        o3 = api.io.sentry.android.core.p.$allocate();
                        ((api.io.sentry.android.core.p) o3).$init(self, o0, o2);
                        o0 = ((api.io.sentry.ISentryExecutorService) o1).b(o3, l8);
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).v = o0;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    block = 31; continue;
                case 30:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                case 31:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                    o1 = api.io.sentry.android.core.q.$allocate();
                    ((api.io.sentry.android.core.q) o1).$init(self, o4);
                    ((api.io.sentry.IHub) o0).s(o1);
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).w;
                    ((api.java.util.WeakHashMap) o0).put(arg1, o4);
                case 32:
                    return;
            }
        }
    }

    /** n1()V */
    public static void n1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).w;
                    o0 = ((api.java.util.WeakHashMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.ITransaction.class);
                    o3 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).r;
                    o4 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = ((api.java.util.WeakHashMap) o3).get(o4);
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.ISpan.class);
                    o4 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).s;
                    o1 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.WeakHashMap) o4).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.ISpan.class);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).R0(o2, o3, o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** o1(Landroid/app/Activity;Z)V */
    public static void o1(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    oA2 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).w;
                    arg1 = ((api.java.util.WeakHashMap) oA2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ITransaction.class);
                    arg2 = 0;
                    oA2 = null;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).R0(arg1, oA2, oA2);
                case 3:
                    return;
            }
        }
    }

    /** onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k1(arg2);
                        arg2 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                        if (arg2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                        if (arg2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        iA2 = ((api.io.sentry.SentryOptions) arg2).isEnableScreenTracking();
                        if (iA2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg2 = api.io.sentry.android.core.internal.util.ClassUtil.a(arg1);
                        o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                        o1 = api.io.sentry.android.core.i.$allocate();
                        ((api.io.sentry.android.core.i) o1).$init(arg2);
                        ((api.io.sentry.IHub) o0).s(o1);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).m1(arg1);
                        arg2 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).s;
                        arg1 = ((api.java.util.WeakHashMap) arg2).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ISpan.class);
                        iA2 = 1;
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).o = iA2;
                        iA2 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l;
                        if (iA2 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (arg1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg2 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).p;
                        if (arg2 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o0 = api.io.sentry.android.core.j.$allocate();
                        ((api.io.sentry.android.core.j) o0).$init(self, arg1);
                        ((api.io.sentry.FullyDisplayedReporter) arg2).b(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(self);
                    return;
                case 11:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivityDestroyed(Landroid/app/Activity;)V */
    public static void onActivityDestroyed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l;
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).q;
                        o1 = api.io.sentry.SpanStatus.CANCELLED;
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).Q0(o0, o1);
                        o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).r;
                        o0 = ((api.java.util.WeakHashMap) o0).get(arg1);
                        o0 = bridge.Runtime.cast(o0, api.io.sentry.ISpan.class);
                        o1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).s;
                        o1 = ((api.java.util.WeakHashMap) o1).get(arg1);
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.ISpan.class);
                        o2 = api.io.sentry.SpanStatus.DEADLINE_EXCEEDED;
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).Q0(o0, o2);
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).x0(o1, o0);
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l0();
                        i0 = 1;
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).o1(arg1, i0);
                        i0 = 0;
                        o0 = null;
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).q = o0;
                        o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).r;
                        ((api.java.util.WeakHashMap) o0).remove(arg1);
                        o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).s;
                        ((api.java.util.WeakHashMap) o0).remove(arg1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).w;
                        ((api.java.util.WeakHashMap) o0).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivityPaused(Landroid/app/Activity;)V */
    public static void onActivityPaused(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        iA1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).n;
                        if (iA1 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        iA1 = 1;
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).o = iA1;
                        arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                        if (arg1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = api.io.sentry.android.core.AndroidDateUtils.a();
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).t = arg1;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.io.sentry.IHub) arg1).v();
                        arg1 = ((api.io.sentry.SentryOptions) arg1).getDateProvider();
                        arg1 = ((api.io.sentry.SentryDateProvider) arg1).now();
                        ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).t = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivityPostResumed(Landroid/app/Activity;)V */
    public static void onActivityPostResumed(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onActivityPrePaused(Landroid/app/Activity;)V */
    public static void onActivityPrePaused(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).n;
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    iA1 = 1;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).o = iA1;
                    arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.io.sentry.android.core.AndroidDateUtils.a();
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).t = arg1;
                    block = 4; continue;
                case 3:
                    arg1 = ((api.io.sentry.IHub) arg1).v();
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getDateProvider();
                    arg1 = ((api.io.sentry.SentryDateProvider) arg1).now();
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).t = arg1;
                case 4:
                    return;
            }
        }
    }

    /** onActivityResumed(Landroid/app/Activity;)V */
    public static void onActivityResumed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).r;
                        o0 = ((api.java.util.WeakHashMap) o0).get(arg1);
                        o0 = bridge.Runtime.cast(o0, api.io.sentry.ISpan.class);
                        o1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).s;
                        o1 = ((api.java.util.WeakHashMap) o1).get(arg1);
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.ISpan.class);
                        i2 = 0x1020002;
                        arg1 = ((api.android.app.Activity) arg1).findViewById(i2);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = api.io.sentry.android.core.k.$allocate();
                        ((api.io.sentry.android.core.k) o2).$init(self, o1, o0);
                        o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).i;
                        api.io.sentry.android.core.internal.util.FirstDrawDoneListener.g(arg1, o2, o0);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).u;
                        o2 = api.io.sentry.android.core.l.$allocate();
                        ((api.io.sentry.android.core.l) o2).$init(self, o1, o0);
                        ((api.android.os.Handler) arg1).post(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivitySaveInstanceState(Object self, Object arg1, Object arg2) throws Throwable {
        bridge.Runtime.lock(self);
        bridge.Runtime.unlock(self);
        return;
    }

    /** onActivityStarted(Landroid/app/Activity;)V */
    public static void onActivityStarted(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l;
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).x;
                        ((api.io.sentry.android.core.ActivityFramesTracker) o0).e(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivityStopped(Landroid/app/Activity;)V */
    public static void onActivityStopped(Object self, Object arg1) throws Throwable {
        bridge.Runtime.lock(self);
        bridge.Runtime.unlock(self);
        return;
    }

    /** p0(Lio/sentry/V;Lio/sentry/b0;)V */
    public static void p0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.n.$allocate();
        ((api.io.sentry.android.core.n) o0).$init(arg2, arg1);
        ((api.io.sentry.IScope) arg1).w(o0);
        return;
    }

    /** s0()V */
    public static void s0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    o1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).i(o1);
                    o0 = ((api.io.sentry.android.core.performance.TimeSpan) o0).f();
                    i1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).q;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).I0(o1, o0);
                case 3:
                    return;
            }
        }
    }

    /** v(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.io.sentry.android.core.SentryAndroidOptions ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.android.core.SentryAndroidOptions.class);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    o0 = "SentryAndroidOptions is required";
                    arg2 = api.io.sentry.util.Objects.c(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.android.core.SentryAndroidOptions.class);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k = arg2;
                    arg2 = "Hub is required";
                    arg1 = api.io.sentry.util.Objects.c(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.IHub.class);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).j = arg1;
                    arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    iA1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).Y0(arg1);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).l = iA1;
                    arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getFullyDisplayedReporter();
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).p = arg1;
                    arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    iA1 = ((api.io.sentry.SentryOptions) arg1).isEnableTimeToFullDisplayTracing();
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).m = iA1;
                    arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).e;
                    ((api.android.app.Application) arg1).registerActivityLifecycleCallbacks(self);
                    arg1 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).k;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.DEBUG;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "ActivityLifecycleIntegration installed.";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                    arg1 = "ActivityLifecycle";
                    api.io.sentry.util.IntegrationUtils.a(arg1);
                    return;
            }
        }
    }

    /** x0(Lio/sentry/a0;Lio/sentry/a0;)V */
    public static void x0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    i0 = ((api.io.sentry.ISpan) arg1).d();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).V0(arg1);
                    ((api.io.sentry.ISpan) arg1).m(o0);
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    arg2 = ((api.io.sentry.ISpan) arg2).s();
                    block = 6; continue;
                case 5:
                    iA2 = 0;
                    arg2 = null;
                case 6:
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg2 = ((api.io.sentry.ISpan) arg1).x();
                case 9:
                    o0 = api.io.sentry.SpanStatus.DEADLINE_EXCEEDED;
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) self).P0(arg1, arg2, o0);
                case 10:
                    return;
            }
        }
    }
}
