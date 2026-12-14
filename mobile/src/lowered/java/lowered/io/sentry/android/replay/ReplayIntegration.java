package lowered.io.sentry.android.replay;

/** io.sentry.android.replay.ReplayIntegration */
public final class ReplayIntegration {
    /** Landroid/content/Context; */
    public Object e;
    /** Lio/sentry/transport/p; */
    public Object i;
    /** Lt7/a; */
    public Object j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    /** Lkotlin/jvm/functions/Function2; */
    public Object l;
    /** Lio/sentry/q2; */
    public Object m;
    /** Lio/sentry/O; */
    public Object n;
    /** Lio/sentry/android/replay/f; */
    public Object o;
    /** Lio/sentry/android/replay/gestures/a; */
    public Object p;
    /** Le7/g; */
    public Object q;
    /** Le7/g; */
    public Object r;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object s;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object t;
    /** Lio/sentry/android/replay/capture/h; */
    public Object u;
    /** Lio/sentry/Y0; */
    public Object v;
    /** Lkotlin/jvm/functions/Function1; */
    public Object w;
    /** Lio/sentry/android/replay/util/i; */
    public Object x;
    /** Lt7/a; */
    public Object y;
    /** Lio/sentry/android/replay/s; */
    public Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/content/Context;Lio/sentry/transport/p;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dateProvider";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o2 = api.io.sentry.android.replay.util.c.a(arg1);
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o3 = arg2;
        ((api.io.sentry.android.replay.ReplayIntegration) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Lio/sentry/transport/p;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dateProvider";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.ReplayIntegration) self).e = arg1;
        ((api.io.sentry.android.replay.ReplayIntegration) self).i = arg2;
        ((api.io.sentry.android.replay.ReplayIntegration) self).j = arg3;
        ((api.io.sentry.android.replay.ReplayIntegration) self).k = arg4;
        ((api.io.sentry.android.replay.ReplayIntegration) self).l = arg5;
        arg1 = api.io.sentry.android.replay.ReplayIntegration$d.e;
        arg1 = api.e7.h.b(arg1);
        ((api.io.sentry.android.replay.ReplayIntegration) self).q = arg1;
        arg1 = api.e7.k.NONE;
        arg2 = api.io.sentry.android.replay.ReplayIntegration$e.e;
        arg1 = api.e7.h.a(arg1, arg2);
        ((api.io.sentry.android.replay.ReplayIntegration) self).r = arg1;
        arg1 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 0;
        arg2 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).$init(iA2);
        ((api.io.sentry.android.replay.ReplayIntegration) self).s = arg1;
        arg1 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).$init(iA2);
        ((api.io.sentry.android.replay.ReplayIntegration) self).t = arg1;
        arg1 = api.io.sentry.B0.b();
        arg2 = "getInstance()";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.io.sentry.android.replay.ReplayIntegration) self).v = arg1;
        arg1 = api.io.sentry.android.replay.util.i.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.io.sentry.android.replay.util.i) arg1).$init(arg2, iA3, arg2);
        ((api.io.sentry.android.replay.ReplayIntegration) self).x = arg1;
        return;
    }

    /** E0(Lio/sentry/android/replay/ReplayIntegration;)V */
    public static void E0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o15 = null, o16 = null, o18 = null, o19 = null, o20 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i12 = 0, i13 = 0, i14 = 0, i17 = 0;
        long l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "this$0";
                    api.kotlin.jvm.internal.p.g(o0, o1);
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    o2 = "options";
                    i3 = 0;
                    o3 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.x(o2);
                    o1 = o3;
                case 2:
                    o4 = "replay.json";
                    o5 = api.java.lang.String.class;
                    o1 = api.io.sentry.cache.q.B(o1, o4, o5);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i4 = 1;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    api.io.sentry.android.replay.ReplayIntegration.s0(o0, o3, i4, o3);
                    return;
                case 4:
                    o11 = api.io.sentry.protocol.r.$allocate();
                    ((api.io.sentry.protocol.r) o11).$init(o1);
                    o5 = api.io.sentry.protocol.r.i;
                    i5 = api.kotlin.jvm.internal.p.b(o11, o5);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    api.io.sentry.android.replay.ReplayIntegration.s0(o0, o3, i4, o3);
                    return;
                case 6:
                    o5 = api.io.sentry.android.replay.h.r;
                    o6 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    if (o6 != null) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.p.x(o2);
                    o6 = o3;
                case 8:
                    o7 = ((api.io.sentry.android.replay.ReplayIntegration) o0).l;
                    o5 = ((api.io.sentry.android.replay.h$a) o5).c(o6, o11, o7);
                    if (o5 != null) { block = 10; continue; }
                case 9:
                    api.io.sentry.android.replay.ReplayIntegration.s0(o0, o3, i4, o3);
                    return;
                case 10:
                    o4 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    if (o4 != null) { block = 12; continue; }
                case 11:
                    api.kotlin.jvm.internal.p.x(o2);
                    o4 = o3;
                case 12:
                    o6 = api.io.sentry.e$a.$allocate();
                    ((api.io.sentry.e$a) o6).$init();
                    o7 = "breadcrumbs.json";
                    o8 = api.java.util.List.class;
                    o4 = api.io.sentry.cache.q.C(o4, o7, o8, o6);
                    i6 = (o4 instanceof api.java.util.List ? 1 : 0);
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    o19 = o4;
                    block = 15; continue;
                case 14:
                    o19 = o3;
                case 15:
                    o4 = api.io.sentry.android.replay.capture.h.a;
                    o6 = ((api.io.sentry.android.replay.ReplayIntegration) o0).n;
                    o7 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    if (o7 != null) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.p.x(o2);
                    o7 = o3;
                case 17:
                    l8 = ((api.io.sentry.android.replay.c) o5).b();
                    o10 = ((api.io.sentry.android.replay.c) o5).h();
                    i12 = ((api.io.sentry.android.replay.c) o5).d();
                    o2 = ((api.io.sentry.android.replay.c) o5).e();
                    i13 = ((api.io.sentry.android.replay.s) o2).c();
                    o2 = ((api.io.sentry.android.replay.c) o5).e();
                    i14 = ((api.io.sentry.android.replay.s) o2).d();
                    o2 = ((api.io.sentry.android.replay.c) o5).e();
                    i17 = ((api.io.sentry.android.replay.s) o2).b();
                    o16 = ((api.io.sentry.android.replay.c) o5).a();
                    o15 = ((api.io.sentry.android.replay.c) o5).f();
                    o18 = ((api.io.sentry.android.replay.c) o5).g();
                    o2 = api.java.util.LinkedList.$allocate();
                    o3 = ((api.io.sentry.android.replay.c) o5).c();
                    ((api.java.util.LinkedList) o2).$init(o3);
                    o5 = o4;
                    o20 = o2;
                    o2 = ((api.io.sentry.android.replay.capture.h$a) o5).c(o6, o7, l8, o10, o11, i12, i13, i14, o15, o16, i17, o18, o19, o20);
                    i3 = (o2 instanceof api.io.sentry.android.replay.capture.h$c$a ? 1 : 0);
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    o3 = api.io.sentry.android.replay.ReplayIntegration$a.$allocate();
                    ((api.io.sentry.android.replay.ReplayIntegration$a) o3).$init();
                    o3 = api.io.sentry.util.j.e(o3);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.android.replay.capture.h$c$a.class);
                    o4 = ((api.io.sentry.android.replay.ReplayIntegration) o0).n;
                    o5 = "hint";
                    api.kotlin.jvm.internal.p.f(o3, o5);
                    ((api.io.sentry.android.replay.capture.h$c$a) o2).a(o4, o3);
                case 19:
                    ((api.io.sentry.android.replay.ReplayIntegration) o0).p0(o1);
                    return;
            }
        }
    }

    /** N(Lkotlin/jvm/internal/G;Lio/sentry/V;)V */
    public static void N(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.android.replay.ReplayIntegration.R0(arg1, arg2);
        return;
    }

    /** R(Lio/sentry/android/replay/ReplayIntegration;)V */
    public static void R(Object arg1) throws Throwable {
        api.io.sentry.android.replay.ReplayIntegration.E0(arg1);
        return;
    }

    /** R0(Lkotlin/jvm/internal/G;Lio/sentry/V;)V */
    public static void R0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$screen";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg2 = ((api.io.sentry.V) arg2).v();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i1 = 46;
                    i2 = 2;
                    o0 = api.N8.o.T0(arg2, i1, o0, i2, o0);
                case 2:
                    ((api.kotlin.jvm.internal.G) arg1).e = o0;
                    return;
            }
        }
    }

    /** X(Lio/sentry/android/replay/ReplayIntegration;)V */
    public static void X(Object arg1) throws Throwable {
        ((api.io.sentry.android.replay.ReplayIntegration) arg1).l0();
        return;
    }

    /** f0(Lio/sentry/android/replay/ReplayIntegration;)Lio/sentry/android/replay/capture/h; */
    public static Object f0(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.ReplayIntegration) arg1).u;
        return arg1;
    }

    /** s0(Lio/sentry/android/replay/ReplayIntegration;Ljava/lang/String;ILjava/lang/Object;)V */
    public static void s0(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = "";
                case 2:
                    ((api.io.sentry.android.replay.ReplayIntegration) arg1).p0(arg2);
                    return;
            }
        }
    }

    /** D(Landroid/graphics/Bitmap;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bitmap";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o0).$init();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).n;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = api.io.sentry.android.replay.k.$allocate();
                    ((api.io.sentry.android.replay.k) o2).$init(o0);
                    ((api.io.sentry.O) o1).s(o2);
                case 2:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = api.io.sentry.android.replay.ReplayIntegration$c.$allocate();
                    ((api.io.sentry.android.replay.ReplayIntegration$c) o2).$init(arg1, o0, self);
                    ((api.io.sentry.android.replay.capture.h) o1).o(arg1, o2);
                case 4:
                    return;
            }
        }
    }

    /** I0()Lio/sentry/util/s; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).q;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.util.s.class);
        return o0;
    }

    /** K()Lio/sentry/Y0; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).v;
        return o0;
    }

    /** P0()Lio/sentry/protocol/r; */
    public static Object P0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.capture.h) o0).i();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.io.sentry.protocol.r.i;
                    o1 = "EMPTY_ID";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                case 3:
                    return o0;
            }
        }
    }

    /** Q0()Lio/sentry/android/replay/m; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).r;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.m.class);
        return o0;
    }

    /** S0()V */
    public static void S0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).o;
                    i0 = (o0 instanceof api.io.sentry.android.replay.d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).Q0();
                    o0 = ((api.io.sentry.android.replay.m) o0).c();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).o;
                    o2 = "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.d.class);
                    ((api.java.util.Collection) o0).add(o1);
                case 2:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).Q0();
                    o0 = ((api.io.sentry.android.replay.m) o0).c();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).p;
                    ((api.java.util.Collection) o0).add(o1);
                    return;
            }
        }
    }

    /** T0(Lio/sentry/Y0;)V */
    public static void T0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "converter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.io.sentry.android.replay.ReplayIntegration) self).v = arg1;
        return;
    }

    /** U0()V */
    public static void U0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).o;
                    i0 = (o0 instanceof api.io.sentry.android.replay.d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).Q0();
                    o0 = ((api.io.sentry.android.replay.m) o0).c();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).o;
                    o2 = "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.d.class);
                    ((api.java.util.Collection) o0).remove(o1);
                case 2:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).Q0();
                    o0 = ((api.io.sentry.android.replay.m) o0).c();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).p;
                    ((api.java.util.Collection) o0).remove(o1);
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).s;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).t;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).o;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.android.replay.f) o0).a();
                case 5:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.android.replay.capture.h) o0).a();
                case 7:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).s;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).t;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.android.replay.capture.h) o0).c();
                case 5:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).o;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.android.replay.f) o0).c();
                case 7:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).s;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).m;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "options";
                    api.kotlin.jvm.internal.p.x(o0);
                    o0 = o1;
                case 4:
                    o0 = ((api.io.sentry.q2) o0).getConnectionStatusProvider();
                    ((api.io.sentry.L) o0).d(self);
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).n;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.io.sentry.O) o0).d();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.transport.z) o0).E0(self);
                case 7:
                    try {
                        o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).e;
                        ((api.android.content.Context) o0).unregisterComponentCallbacks(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).stop();
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).o;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.java.io.Closeable) o0).close();
                case 10:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).o = o1;
                    return;
            }
        }
    }

    /** f(Landroid/view/MotionEvent;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.replay.capture.h) o0).f(arg1);
                case 2:
                    return;
            }
        }
    }

    /** i(Ljava/lang/Boolean;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).s;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).t;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    o0 = api.io.sentry.protocol.r.i;
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.io.sentry.android.replay.capture.h) o1).i();
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    i0 = ((api.io.sentry.protocol.r) o0).$equals(o1);
                    if (i0 == 0) { block = 11; continue; }
                case 7:
                    arg1 = ((api.io.sentry.android.replay.ReplayIntegration) self).m;
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    arg1 = "options";
                    api.kotlin.jvm.internal.p.x(arg1);
                    block = 10; continue;
                case 9:
                    o2 = arg1;
                case 10:
                    arg1 = ((api.io.sentry.q2) o2).getLogger();
                    o0 = api.io.sentry.h2.DEBUG;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Replay id is not set, not capturing for event";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    return;
                case 11:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o1 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    o1 = api.io.sentry.android.replay.ReplayIntegration$b.$allocate();
                    ((api.io.sentry.android.replay.ReplayIntegration$b) o1).$init(self);
                    ((api.io.sentry.android.replay.capture.h) o0).n(iA1, o1);
                case 13:
                    arg1 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    o2 = ((api.io.sentry.android.replay.capture.h) arg1).j();
                case 15:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).u = o2;
                case 16:
                    return;
            }
        }
    }

    /** l0()V */
    public static void l0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    i0 = (o0 instanceof api.io.sentry.android.replay.capture.m ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).m;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "options";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    o0 = ((api.io.sentry.q2) o0).getConnectionStatusProvider();
                    o0 = ((api.io.sentry.L) o0).b();
                    o1 = api.io.sentry.L$a.DISCONNECTED;
                    if (o0 == o1) { block = 11; continue; }
                case 4:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).n;
                    i1 = 1;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.io.sentry.O) o0).d();
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o2 = api.io.sentry.i.All;
                    i0 = ((api.io.sentry.transport.z) o0).N(o2);
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).n;
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    o0 = ((api.io.sentry.O) o0).d();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o2 = api.io.sentry.i.Replay;
                    i0 = ((api.io.sentry.transport.z) o0).N(o2);
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).a();
                case 12:
                    return;
            }
        }
    }

    /** n(Lio/sentry/L$a;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "status";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    i0 = (o0 instanceof api.io.sentry.android.replay.capture.m ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.L$a.DISCONNECTED;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).a();
                    block = 5; continue;
                case 4:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).c();
                case 5:
                    return;
            }
        }
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newConfig";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.io.sentry.android.replay.ReplayIntegration) self).s;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).get();
                    if (iA1 == 0) { block = 19; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.replay.ReplayIntegration) self).t;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).get();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 19; continue;
                case 3:
                    arg1 = ((api.io.sentry.android.replay.ReplayIntegration) self).o;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.android.replay.f) arg1).stop();
                case 5:
                    arg1 = ((api.io.sentry.android.replay.ReplayIntegration) self).k;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o1 = api.java.lang.Boolean.TRUE;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.replay.s.class);
                    if (arg1 != null) { block = 10; continue; }
                case 7:
                    arg1 = api.io.sentry.android.replay.s.g;
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).e;
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) self).m;
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = "options";
                    api.kotlin.jvm.internal.p.x(o2);
                    o2 = o0;
                case 9:
                    o2 = ((api.io.sentry.q2) o2).getExperimental();
                    o2 = ((api.io.sentry.z) o2).a();
                    o3 = "options.experimental.sessionReplay";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    arg1 = ((api.io.sentry.android.replay.s$a) arg1).b(o1, o2);
                case 10:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).z = arg1;
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    o2 = "recorderConfig";
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    api.kotlin.jvm.internal.p.x(o2);
                    arg1 = o0;
                case 13:
                    ((api.io.sentry.android.replay.capture.h) o1).g(arg1);
                case 14:
                    arg1 = ((api.io.sentry.android.replay.ReplayIntegration) self).o;
                    if (arg1 == null) { block = 19; continue; }
                case 15:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).z;
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.p.x(o2);
                    block = 18; continue;
                case 17:
                    o0 = o1;
                case 18:
                    ((api.io.sentry.android.replay.f) arg1).n0(o0);
                case 19:
                    return;
            }
        }
    }

    /** onLowMemory()V */
    public static void onLowMemory(Object self) throws Throwable {
        return;
    }

    /** p(Lio/sentry/transport/z;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rateLimiter";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    i0 = (o0 instanceof api.io.sentry.android.replay.capture.m ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.i.All;
                    i0 = ((api.io.sentry.transport.z) arg1).N(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = api.io.sentry.i.Replay;
                    iA1 = ((api.io.sentry.transport.z) arg1).N(o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).c();
                    block = 7; continue;
                case 6:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).a();
                case 7:
                    return;
            }
        }
    }

    /** p0(Ljava/lang/String;)V */
    public static void p0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).m;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "options";
                    api.kotlin.jvm.internal.p.x(o0);
                    o0 = o1;
                case 2:
                    o0 = ((api.io.sentry.q2) o0).getCacheDirPath();
                    if (o0 == null) { block = 12; continue; }
                case 3:
                    o2 = api.java.io.File.$allocate();
                    ((api.java.io.File) o2).$init(o0);
                    o0 = ((api.java.io.File) o2).listFiles();
                    if (o0 == null) { block = 12; continue; }
                case 4:
                    o2 = "listFiles()";
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 5:
                    if (i4 >= i2) { block = 12; continue; }
                case 6:
                    o5 = ((Object[]) o0)[i4];
                    o6 = ((api.java.io.File) o5).getName();
                    o7 = "name";
                    api.kotlin.jvm.internal.p.f(o6, o7);
                    o7 = "replay_";
                    i8 = 2;
                    i7 = api.N8.o.K(o6, o7, i3, i8, o1);
                    if (i7 == 0) { block = 11; continue; }
                case 7:
                    o7 = ((api.io.sentry.android.replay.ReplayIntegration) self).P0();
                    o7 = ((api.io.sentry.protocol.r) o7).$toString();
                    o9 = "replayId.toString()";
                    api.kotlin.jvm.internal.p.f(o7, o9);
                    i7 = api.N8.o.P(o6, o7, i3, i8, o1);
                    if (i7 != 0) { block = 11; continue; }
                case 8:
                    i7 = api.N8.o.y(arg1);
                    i7 = i7 ^ 1;
                    if (i7 == 0) { block = 10; continue; }
                case 9:
                    i6 = api.N8.o.P(o6, arg1, i3, i8, o1);
                    if (i6 != 0) { block = 11; continue; }
                case 10:
                    api.io.sentry.util.e.a(o5);
                case 11:
                    i4 = i4 + 1;
                    block = 5; continue;
                case 12:
                    return;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o21 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i18 = 0, i20 = 0, i21 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).s;
                    i1 = ((api.java.util.concurrent.atomic.AtomicBoolean) o1).get();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).t;
                    i2 = 1;
                    i1 = ((api.java.util.concurrent.atomic.AtomicBoolean) o1).getAndSet(i2);
                    i2 = 0;
                    o2 = null;
                    o3 = "options";
                    i4 = 0;
                    o4 = null;
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    api.kotlin.jvm.internal.p.x(o3);
                    block = 6; continue;
                case 5:
                    o4 = o1;
                case 6:
                    o1 = ((api.io.sentry.q2) o4).getLogger();
                    o3 = api.io.sentry.h2.DEBUG;
                    o4 = "Session replay is already being recorded, not starting a new one";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o1).c(o3, o4, o2);
                    return;
                case 7:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).I0();
                    o5 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.p.x(o3);
                    o5 = o4;
                case 9:
                    o5 = ((api.io.sentry.q2) o5).getExperimental();
                    o5 = ((api.io.sentry.z) o5).a();
                    o5 = ((api.io.sentry.s2) o5).j();
                    i1 = api.io.sentry.android.replay.util.m.a(o1, o5);
                    if (i1 != 0) { block = 17; continue; }
                case 10:
                    o5 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    if (o5 != null) { block = 12; continue; }
                case 11:
                    api.kotlin.jvm.internal.p.x(o3);
                    o5 = o4;
                case 12:
                    o5 = ((api.io.sentry.q2) o5).getExperimental();
                    o5 = ((api.io.sentry.z) o5).a();
                    i5 = ((api.io.sentry.s2) o5).o();
                    if (i5 != 0) { block = 17; continue; }
                case 13:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    if (o1 != null) { block = 15; continue; }
                case 14:
                    api.kotlin.jvm.internal.p.x(o3);
                    block = 16; continue;
                case 15:
                    o4 = o1;
                case 16:
                    o1 = ((api.io.sentry.q2) o4).getLogger();
                    o3 = api.io.sentry.h2.INFO;
                    o4 = "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o1).c(o3, o4, o2);
                    return;
                case 17:
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) o0).k;
                    if (o2 == null) { block = 19; continue; }
                case 18:
                    o5 = api.java.lang.Boolean.FALSE;
                    o2 = ((api.kotlin.jvm.functions.Function1) o2).invoke(o5);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.android.replay.s.class);
                    if (o2 != null) { block = 22; continue; }
                case 19:
                    o2 = api.io.sentry.android.replay.s.g;
                    o5 = ((api.io.sentry.android.replay.ReplayIntegration) o0).e;
                    o6 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    if (o6 != null) { block = 21; continue; }
                case 20:
                    api.kotlin.jvm.internal.p.x(o3);
                    o6 = o4;
                case 21:
                    o6 = ((api.io.sentry.q2) o6).getExperimental();
                    o6 = ((api.io.sentry.z) o6).a();
                    o7 = "options.experimental.sessionReplay";
                    api.kotlin.jvm.internal.p.f(o6, o7);
                    o2 = ((api.io.sentry.android.replay.s$a) o2).b(o5, o6);
                case 22:
                    ((api.io.sentry.android.replay.ReplayIntegration) o0).z = o2;
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) o0).w;
                    if (o2 == null) { block = 26; continue; }
                case 23:
                    o5 = api.java.lang.Boolean.valueOf(i1);
                    o2 = ((api.kotlin.jvm.functions.Function1) o2).invoke(o5);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.android.replay.capture.h.class);
                    if (o2 != null) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    o5 = o2;
                    block = 36; continue;
                case 26:
                    if (i1 == 0) { block = 32; continue; }
                case 27:
                    o1 = api.io.sentry.android.replay.capture.m.$allocate();
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    api.kotlin.jvm.internal.p.x(o3);
                    o6 = o4;
                    block = 30; continue;
                case 29:
                    o6 = o2;
                case 30:
                    o7 = ((api.io.sentry.android.replay.ReplayIntegration) o0).n;
                    o8 = ((api.io.sentry.android.replay.ReplayIntegration) o0).i;
                    o10 = ((api.io.sentry.android.replay.ReplayIntegration) o0).l;
                    i11 = 8;
                    i12 = 0;
                    o12 = null;
                    i9 = 0;
                    o9 = null;
                    o5 = o1;
                    ((api.io.sentry.android.replay.capture.m) o5).$init(o6, o7, o8, o9, o10, i11, o12);
                case 31:
                    o2 = o1;
                    block = 25; continue;
                case 32:
                    o1 = api.io.sentry.android.replay.capture.f.$allocate();
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) o0).m;
                    if (o2 != null) { block = 34; continue; }
                case 33:
                    api.kotlin.jvm.internal.p.x(o3);
                    o14 = o4;
                    block = 35; continue;
                case 34:
                    o14 = o2;
                case 35:
                    o15 = ((api.io.sentry.android.replay.ReplayIntegration) o0).n;
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) o0).i;
                    o17 = ((api.io.sentry.android.replay.ReplayIntegration) self).I0();
                    o3 = ((api.io.sentry.android.replay.ReplayIntegration) o0).l;
                    i20 = 16;
                    i21 = 0;
                    o21 = null;
                    i18 = 0;
                    o18 = null;
                    o13 = o1;
                    o16 = o2;
                    o19 = o3;
                    ((api.io.sentry.android.replay.capture.f) o13).$init(o14, o15, o16, o17, o18, o19, i20, o21);
                    block = 31; continue;
                case 36:
                    ((api.io.sentry.android.replay.ReplayIntegration) o0).u = o5;
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).z;
                    o2 = "recorderConfig";
                    if (o1 != null) { block = 38; continue; }
                case 37:
                    api.kotlin.jvm.internal.p.x(o2);
                    o6 = o4;
                    block = 39; continue;
                case 38:
                    o6 = o1;
                case 39:
                    i10 = 14;
                    i11 = 0;
                    o11 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    api.io.sentry.android.replay.capture.h$b.a(o5, o6, i7, o8, o9, i10, o11);
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).o;
                    if (o1 == null) { block = 44; continue; }
                case 40:
                    o3 = ((api.io.sentry.android.replay.ReplayIntegration) o0).z;
                    if (o3 != null) { block = 42; continue; }
                case 41:
                    api.kotlin.jvm.internal.p.x(o2);
                    block = 43; continue;
                case 42:
                    o4 = o3;
                case 43:
                    ((api.io.sentry.android.replay.f) o1).n0(o4);
                case 44:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).S0();
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).s;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).t;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).U0();
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).o;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.android.replay.f) o0).stop();
                case 5:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).p;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.android.replay.gestures.a) o0).b();
                case 7:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.io.sentry.android.replay.capture.h) o0).stop();
                case 9:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).t;
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).u;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.io.sentry.android.replay.capture.h) o0).close();
                case 11:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.replay.ReplayIntegration) self).u = o0;
                case 12:
                    return;
            }
        }
    }

    /** v(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "hub";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.io.sentry.android.replay.ReplayIntegration) self).m = arg2;
                    o0 = ((api.io.sentry.q2) arg2).getExperimental();
                    o0 = ((api.io.sentry.z) o0).a();
                    i0 = ((api.io.sentry.s2) o0).n();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.q2) arg2).getExperimental();
                    o0 = ((api.io.sentry.z) o0).a();
                    i0 = ((api.io.sentry.s2) o0).o();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.io.sentry.q2) arg2).getLogger();
                    arg2 = api.io.sentry.h2.INFO;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "Session replay is disabled, no sample rate specified";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                    return;
                case 3:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).n = arg1;
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).j;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.t7.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.f.class);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.io.sentry.android.replay.w.$allocate();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).x;
                    ((api.io.sentry.android.replay.w) o0).$init(arg2, self, o1);
                case 6:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).o = o0;
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).y;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.t7.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.gestures.a.class);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.io.sentry.android.replay.gestures.a.$allocate();
                    ((api.io.sentry.android.replay.gestures.a) o0).$init(arg2, self);
                case 9:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).p = o0;
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).s;
                    i1 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    o0 = ((api.io.sentry.q2) arg2).getConnectionStatusProvider();
                    ((api.io.sentry.L) o0).c(self);
                    arg1 = ((api.io.sentry.O) arg1).d();
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    ((api.io.sentry.transport.z) arg1).p(self);
                case 11:
                    try {
                        arg1 = ((api.io.sentry.android.replay.ReplayIntegration) self).e;
                        ((api.android.content.Context) arg1).registerComponentCallbacks(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.q2) arg2).getLogger();
                    o0 = api.io.sentry.h2.INFO;
                    o1 = "ComponentCallbacks is not available, orientation changes won\'t be handled by Session replay";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 14:
                    arg1 = "Replay";
                    api.io.sentry.util.k.a(arg1);
                    arg1 = api.io.sentry.f2.c();
                    arg2 = "maven:io.sentry:sentry-android-replay";
                    o0 = "7.18.0";
                    ((api.io.sentry.f2) arg1).b(arg2, o0);
                    ((api.io.sentry.android.replay.ReplayIntegration) self).x0();
                    return;
            }
        }
    }

    /** x0()V */
    public static void x0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).m;
                    i1 = 0;
                    o1 = null;
                    o2 = "options";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.x(o2);
                    o0 = o1;
                case 2:
                    o0 = ((api.io.sentry.q2) o0).getExecutorService();
                    o3 = "options.executorService";
                    api.kotlin.jvm.internal.p.f(o0, o3);
                    o3 = ((api.io.sentry.android.replay.ReplayIntegration) self).m;
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.p.x(o2);
                    block = 5; continue;
                case 4:
                    o1 = o3;
                case 5:
                    o2 = api.io.sentry.android.replay.j.$allocate();
                    ((api.io.sentry.android.replay.j) o2).$init(self);
                    o3 = "ReplayIntegration.finalize_previous_replay";
                    api.io.sentry.android.replay.util.g.g(o0, o1, o3, o2);
                    return;
            }
        }
    }
}
