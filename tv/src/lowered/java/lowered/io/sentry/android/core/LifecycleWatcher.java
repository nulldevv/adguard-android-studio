package lowered.io.sentry.android.core;

/** LifecycleWatcher.java (io.sentry.android.core.LifecycleWatcher) */
public final class LifecycleWatcher {
    /** Ljava/util/concurrent/atomic/AtomicLong; */
    public Object e;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object i;
    public long j;
    /** Ljava/util/TimerTask; */
    public Object k;
    /** Ljava/util/Timer; */
    public Object l;
    /** Ljava/lang/Object; */
    public Object m;
    /** Lio/sentry/O; */
    public Object n;
    public boolean o;
    public boolean p;
    /** Lio/sentry/transport/p; */
    public Object q;

    /** <init>(Lio/sentry/O;JZZ)V */
    public static void initialize(Object self, Object arg1, long arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i4 = 0, i5 = 0;
        long l2 = 0L;
        o6 = api.io.sentry.transport.CurrentDateProvider.b();
        o0 = self;
        o1 = arg1;
        l2 = arg2;
        i4 = arg3;
        i5 = arg4;
        ((api.io.sentry.android.core.LifecycleWatcher) o0).$init(o1, l2, i4, i5, o6);
        return;
    }

    /** <init>(Lio/sentry/O;JZZLio/sentry/transport/p;)V */
    public static void initialize$2(Object self, Object arg1, long arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicLong.$allocate();
        l1 = 0L;
        ((api.java.util.concurrent.atomic.AtomicLong) o0).$init(l1);
        ((api.io.sentry.android.core.LifecycleWatcher) self).e = o0;
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
        ((api.io.sentry.android.core.LifecycleWatcher) self).i = o0;
        o0 = api.java.util.Timer.$allocate();
        i1 = 1;
        ((api.java.util.Timer) o0).$init(i1);
        ((api.io.sentry.android.core.LifecycleWatcher) self).l = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.android.core.LifecycleWatcher) self).m = o0;
        ((api.io.sentry.android.core.LifecycleWatcher) self).j = arg2;
        ((api.io.sentry.android.core.LifecycleWatcher) self).o = arg3;
        ((api.io.sentry.android.core.LifecycleWatcher) self).p = arg4;
        ((api.io.sentry.android.core.LifecycleWatcher) self).n = arg1;
        ((api.io.sentry.android.core.LifecycleWatcher) self).q = arg5;
        return;
    }

    /** a(Lio/sentry/android/core/LifecycleWatcher;Lio/sentry/V;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.LifecycleWatcher) arg1).f(arg2);
        return;
    }

    /** b(Lio/sentry/android/core/LifecycleWatcher;)Z */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.android.core.LifecycleWatcher) arg1).o;
        return iA0;
    }

    /** c(Lio/sentry/android/core/LifecycleWatcher;)Lio/sentry/O; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.core.LifecycleWatcher) arg1).n;
        return arg1;
    }

    /** d(Ljava/lang/String;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.LifecycleWatcher) self).p;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.Breadcrumb.$allocate();
                    ((api.io.sentry.Breadcrumb) o0).$init();
                    o1 = "navigation";
                    ((api.io.sentry.Breadcrumb) o0).q(o1);
                    o1 = "state";
                    ((api.io.sentry.Breadcrumb) o0).n(o1, arg1);
                    arg1 = "app.lifecycle";
                    ((api.io.sentry.Breadcrumb) o0).m(arg1);
                    arg1 = api.io.sentry.SentryLevel.INFO;
                    ((api.io.sentry.Breadcrumb) o0).o(arg1);
                    arg1 = ((api.io.sentry.android.core.LifecycleWatcher) self).n;
                    ((api.io.sentry.IHub) arg1).l(o0);
                case 2:
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.LifecycleWatcher) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.core.LifecycleWatcher) self).k;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.java.util.TimerTask) o1).cancel();
                        i1 = 0;
                        o1 = null;
                        ((api.io.sentry.android.core.LifecycleWatcher) self).k = o1;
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

    /** f(Lio/sentry/V;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.LifecycleWatcher) self).e;
                    l0 = ((api.java.util.concurrent.atomic.AtomicLong) o0).get();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.io.sentry.IScope) arg1).f();
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.io.sentry.Session) arg1).k();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.core.LifecycleWatcher) self).e;
                    arg1 = ((api.io.sentry.Session) arg1).k();
                    l1 = ((api.java.util.Date) arg1).getTime();
                    ((api.java.util.concurrent.atomic.AtomicLong) o0).set(l1);
                    arg1 = ((api.io.sentry.android.core.LifecycleWatcher) self).i;
                    i0 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).set(i0);
                case 4:
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.LifecycleWatcher) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.io.sentry.android.core.LifecycleWatcher) self).e();
                        o1 = ((api.io.sentry.android.core.LifecycleWatcher) self).l;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.io.sentry.android.core.LifecycleWatcher$a.$allocate();
                        ((api.io.sentry.android.core.LifecycleWatcher$a) o1).$init(self);
                        ((api.io.sentry.android.core.LifecycleWatcher) self).k = o1;
                        o2 = ((api.io.sentry.android.core.LifecycleWatcher) self).l;
                        l3 = ((api.io.sentry.android.core.LifecycleWatcher) self).j;
                        ((api.java.util.Timer) o2).schedule(o1, l3);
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

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.android.core.LifecycleWatcher) self).e();
                    o0 = ((api.io.sentry.android.core.LifecycleWatcher) self).q;
                    l0 = ((api.io.sentry.transport.ICurrentDateProvider) o0).a();
                    o2 = ((api.io.sentry.android.core.LifecycleWatcher) self).n;
                    o3 = api.io.sentry.android.core.g0.$allocate();
                    ((api.io.sentry.android.core.g0) o3).$init(self);
                    ((api.io.sentry.IHub) o2).s(o3);
                    o2 = ((api.io.sentry.android.core.LifecycleWatcher) self).e;
                    l2 = ((api.java.util.concurrent.atomic.AtomicLong) o2).get();
                    l4 = 0L;
                    i4 = Long.compare(l2, l4);
                    if (i4 == 0) { block = 5; continue; }
                case 1:
                    l4 = ((api.io.sentry.android.core.LifecycleWatcher) self).j;
                    l2 = l2 + l4;
                    i2 = Long.compare(l2, l0);
                    if (i2 > 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o2 = ((api.io.sentry.android.core.LifecycleWatcher) self).i;
                    i2 = ((api.java.util.concurrent.atomic.AtomicBoolean) o2).get();
                    if (i2 != 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.io.sentry.android.core.LifecycleWatcher) self).n;
                    o2 = ((api.io.sentry.IHub) o2).v();
                    o2 = ((api.io.sentry.SentryOptions) o2).getReplayController();
                    ((api.io.sentry.ReplayController) o2).c();
                    block = 8; continue;
                case 5:
                    i2 = ((api.io.sentry.android.core.LifecycleWatcher) self).o;
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.io.sentry.android.core.LifecycleWatcher) self).n;
                    ((api.io.sentry.IHub) o2).p();
                case 7:
                    o2 = ((api.io.sentry.android.core.LifecycleWatcher) self).n;
                    o2 = ((api.io.sentry.IHub) o2).v();
                    o2 = ((api.io.sentry.SentryOptions) o2).getReplayController();
                    ((api.io.sentry.ReplayController) o2).start();
                case 8:
                    o2 = ((api.io.sentry.android.core.LifecycleWatcher) self).i;
                    i3 = 0;
                    o3 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o2).set(i3);
                    o2 = ((api.io.sentry.android.core.LifecycleWatcher) self).e;
                    ((api.java.util.concurrent.atomic.AtomicLong) o2).set(l0);
                    return;
            }
        }
    }

    /** onStart(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void onStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.io.sentry.android.core.LifecycleWatcher) self).h();
        arg1 = "foreground";
        ((api.io.sentry.android.core.LifecycleWatcher) self).d(arg1);
        arg1 = api.io.sentry.android.core.AppState.a();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.AppState) arg1).c(i0);
        return;
    }

    /** onStop(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void onStop(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        arg1 = ((api.io.sentry.android.core.LifecycleWatcher) self).q;
        l0 = ((api.io.sentry.transport.ICurrentDateProvider) arg1).a();
        arg1 = ((api.io.sentry.android.core.LifecycleWatcher) self).e;
        ((api.java.util.concurrent.atomic.AtomicLong) arg1).set(l0);
        arg1 = ((api.io.sentry.android.core.LifecycleWatcher) self).n;
        arg1 = ((api.io.sentry.IHub) arg1).v();
        arg1 = ((api.io.sentry.SentryOptions) arg1).getReplayController();
        ((api.io.sentry.ReplayController) arg1).a();
        ((api.io.sentry.android.core.LifecycleWatcher) self).g();
        arg1 = api.io.sentry.android.core.AppState.a();
        i0 = 1;
        ((api.io.sentry.android.core.AppState) arg1).c(i0);
        arg1 = "background";
        ((api.io.sentry.android.core.LifecycleWatcher) self).d(arg1);
        return;
    }
}
