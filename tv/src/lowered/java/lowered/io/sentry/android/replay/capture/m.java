package lowered.io.sentry.android.replay.capture;

/** io.sentry.android.replay.capture.m */
public final class m {
    /** Lio/sentry/android/replay/capture/m$a; */
    public static Object x;
    /** Lio/sentry/q2; */
    public Object u;
    /** Lio/sentry/O; */
    public Object v;
    /** Lio/sentry/transport/p; */
    public Object w;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.io.sentry.android.replay.capture.m$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.capture.m$a) o0).$init(o1);
        api.io.sentry.android.replay.capture.m.x = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "options";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "dateProvider";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.io.sentry.android.replay.capture.a) self).$init(arg1, arg2, arg3, arg4, arg5);
        ((api.io.sentry.android.replay.capture.m) self).u = arg1;
        ((api.io.sentry.android.replay.capture.m) self).v = arg2;
        ((api.io.sentry.android.replay.capture.m) self).w = arg3;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA4 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 8;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o5 = o0;
                    block = 3; continue;
                case 2:
                    o5 = arg4;
                case 3:
                    iA4 = arg6 & 16;
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    o6 = o0;
                    block = 6; continue;
                case 5:
                    o6 = arg5;
                case 6:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    ((api.io.sentry.android.replay.capture.m) o1).$init(o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** E(Lio/sentry/V;)V */
    public static void E(Object arg1) throws Throwable {
        api.io.sentry.android.replay.capture.m.N(arg1);
        return;
    }

    /** F(Lio/sentry/android/replay/capture/m;Lkotlin/jvm/functions/Function2;JII)V */
    public static void F(Object arg1, Object arg2, long arg3, int arg4, int arg5) throws Throwable {
        api.io.sentry.android.replay.capture.m.L(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** G(Lio/sentry/android/replay/capture/m;Lio/sentry/V;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.android.replay.capture.m.M(arg1, arg2);
        return;
    }

    /** H(Lio/sentry/android/replay/capture/m;JLjava/util/Date;Lio/sentry/protocol/r;IIILkotlin/jvm/functions/Function1;)V */
    public static void H(Object arg1, long arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        api.io.sentry.android.replay.capture.m.K(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** I(Lio/sentry/android/replay/capture/m;)Lio/sentry/O; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.capture.m) arg1).v;
        return arg1;
    }

    /** J(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void J(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o11 = null, o12 = null;
        int i8 = 0, i9 = 0, i10 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.capture.m) self).w;
                    l0 = ((api.io.sentry.transport.p) o0).a();
                    o6 = ((api.io.sentry.android.replay.capture.a) self).y();
                    if (o6 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i8 = ((api.io.sentry.android.replay.capture.a) self).m();
                    l2 = ((api.java.util.Date) o6).getTime();
                    l4 = l0 - l2;
                    o7 = ((api.io.sentry.android.replay.capture.a) self).i();
                    o0 = ((api.io.sentry.android.replay.capture.a) self).t();
                    i9 = ((api.io.sentry.android.replay.s) o0).c();
                    o0 = ((api.io.sentry.android.replay.capture.a) self).t();
                    i10 = ((api.io.sentry.android.replay.s) o0).d();
                    o0 = ((api.io.sentry.android.replay.capture.a) self).u();
                    o1 = ((api.io.sentry.android.replay.capture.m) self).u;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "SessionCaptureStrategy.";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o12 = api.io.sentry.android.replay.capture.i.$allocate();
                    o2 = o12;
                    o3 = self;
                    o11 = arg2;
                    ((api.io.sentry.android.replay.capture.i) o2).$init(o3, l4, o6, o7, i8, i9, i10, o11);
                    api.io.sentry.android.replay.util.g.h(o0, o1, arg1, o12);
                    return;
            }
        }
    }

    /** K(Lio/sentry/android/replay/capture/m;JLjava/util/Date;Lio/sentry/protocol/r;IIILkotlin/jvm/functions/Function1;)V */
    public static void K(Object arg1, long arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l3 = 0L;
        o0 = arg8;
        o1 = "this$0";
        o2 = arg1;
        api.kotlin.jvm.internal.p.f(o2, o1);
        o1 = "$currentSegmentTimestamp";
        o5 = arg3;
        api.kotlin.jvm.internal.p.f(o5, o1);
        o1 = "$replayId";
        o6 = arg4;
        api.kotlin.jvm.internal.p.f(o6, o1);
        o1 = "$onSegmentCreated";
        api.kotlin.jvm.internal.p.f(o0, o1);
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

    /** L(Lio/sentry/android/replay/capture/m;Lkotlin/jvm/functions/Function2;JII)V */
    public static void L(Object arg1, Object arg2, long arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o19 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i18 = 0, i19 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l4 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o15 = arg1;
                    o0 = arg2;
                    o1 = "this$0";
                    api.kotlin.jvm.internal.p.f(o15, o1);
                    o1 = "$store";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = ((api.io.sentry.android.replay.capture.a) arg1).q();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = api.java.lang.Long.valueOf(arg3);
                    ((api.kotlin.jvm.functions.Function2) o0).invoke(o1, o2);
                case 2:
                    o3 = ((api.io.sentry.android.replay.capture.a) arg1).y();
                    i14 = 0;
                    o14 = null;
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.replay.capture.m) o15).u;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.DEBUG;
                    o2 = "Segment timestamp is not set, not recording frame";
                    o3 = new api.java.lang.Object[i14];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                    return;
                case 4:
                    o0 = ((api.io.sentry.android.replay.capture.a) arg1).z();
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.io.sentry.android.replay.capture.m) o15).u;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.DEBUG;
                    o2 = "Not capturing segment, because the app is terminating, will be captured on next launch";
                    o3 = new api.java.lang.Object[i14];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                    return;
                case 6:
                    o0 = ((api.io.sentry.android.replay.capture.m) o15).w;
                    l16 = ((api.io.sentry.transport.p) o0).a();
                    l0 = ((api.java.util.Date) o3).getTime();
                    l0 = l16 - l0;
                    o2 = ((api.io.sentry.android.replay.capture.m) o15).u;
                    o2 = ((api.io.sentry.q2) o2).getExperimental();
                    o2 = ((api.io.sentry.z) o2).a();
                    l4 = ((api.io.sentry.s2) o2).k();
                    i0 = Long.compare(l0, l4);
                    if (i0 < 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.io.sentry.android.replay.capture.m) o15).u;
                    o0 = ((api.io.sentry.q2) o0).getExperimental();
                    o0 = ((api.io.sentry.z) o0).a();
                    l1 = ((api.io.sentry.s2) o0).k();
                    o4 = ((api.io.sentry.android.replay.capture.a) arg1).i();
                    i5 = ((api.io.sentry.android.replay.capture.a) arg1).m();
                    i18 = 4032;
                    i19 = 0;
                    o19 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o0 = arg1;
                    i6 = arg4;
                    i7 = arg5;
                    i14 = i18;
                    o15 = o19;
                    o0 = api.io.sentry.android.replay.capture.a.p(o0, l1, o3, o4, i5, i6, i7, o8, o9, i10, o11, o12, o13, i14, o15);
                    i1 = (o0 instanceof api.io.sentry.android.replay.capture.h$c$a ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.capture.h$c$a.class);
                    o1 = arg1;
                    o2 = ((api.io.sentry.android.replay.capture.m) o1).v;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.io.sentry.android.replay.capture.h$c$a.b(o0, o2, o4, i3, o4);
                    i2 = ((api.io.sentry.android.replay.capture.a) arg1).m();
                    i2 = i2 + 1;
                    ((api.io.sentry.android.replay.capture.a) o1).l(i2);
                    o0 = ((api.io.sentry.android.replay.capture.h$c$a) o0).c();
                    o0 = ((api.io.sentry.r2) o0).g0();
                    ((api.io.sentry.android.replay.capture.a) o1).k(o0);
                    block = 11; continue;
                case 9:
                    o1 = arg1;
                    block = 11; continue;
                case 10:
                    o1 = o15;
                case 11:
                    o0 = ((api.io.sentry.android.replay.capture.a) arg1).v();
                    l2 = ((api.java.util.concurrent.atomic.AtomicLong) o0).get();
                    l16 = l16 - l2;
                    o0 = ((api.io.sentry.android.replay.capture.m) o1).u;
                    o0 = ((api.io.sentry.q2) o0).getExperimental();
                    o0 = ((api.io.sentry.z) o0).a();
                    l2 = ((api.io.sentry.s2) o0).i();
                    i0 = Long.compare(l16, l2);
                    if (i0 < 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.io.sentry.android.replay.capture.m) o1).u;
                    o0 = ((api.io.sentry.q2) o0).getReplayController();
                    ((api.io.sentry.Z0) o0).stop();
                    o0 = ((api.io.sentry.android.replay.capture.m) o1).u;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.INFO;
                    o2 = "Session replay deadline exceeded (1h), stopping recording";
                    i3 = 0;
                    o3 = null;
                    o3 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                case 13:
                    return;
            }
        }
    }

    /** M(Lio/sentry/android/replay/capture/m;Lio/sentry/V;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.io.sentry.android.replay.capture.a) arg1).i();
                    ((api.io.sentry.V) arg2).d(o0);
                    arg2 = ((api.io.sentry.V) arg2).v();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i1 = 46;
                    i2 = 2;
                    o0 = api.V7.o.T0(arg2, i1, o0, i2, o0);
                case 2:
                    ((api.io.sentry.android.replay.capture.a) arg1).D(o0);
                    return;
            }
        }
    }

    /** N(Lio/sentry/V;)V */
    public static void N(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "it";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.io.sentry.protocol.r.i;
        ((api.io.sentry.V) arg1).d(o0);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.android.replay.capture.m$c.$allocate();
        ((api.io.sentry.android.replay.capture.m$c) o0).$init(self);
        o1 = "pause";
        ((api.io.sentry.android.replay.capture.m) self).J(o1, o0);
        ((api.io.sentry.android.replay.capture.a) self).$parent$a();
        return;
    }

    /** g(Lio/sentry/android/replay/s;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "recorderConfig";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.io.sentry.android.replay.capture.m$b.$allocate();
        ((api.io.sentry.android.replay.capture.m$b) o0).$init(self);
        o1 = "onConfigurationChanged";
        ((api.io.sentry.android.replay.capture.m) self).J(o1, o0);
        ((api.io.sentry.android.replay.capture.a) self).$parent$g(arg1);
        return;
    }

    /** h(Lio/sentry/android/replay/s;ILio/sentry/protocol/r;Lio/sentry/r2$b;)V */
    public static void h(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recorderConfig";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "replayId";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    ((api.io.sentry.android.replay.capture.a) self).$parent$h(arg1, arg2, arg3, arg4);
                    arg1 = ((api.io.sentry.android.replay.capture.m) self).v;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    oA2 = api.io.sentry.android.replay.capture.j.$allocate();
                    ((api.io.sentry.android.replay.capture.j) oA2).$init(self);
                    ((api.io.sentry.O) arg1).s(oA2);
                case 2:
                    return;
            }
        }
    }

    /** j()Lio/sentry/android/replay/capture/h; */
    public static Object j(Object self) throws Throwable {
        return self;
    }

    /** n(ZLkotlin/jvm/functions/Function1;)V */
    public static void n(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = "onSegmentSent";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = ((api.io.sentry.android.replay.capture.m) self).u;
        arg2 = ((api.io.sentry.q2) arg2).getLogger();
        o0 = api.io.sentry.h2.DEBUG;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Object[i1];
        o2 = "Replay is already running in \'session\' mode, not capturing for event";
        ((api.io.sentry.ILogger) arg2).c(o0, o2, o1);
        arg2 = ((api.io.sentry.android.replay.capture.a) self).z();
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg2).set(arg1);
        return;
    }

    /** o(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, o8 = null;
        int i5 = 0, i6 = 0;
        long l3 = 0L;
        arg1 = "store";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = ((api.io.sentry.android.replay.capture.m) self).w;
        l3 = ((api.io.sentry.transport.p) arg1).a();
        arg1 = ((api.io.sentry.android.replay.capture.a) self).t();
        i5 = ((api.io.sentry.android.replay.s) arg1).c();
        arg1 = ((api.io.sentry.android.replay.capture.a) self).t();
        i6 = ((api.io.sentry.android.replay.s) arg1).d();
        arg1 = ((api.io.sentry.android.replay.capture.a) self).u();
        o7 = ((api.io.sentry.android.replay.capture.m) self).u;
        o8 = api.io.sentry.android.replay.capture.l.$allocate();
        o0 = o8;
        o1 = self;
        o2 = arg2;
        ((api.io.sentry.android.replay.capture.l) o0).$init(o1, o2, l3, i5, i6);
        arg2 = "SessionCaptureStrategy.add_frame";
        api.io.sentry.android.replay.util.g.h(arg1, o7, arg2, o8);
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.capture.a) self).q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.h) o0).o0();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = api.io.sentry.android.replay.capture.m$d.$allocate();
                    ((api.io.sentry.android.replay.capture.m$d) o1).$init(self, o0);
                    o0 = "stop";
                    ((api.io.sentry.android.replay.capture.m) self).J(o0, o1);
                    o0 = ((api.io.sentry.android.replay.capture.m) self).v;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.io.sentry.android.replay.capture.k.$allocate();
                    ((api.io.sentry.android.replay.capture.k) o1).$init();
                    ((api.io.sentry.O) o0).s(o1);
                case 5:
                    ((api.io.sentry.android.replay.capture.a) self).$parent$stop();
                    return;
            }
        }
    }
}
