package lowered.io.sentry.android.replay;

/** io.sentry.android.replay.w */
public final class w {
    /** Lio/sentry/android/replay/w$a; */
    public static Object p;
    /** Lio/sentry/q2; */
    public Object e;
    /** Lio/sentry/android/replay/r; */
    public Object i;
    /** Lio/sentry/android/replay/util/i; */
    public Object j;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object k;
    /** Ljava/util/ArrayList; */
    public Object l;
    /** Lio/sentry/android/replay/q; */
    public Object m;
    /** Ljava/util/concurrent/ScheduledFuture; */
    public Object n;
    /** Le7/g; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.io.sentry.android.replay.w$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.w$a) o0).$init(o1);
        api.io.sentry.android.replay.w.p = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/android/replay/r;Lio/sentry/android/replay/util/i;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "options";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "mainLooperHandler";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.w) self).e = arg1;
        ((api.io.sentry.android.replay.w) self).i = arg2;
        ((api.io.sentry.android.replay.w) self).j = arg3;
        arg1 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 0;
        arg2 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).$init(iA2);
        ((api.io.sentry.android.replay.w) self).k = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.io.sentry.android.replay.w) self).l = arg1;
        arg1 = api.io.sentry.android.replay.w$c.e;
        arg1 = api.e7.h.b(arg1);
        ((api.io.sentry.android.replay.w) self).o = arg1;
        return;
    }

    /** i(Lio/sentry/android/replay/w;)V */
    public static void i(Object arg1) throws Throwable {
        api.io.sentry.android.replay.w.p(arg1);
        return;
    }

    /** p(Lio/sentry/android/replay/w;)V */
    public static void p(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.io.sentry.android.replay.w) arg1).m;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.replay.q) arg1).h();
                case 2:
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.w) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.replay.q) o0).t();
                case 2:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.w) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.replay.q) o0).u();
                case 2:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.io.sentry.android.replay.w) self).stop();
        o0 = ((api.io.sentry.android.replay.w) self).n();
        o1 = "capturer";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o1 = ((api.io.sentry.android.replay.w) self).e;
        api.io.sentry.android.replay.util.g.d(o0, o1);
        return;
    }

    /** f(Landroid/view/View;Z)V */
    public static void f(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "root";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    oA2 = ((api.io.sentry.android.replay.w) self).l;
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.java.util.ArrayList) oA2).add(o0);
                    oA2 = ((api.io.sentry.android.replay.w) self).m;
                    if (oA2 == null) { block = 12; continue; }
                case 2:
                    ((api.io.sentry.android.replay.q) oA2).g(arg1);
                    block = 12; continue;
                case 3:
                    oA2 = ((api.io.sentry.android.replay.w) self).m;
                    if (oA2 == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.android.replay.q) oA2).v(arg1);
                case 5:
                    oA2 = ((api.io.sentry.android.replay.w) self).l;
                    o0 = api.io.sentry.android.replay.w$d.$allocate();
                    ((api.io.sentry.android.replay.w$d) o0).$init(arg1);
                    api.f7.q.I(oA2, o0);
                    oA2 = ((api.io.sentry.android.replay.w) self).l;
                    oA2 = api.f7.q.y0(oA2);
                    oA2 = bridge.Runtime.cast(oA2, api.java.lang.ref.WeakReference.class);
                    if (oA2 == null) { block = 7; continue; }
                case 6:
                    oA2 = ((api.java.lang.ref.Reference) oA2).get();
                    oA2 = bridge.Runtime.cast(oA2, api.android.view.View.class);
                    block = 8; continue;
                case 7:
                    arg2 = 0;
                    oA2 = null;
                case 8:
                    if (oA2 == null) { block = 12; continue; }
                case 9:
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, oA2);
                    if (iA1 != 0) { block = 12; continue; }
                case 10:
                    arg1 = ((api.io.sentry.android.replay.w) self).m;
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    ((api.io.sentry.android.replay.q) arg1).g(oA2);
                case 12:
                    return;
            }
        }
    }

    /** n()Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.w) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledExecutorService.class);
        return o0;
    }

    /** n0(Lio/sentry/android/replay/s;)V */
    public static void n0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recorderConfig";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.io.sentry.android.replay.w) self).k;
                    i1 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).getAndSet(i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.android.replay.q.$allocate();
                    o1 = ((api.io.sentry.android.replay.w) self).e;
                    o2 = ((api.io.sentry.android.replay.w) self).j;
                    o3 = ((api.io.sentry.android.replay.w) self).i;
                    ((api.io.sentry.android.replay.q) o0).$init(arg1, o1, o2, o3);
                    ((api.io.sentry.android.replay.w) self).m = o0;
                    o4 = ((api.io.sentry.android.replay.w) self).n();
                    o0 = "capturer";
                    api.kotlin.jvm.internal.p.f(o4, o0);
                    o5 = ((api.io.sentry.android.replay.w) self).e;
                    iA1 = ((api.io.sentry.android.replay.s) arg1).b();
                    l0 = (long) iA1;
                    l2 = 1000L;
                    l9 = l2 / l0;
                    o11 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    o12 = api.io.sentry.android.replay.v.$allocate();
                    ((api.io.sentry.android.replay.v) o12).$init(self);
                    o6 = "WindowRecorder.capture";
                    l7 = 100L;
                    arg1 = api.io.sentry.android.replay.util.g.e(o4, o5, o6, l7, l9, o11, o12);
                    ((api.io.sentry.android.replay.w) self).n = arg1;
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.w) self).l;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.io.sentry.android.replay.w) self).m;
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    ((api.io.sentry.android.replay.q) o2).v(o1);
                    block = 1; continue;
                case 4:
                    o0 = ((api.io.sentry.android.replay.w) self).m;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.io.sentry.android.replay.q) o0).l();
                case 6:
                    o0 = ((api.io.sentry.android.replay.w) self).l;
                    ((api.java.util.ArrayList) o0).clear();
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.replay.w) self).m = o0;
                    o1 = ((api.io.sentry.android.replay.w) self).n;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    ((api.java.util.concurrent.Future) o1).cancel(i2);
                case 8:
                    ((api.io.sentry.android.replay.w) self).n = o0;
                    o0 = ((api.io.sentry.android.replay.w) self).k;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i2);
                    return;
            }
        }
    }
}
