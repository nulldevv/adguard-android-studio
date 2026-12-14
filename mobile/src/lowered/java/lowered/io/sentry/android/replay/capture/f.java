package lowered.io.sentry.android.replay.capture;

/** io.sentry.android.replay.capture.f */
public final class f {
    /** Lio/sentry/android/replay/capture/f$a; */
    public static Object z;
    /** Lio/sentry/q2; */
    public Object u;
    /** Lio/sentry/O; */
    public Object v;
    /** Lio/sentry/transport/p; */
    public Object w;
    /** Lio/sentry/util/s; */
    public Object x;
    /** Ljava/util/List; */
    public Object y;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.io.sentry.android.replay.capture.f$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.capture.f$a) o0).$init(o1);
        api.io.sentry.android.replay.capture.f.z = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Lio/sentry/util/s;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = "options";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dateProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "random";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg5;
        o5 = arg6;
        ((api.io.sentry.android.replay.capture.a) o0).$init(o1, o2, o3, o4, o5);
        ((api.io.sentry.android.replay.capture.f) self).u = arg1;
        ((api.io.sentry.android.replay.capture.f) self).v = arg2;
        ((api.io.sentry.android.replay.capture.f) self).w = arg3;
        ((api.io.sentry.android.replay.capture.f) self).x = arg4;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.io.sentry.android.replay.capture.f) self).y = arg1;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Lio/sentry/util/s;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg7 & 16;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o7 = o1;
                    block = 3; continue;
                case 2:
                    o7 = arg5;
                case 3:
                    i0 = arg7 & 32;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o8 = o1;
                    block = 6; continue;
                case 5:
                    o8 = arg6;
                case 6:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    ((api.io.sentry.android.replay.capture.f) o2).$init(o3, o4, o5, o6, o7, o8);
                    return;
            }
        }
    }

    /** E(Lio/sentry/android/replay/capture/f;Lkotlin/jvm/functions/Function2;J)V */
    public static void E(Object arg1, Object arg2, long arg3) throws Throwable {
        api.io.sentry.android.replay.capture.f.R(arg1, arg2, arg3);
        return;
    }

    /** F(Lio/sentry/android/replay/capture/f;Lio/sentry/V;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.android.replay.capture.f.N(arg1, arg2);
        return;
    }

    /** G(Lio/sentry/android/replay/capture/f;JLjava/util/Date;Lio/sentry/protocol/r;IIILkotlin/jvm/functions/Function1;)V */
    public static void G(Object arg1, long arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        api.io.sentry.android.replay.capture.f.P(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** H(Ljava/io/File;)V */
    public static void H(Object arg1) throws Throwable {
        api.io.sentry.android.replay.capture.f.T(arg1);
        return;
    }

    /** I(Lio/sentry/android/replay/capture/f;Ljava/util/List;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.replay.capture.f) arg1).M(arg2);
        return;
    }

    /** J(Lio/sentry/android/replay/capture/f;Ljava/io/File;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.replay.capture.f) arg1).Q(arg2);
        return;
    }

    /** K(Lio/sentry/android/replay/capture/f;)Ljava/util/List; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.capture.f) arg1).y;
        return arg1;
    }

    /** L(Lio/sentry/android/replay/capture/f;)Lio/sentry/O; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.capture.f) arg1).v;
        return arg1;
    }

    /** N(Lio/sentry/android/replay/capture/f;Lio/sentry/V;)V */
    public static void N(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg1 = ((api.io.sentry.android.replay.capture.a) arg1).i();
        ((api.io.sentry.V) arg2).d(arg1);
        return;
    }

    /** P(Lio/sentry/android/replay/capture/f;JLjava/util/Date;Lio/sentry/protocol/r;IIILkotlin/jvm/functions/Function1;)V */
    public static void P(Object arg1, long arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l3 = 0L;
        o0 = arg8;
        o1 = "this$0";
        o2 = arg1;
        api.kotlin.jvm.internal.p.g(o2, o1);
        o1 = "$currentSegmentTimestamp";
        o5 = arg3;
        api.kotlin.jvm.internal.p.g(o5, o1);
        o1 = "$replayId";
        o6 = arg4;
        api.kotlin.jvm.internal.p.g(o6, o1);
        o1 = "$onSegmentCreated";
        api.kotlin.jvm.internal.p.g(o0, o1);
        i16 = 4032;
        i17 = 0;
        o17 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        l3 = arg2;
        i7 = arg5;
        i8 = arg6;
        i9 = arg7;
        o1 = api.io.sentry.android.replay.capture.a.p(o2, l3, o5, o6, i7, i8, i9, o10, o11, i12, o13, o14, o15, i16, o17);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** R(Lio/sentry/android/replay/capture/f;Lkotlin/jvm/functions/Function2;J)V */
    public static void R(Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA3 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$store";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.io.sentry.android.replay.capture.a) arg1).q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA2 = api.java.lang.Long.valueOf(arg3);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o0, oA2);
                case 2:
                    arg2 = ((api.io.sentry.android.replay.capture.f) arg1).w;
                    lA1 = ((api.io.sentry.transport.p) arg2).a();
                    oA3 = ((api.io.sentry.android.replay.capture.f) arg1).u;
                    oA3 = ((api.io.sentry.q2) oA3).getExperimental();
                    oA3 = ((api.io.sentry.z) oA3).a();
                    l0 = ((api.io.sentry.s2) oA3).c();
                    lA1 = lA1 - l0;
                    oA3 = ((api.io.sentry.android.replay.capture.a) arg1).q();
                    if (oA3 == null) { block = 4; continue; }
                case 3:
                    oA3 = ((api.io.sentry.android.replay.h) oA3).x0(lA1);
                    block = 5; continue;
                case 4:
                    iA3 = 0;
                    oA3 = null;
                case 5:
                    ((api.io.sentry.android.replay.capture.a) arg1).D(oA3);
                    oA3 = ((api.io.sentry.android.replay.capture.f) arg1).y;
                    ((api.io.sentry.android.replay.capture.f) arg1).S(oA3, lA1);
                    return;
            }
        }
    }

    /** T(Ljava/io/File;)V */
    public static void T(Object arg1) throws Throwable {
        api.io.sentry.util.e.a(arg1);
        return;
    }

    /** M(Ljava/util/List;)V */
    public static void M(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0, i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.q.K(arg1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.capture.h$c$a.class);
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.io.sentry.android.replay.capture.f) self).v;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    api.io.sentry.android.replay.capture.h$c$a.b(o0, o1, o3, i2, o3);
                    o0 = api.f7.q.K(arg1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.capture.h$c$a.class);
                    l1 = 100L;
                    api.java.lang.Thread.sleep(l1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** O(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void O(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    o0 = ((api.io.sentry.android.replay.capture.f) o10).u;
                    o0 = ((api.io.sentry.q2) o0).getExperimental();
                    o0 = ((api.io.sentry.z) o0).a();
                    l0 = ((api.io.sentry.s2) o0).c();
                    o2 = ((api.io.sentry.android.replay.capture.f) o10).w;
                    l2 = ((api.io.sentry.transport.p) o2).a();
                    o4 = ((api.io.sentry.android.replay.capture.a) self).q();
                    if (o4 == null) { block = 5; continue; }
                case 1:
                    o4 = ((api.io.sentry.android.replay.h) o4).f0();
                    if (o4 == null) { block = 5; continue; }
                case 2:
                    i4 = ((api.java.util.Collection) o4).isEmpty();
                    i5 = 1;
                    i4 = i4 ^ i5;
                    if (i4 != i5) { block = 5; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.replay.capture.a) self).q();
                    api.kotlin.jvm.internal.p.d(o0);
                    o0 = ((api.io.sentry.android.replay.h) o0).f0();
                    o0 = api.f7.q.l0(o0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.i.class);
                    l0 = ((api.io.sentry.android.replay.i) o0).c();
                    o0 = api.io.sentry.j.d(l0);
                case 4:
                    o4 = o0;
                    block = 6; continue;
                case 5:
                    l0 = l2 - l0;
                    o0 = api.io.sentry.j.d(l0);
                    block = 4; continue;
                case 6:
                    o0 = "if (cache?.frames?.isNot\u2026ReplayDuration)\n        }";
                    api.kotlin.jvm.internal.p.f(o4, o0);
                    i6 = ((api.io.sentry.android.replay.capture.a) self).m();
                    l0 = ((api.java.util.Date) o4).getTime();
                    l2 = l2 - l0;
                    o5 = ((api.io.sentry.android.replay.capture.a) self).i();
                    o0 = ((api.io.sentry.android.replay.capture.a) self).t();
                    i7 = ((api.io.sentry.android.replay.s) o0).c();
                    o0 = ((api.io.sentry.android.replay.capture.a) self).t();
                    i8 = ((api.io.sentry.android.replay.s) o0).d();
                    o11 = ((api.io.sentry.android.replay.capture.a) self).u();
                    o12 = ((api.io.sentry.android.replay.capture.f) o10).u;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "BufferCaptureStrategy.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = arg1;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o13 = ((api.java.lang.StringBuilder) o0).$toString();
                    o14 = api.io.sentry.android.replay.capture.b.$allocate();
                    o0 = o14;
                    o1 = self;
                    o9 = arg2;
                    ((api.io.sentry.android.replay.capture.b) o0).$init(o1, l2, o4, o5, i6, i7, i8, o9);
                    api.io.sentry.android.replay.util.g.h(o11, o12, o13, o14);
                    return;
            }
        }
    }

    /** Q(Ljava/io/File;)V */
    public static void Q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Failed to delete replay segment: %s";
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        i1 = ((api.java.io.File) arg1).delete();
                        if (i1 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.io.sentry.android.replay.capture.f) self).u;
                        o1 = ((api.io.sentry.q2) o1).getLogger();
                        o2 = api.io.sentry.h2.ERROR;
                        o3 = ((api.java.io.File) arg1).getAbsolutePath();
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        ((api.io.sentry.ILogger) o1).c(o2, o0, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.android.replay.capture.f) self).u;
                    o2 = ((api.io.sentry.q2) o2).getLogger();
                    o3 = api.io.sentry.h2.ERROR;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) o2).a(o3, o1, o0, arg1);
                case 6:
                    return;
            }
        }
    }

    /** S(Ljava/util/List;J)V */
    public static void S(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.kotlin.jvm.internal.D.$allocate();
                    ((api.kotlin.jvm.internal.D) o0).$init();
                    o1 = api.io.sentry.android.replay.capture.f$e.$allocate();
                    ((api.io.sentry.android.replay.capture.f$e) o1).$init(arg2, self, o0);
                    api.f7.q.I(arg1, o1);
                    iA2 = ((api.kotlin.jvm.internal.D) o0).e;
                    if (iA2 == 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    iA2 = 0;
                    oA2 = null;
                case 2:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 6; continue; }
                case 3:
                    oA3 = ((api.java.util.Iterator) arg1).next();
                    i0 = iA2 + 1;
                    if (iA2 >= 0) { block = 5; continue; }
                case 4:
                    api.f7.q.w();
                case 5:
                    oA3 = bridge.Runtime.cast(oA3, api.io.sentry.android.replay.capture.h$c$a.class);
                    ((api.io.sentry.android.replay.capture.h$c$a) oA3).d(iA2);
                    iA2 = i0;
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.android.replay.capture.f$d.$allocate();
        ((api.io.sentry.android.replay.capture.f$d) o0).$init(self);
        o1 = "pause";
        ((api.io.sentry.android.replay.capture.f) self).O(o1, o0);
        ((api.io.sentry.android.replay.capture.a) self).$parent$a();
        return;
    }

    /** f(Landroid/view/MotionEvent;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o8 = null, o10 = null;
        int i8 = 0, i9 = 0, i10 = 0;
        long l0 = 0L, l2 = 0L, l6 = 0L;
        o0 = "event";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.io.sentry.android.replay.capture.a) self).$parent$f(arg1);
        arg1 = ((api.io.sentry.android.replay.capture.f) self).w;
        l0 = ((api.io.sentry.transport.p) arg1).a();
        arg1 = ((api.io.sentry.android.replay.capture.f) self).u;
        arg1 = ((api.io.sentry.q2) arg1).getExperimental();
        arg1 = ((api.io.sentry.z) arg1).a();
        l2 = ((api.io.sentry.s2) arg1).c();
        l6 = l0 - l2;
        o4 = api.io.sentry.android.replay.capture.h.a;
        o5 = ((api.io.sentry.android.replay.capture.a) self).r();
        i9 = 4;
        i10 = 0;
        o10 = null;
        i8 = 0;
        o8 = null;
        api.io.sentry.android.replay.capture.h$a.g(o4, o5, l6, o8, i9, o10);
        return;
    }

    /** g(Lio/sentry/android/replay/s;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "recorderConfig";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.io.sentry.android.replay.capture.f$c.$allocate();
        ((api.io.sentry.android.replay.capture.f$c) o0).$init(self);
        o1 = "configuration_changed";
        ((api.io.sentry.android.replay.capture.f) self).O(o1, o0);
        ((api.io.sentry.android.replay.capture.a) self).$parent$g(arg1);
        return;
    }

    /** j()Lio/sentry/android/replay/capture/h; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i2 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.capture.a) self).z();
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.capture.f) self).u;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.DEBUG;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Not converting to session mode, because the process is about to terminate";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    return self;
                case 2:
                    o0 = api.io.sentry.android.replay.capture.m.$allocate();
                    o5 = ((api.io.sentry.android.replay.capture.f) self).u;
                    o6 = ((api.io.sentry.android.replay.capture.f) self).v;
                    o7 = ((api.io.sentry.android.replay.capture.f) self).w;
                    o8 = ((api.io.sentry.android.replay.capture.a) self).u();
                    i10 = 16;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o4 = o0;
                    ((api.io.sentry.android.replay.capture.m) o4).$init(o5, o6, o7, o8, o9, i10, o11);
                    o1 = ((api.io.sentry.android.replay.capture.a) self).t();
                    i2 = ((api.io.sentry.android.replay.capture.a) self).m();
                    o3 = ((api.io.sentry.android.replay.capture.a) self).i();
                    o4 = api.io.sentry.r2$b.BUFFER;
                    ((api.io.sentry.android.replay.capture.m) o0).h(o1, i2, o3, o4);
                    return o0;
            }
        }
    }

    /** n(ZLkotlin/jvm/functions/Function1;)V */
    public static void n(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onSegmentSent";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.io.sentry.android.replay.capture.f) self).x;
                    o1 = ((api.io.sentry.android.replay.capture.f) self).u;
                    o1 = ((api.io.sentry.q2) o1).getExperimental();
                    o1 = ((api.io.sentry.z) o1).a();
                    o1 = ((api.io.sentry.s2) o1).g();
                    i0 = api.io.sentry.android.replay.util.m.a(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.io.sentry.android.replay.capture.f) self).u;
                    oA1 = ((api.io.sentry.q2) oA1).getLogger();
                    arg2 = api.io.sentry.h2.INFO;
                    o0 = "Replay wasn\'t sampled by onErrorSampleRate, not capturing for event";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) oA1).c(arg2, o0, o1);
                    return;
                case 2:
                    o0 = ((api.io.sentry.android.replay.capture.f) self).v;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o2 = api.io.sentry.android.replay.capture.d.$allocate();
                    ((api.io.sentry.android.replay.capture.d) o2).$init(self);
                    ((api.io.sentry.O) o0).s(o2);
                case 4:
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    oA1 = ((api.io.sentry.android.replay.capture.a) self).z();
                    iA2 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) oA1).set(iA2);
                    oA1 = ((api.io.sentry.android.replay.capture.f) self).u;
                    oA1 = ((api.io.sentry.q2) oA1).getLogger();
                    arg2 = api.io.sentry.h2.DEBUG;
                    o0 = "Not capturing replay for crashed event, will be captured on next launch";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) oA1).c(arg2, o0, o1);
                    return;
                case 6:
                    oA1 = api.io.sentry.android.replay.capture.f$b.$allocate();
                    ((api.io.sentry.android.replay.capture.f$b) oA1).$init(self, arg2);
                    arg2 = "capture_replay";
                    ((api.io.sentry.android.replay.capture.f) self).O(arg2, oA1);
                    return;
            }
        }
    }

    /** o(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null;
        long l0 = 0L;
        arg1 = "store";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = ((api.io.sentry.android.replay.capture.f) self).w;
        l0 = ((api.io.sentry.transport.p) arg1).a();
        arg1 = ((api.io.sentry.android.replay.capture.a) self).u();
        o2 = ((api.io.sentry.android.replay.capture.f) self).u;
        o3 = api.io.sentry.android.replay.capture.e.$allocate();
        ((api.io.sentry.android.replay.capture.e) o3).$init(self, arg2, l0);
        arg2 = "BufferCaptureStrategy.add_frame";
        api.io.sentry.android.replay.util.g.h(arg1, o2, arg2, o3);
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.capture.a) self).q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.h) o0).p0();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.io.sentry.android.replay.capture.a) self).u();
                    o2 = ((api.io.sentry.android.replay.capture.f) self).u;
                    o3 = api.io.sentry.android.replay.capture.c.$allocate();
                    ((api.io.sentry.android.replay.capture.c) o3).$init(o0);
                    o0 = "BufferCaptureStrategy.stop";
                    api.io.sentry.android.replay.util.g.h(o1, o2, o0, o3);
                    ((api.io.sentry.android.replay.capture.a) self).$parent$stop();
                    return;
            }
        }
    }
}
