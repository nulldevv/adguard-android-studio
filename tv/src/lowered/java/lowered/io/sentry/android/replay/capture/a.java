package lowered.io.sentry.android.replay.capture;

/** io.sentry.android.replay.capture.a */
public final class a {
    /** Lio/sentry/android/replay/capture/a$a; */
    public static Object s;
    /** [LI6/k; */
    public static Object[] t;
    /** Lio/sentry/q2; */
    public Object b;
    /** Lio/sentry/O; */
    public Object c;
    /** Lio/sentry/transport/p; */
    public Object d;
    /** Lkotlin/jvm/functions/Function2; */
    public Object e;
    /** Lm6/g; */
    public Object f;
    /** Lio/sentry/android/replay/gestures/b; */
    public Object g;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object h;
    /** Lio/sentry/android/replay/h; */
    public Object i;
    /** LE6/d; */
    public Object j;
    /** LE6/d; */
    public Object k;
    /** Ljava/util/concurrent/atomic/AtomicLong; */
    public Object l;
    /** LE6/d; */
    public Object m;
    /** LE6/d; */
    public Object n;
    /** LE6/d; */
    public Object o;
    /** LE6/d; */
    public Object p;
    /** Ljava/util/LinkedList; */
    public Object q;
    /** Lm6/g; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0, i7 = 0;
        o0 = api.kotlin.jvm.internal.v.$allocate();
        o1 = api.io.sentry.android.replay.capture.a.class;
        o2 = "recorderConfig";
        o3 = "getRecorderConfig()Lio/sentry/android/replay/ScreenshotRecorderConfig;";
        i4 = 0;
        o4 = null;
        ((api.kotlin.jvm.internal.v) o0).$init(o1, o2, o3, i4);
        o0 = api.kotlin.jvm.internal.G.f(o0);
        o2 = api.kotlin.jvm.internal.v.$allocate();
        o3 = "segmentTimestamp";
        o5 = "getSegmentTimestamp()Ljava/util/Date;";
        ((api.kotlin.jvm.internal.v) o2).$init(o1, o3, o5, i4);
        o2 = api.kotlin.jvm.internal.G.f(o2);
        o3 = api.kotlin.jvm.internal.v.$allocate();
        o5 = "screenAtStart";
        o6 = "getScreenAtStart()Ljava/lang/String;";
        ((api.kotlin.jvm.internal.v) o3).$init(o1, o5, o6, i4);
        o3 = api.kotlin.jvm.internal.G.f(o3);
        o5 = api.kotlin.jvm.internal.v.$allocate();
        o6 = "currentReplayId";
        o7 = "getCurrentReplayId()Lio/sentry/protocol/SentryId;";
        ((api.kotlin.jvm.internal.v) o5).$init(o1, o6, o7, i4);
        o5 = api.kotlin.jvm.internal.G.f(o5);
        o6 = api.kotlin.jvm.internal.v.$allocate();
        o7 = "currentSegment";
        o8 = "getCurrentSegment()I";
        ((api.kotlin.jvm.internal.v) o6).$init(o1, o7, o8, i4);
        o6 = api.kotlin.jvm.internal.G.f(o6);
        o7 = api.kotlin.jvm.internal.v.$allocate();
        o8 = "replayType";
        o9 = "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;";
        ((api.kotlin.jvm.internal.v) o7).$init(o1, o8, o9, i4);
        o1 = api.kotlin.jvm.internal.G.f(o7);
        i7 = 6;
        o7 = new api.I6.k[i7];
        ((Object[]) o7)[i4] = o0;
        i0 = 1;
        ((Object[]) o7)[i0] = o2;
        i0 = 2;
        ((Object[]) o7)[i0] = o3;
        i0 = 3;
        ((Object[]) o7)[i0] = o5;
        i0 = 4;
        ((Object[]) o7)[i0] = o6;
        i0 = 5;
        ((Object[]) o7)[i0] = o1;
        api.io.sentry.android.replay.capture.a.t = o7;
        o0 = api.io.sentry.android.replay.capture.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.capture.a$a) o0).$init(o1);
        api.io.sentry.android.replay.capture.a.s = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0;
        o1 = "options";
        api.kotlin.jvm.internal.p.f(arg1, o1);
        o1 = "dateProvider";
        api.kotlin.jvm.internal.p.f(arg3, o1);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.capture.a) self).b = arg1;
        ((api.io.sentry.android.replay.capture.a) self).c = arg2;
        ((api.io.sentry.android.replay.capture.a) self).d = arg3;
        ((api.io.sentry.android.replay.capture.a) self).e = arg5;
        o1 = api.io.sentry.android.replay.capture.a$e.e;
        o1 = api.m6.h.a(o1);
        ((api.io.sentry.android.replay.capture.a) self).f = o1;
        o1 = api.io.sentry.android.replay.gestures.b.$allocate();
        ((api.io.sentry.android.replay.gestures.b) o1).$init(arg3);
        ((api.io.sentry.android.replay.capture.a) self).g = o1;
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
        ((api.io.sentry.android.replay.capture.a) self).h = o0;
        o0 = api.io.sentry.android.replay.capture.a$g.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "";
        ((api.io.sentry.android.replay.capture.a$g) o0).$init(o1, self, o2, self);
        ((api.io.sentry.android.replay.capture.a) self).j = o0;
        o0 = api.io.sentry.android.replay.capture.a$k.$allocate();
        o2 = "segment.timestamp";
        ((api.io.sentry.android.replay.capture.a$k) o0).$init(o1, self, o2, self);
        ((api.io.sentry.android.replay.capture.a) self).k = o0;
        o0 = api.java.util.concurrent.atomic.AtomicLong.$allocate();
        ((api.java.util.concurrent.atomic.AtomicLong) o0).$init();
        ((api.io.sentry.android.replay.capture.a) self).l = o0;
        o6 = api.io.sentry.android.replay.capture.a$l.$allocate();
        o5 = "replay.screen-at-start";
        o0 = o6;
        o2 = self;
        o3 = o5;
        o4 = self;
        ((api.io.sentry.android.replay.capture.a$l) o0).$init(o1, o2, o3, o4, o5);
        ((api.io.sentry.android.replay.capture.a) self).m = o6;
        o1 = api.io.sentry.protocol.r.i;
        o6 = api.io.sentry.android.replay.capture.a$h.$allocate();
        o5 = "replay.id";
        o0 = o6;
        o3 = o5;
        ((api.io.sentry.android.replay.capture.a$h) o0).$init(o1, o2, o3, o4, o5);
        ((api.io.sentry.android.replay.capture.a) self).n = o6;
        i0 = -1;
        o1 = api.java.lang.Integer.valueOf(i0);
        o6 = api.io.sentry.android.replay.capture.a$i.$allocate();
        o5 = "segment.id";
        o0 = o6;
        o3 = o5;
        ((api.io.sentry.android.replay.capture.a$i) o0).$init(o1, o2, o3, o4, o5);
        ((api.io.sentry.android.replay.capture.a) self).o = o6;
        o6 = api.io.sentry.android.replay.capture.a$j.$allocate();
        i1 = 0;
        o1 = null;
        o5 = "replay.type";
        o0 = o6;
        o3 = o5;
        ((api.io.sentry.android.replay.capture.a$j) o0).$init(o1, o2, o3, o4, o5);
        ((api.io.sentry.android.replay.capture.a) self).p = o6;
        o0 = api.io.sentry.android.replay.util.l.$allocate();
        o1 = ((api.io.sentry.android.replay.capture.a) self).s();
        o2 = api.io.sentry.android.replay.capture.a$d.$allocate();
        ((api.io.sentry.android.replay.capture.a$d) o2).$init(self);
        o3 = "replay.recording";
        ((api.io.sentry.android.replay.util.l) o0).$init(o3, arg1, o1, o2);
        ((api.io.sentry.android.replay.capture.a) self).q = o0;
        o0 = api.io.sentry.android.replay.capture.a$f.$allocate();
        ((api.io.sentry.android.replay.capture.a$f) o0).$init(arg4);
        o0 = api.m6.h.a(o0);
        ((api.io.sentry.android.replay.capture.a) self).r = o0;
        return;
    }

    /** b(Lio/sentry/android/replay/capture/a;)Lio/sentry/q2; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.capture.a) arg1).b;
        return arg1;
    }

    /** d(Lio/sentry/android/replay/capture/a;)Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.capture.a) arg1).s();
        return arg1;
    }

    /** p(Lio/sentry/android/replay/capture/a;JLjava/util/Date;Lio/sentry/protocol/r;IIILio/sentry/r2$b;Lio/sentry/android/replay/h;ILjava/lang/String;Ljava/util/List;Ljava/util/LinkedList;ILjava/lang/Object;)Lio/sentry/android/replay/capture/h$c; */
    public static Object p(Object arg1, long arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8, Object arg9, int arg10, Object arg11, Object arg12, Object arg13, int arg14, Object arg15) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg14;
                    if (arg15 != null) { block = 20; continue; }
                case 1:
                    i2 = i1 & 64;
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.io.sentry.android.replay.capture.a) arg1).w();
                    o8 = o2;
                    block = 4; continue;
                case 3:
                    o8 = arg8;
                case 4:
                    i2 = i1 & 128;
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.io.sentry.android.replay.capture.a) o0).i;
                    o9 = o2;
                    block = 7; continue;
                case 6:
                    o9 = arg9;
                case 7:
                    i2 = i1 & 256;
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.io.sentry.android.replay.capture.a) arg1).t();
                    i2 = ((api.io.sentry.android.replay.s) o2).b();
                    i10 = i2;
                    block = 10; continue;
                case 9:
                    i10 = arg10;
                case 10:
                    i2 = i1 & 512;
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.io.sentry.android.replay.capture.a) arg1).x();
                    o11 = o2;
                    block = 13; continue;
                case 12:
                    o11 = arg11;
                case 13:
                    i2 = i1 & 1024;
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    i2 = 0;
                    o2 = null;
                    o12 = o2;
                    block = 16; continue;
                case 15:
                    o12 = arg12;
                case 16:
                    i1 = i1 & 2048;
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o1 = ((api.io.sentry.android.replay.capture.a) o0).q;
                    o13 = o1;
                    block = 19; continue;
                case 18:
                    o13 = arg13;
                case 19:
                    o0 = arg1;
                    l1 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    i5 = arg5;
                    i6 = arg6;
                    i7 = arg7;
                    o0 = ((api.io.sentry.android.replay.capture.a) o0).e(l1, o3, o4, i5, i6, i7, o8, o9, i10, o11, o12, o13);
                    return o0;
                case 20:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = "Super calls with default arguments not supported in this target, function: createSegmentInternal";
                    ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** A(Lio/sentry/protocol/r;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.io.sentry.android.replay.capture.a) self).n;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 3;
        o1 = ((Object[]) o1)[i2];
        ((api.E6.d) o0).b(self, o1, arg1);
        return;
    }

    /** B(Lio/sentry/android/replay/s;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.io.sentry.android.replay.capture.a) self).j;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        ((api.E6.d) o0).b(self, o1, arg1);
        return;
    }

    /** C(Lio/sentry/r2$b;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.io.sentry.android.replay.capture.a) self).p;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 5;
        o1 = ((Object[]) o1)[i2];
        ((api.E6.d) o0).b(self, o1, arg1);
        return;
    }

    /** D(Ljava/lang/String;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.a) self).m;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 2;
        o1 = ((Object[]) o1)[i2];
        ((api.E6.d) o0).b(self, o1, arg1);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.j.c();
        ((api.io.sentry.android.replay.capture.a) self).k(o0);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.android.replay.capture.a) self).u();
        o1 = ((api.io.sentry.android.replay.capture.a) self).b;
        api.io.sentry.android.replay.util.g.d(o0, o1);
        return;
    }

    /** e(JLjava/util/Date;Lio/sentry/protocol/r;IIILio/sentry/r2$b;Lio/sentry/android/replay/h;ILjava/lang/String;Ljava/util/List;Ljava/util/LinkedList;)Lio/sentry/android/replay/capture/h$c; */
    public static Object e(Object self, long arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7, Object arg8, int arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o12 = null, o13 = null, o15 = null, o16 = null, o17 = null;
        int i9 = 0, i10 = 0, i11 = 0, i14 = 0;
        long l5 = 0L;
        o0 = self;
        o1 = "currentSegmentTimestamp";
        o7 = arg2;
        api.kotlin.jvm.internal.p.f(o7, o1);
        o1 = "replayId";
        o8 = arg3;
        api.kotlin.jvm.internal.p.f(o8, o1);
        o1 = "replayType";
        o12 = arg7;
        api.kotlin.jvm.internal.p.f(o12, o1);
        o1 = "events";
        o15 = arg12;
        api.kotlin.jvm.internal.p.f(o15, o1);
        o2 = api.io.sentry.android.replay.capture.h.a;
        o3 = ((api.io.sentry.android.replay.capture.a) o0).c;
        o4 = ((api.io.sentry.android.replay.capture.a) o0).b;
        l5 = arg1;
        i9 = arg4;
        i10 = arg5;
        i11 = arg6;
        o13 = arg8;
        i14 = arg9;
        o15 = arg10;
        o16 = arg11;
        o17 = arg12;
        o1 = ((api.io.sentry.android.replay.capture.h$a) o2).c(o3, o4, l5, o7, o8, i9, i10, i11, o12, o13, i14, o15, o16, o17);
        return o1;
    }

    /** f(Landroid/view/MotionEvent;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.io.sentry.android.replay.capture.a) self).g;
                    o1 = ((api.io.sentry.android.replay.capture.a) self).t();
                    arg1 = ((api.io.sentry.android.replay.gestures.b) o0).a(arg1, o1);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = api.io.sentry.android.replay.capture.h.a;
                    o0 = ((api.io.sentry.android.replay.capture.h$a) o0).e();
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = ((api.io.sentry.android.replay.capture.a) self).q;
                        api.n6.q.C(o1, arg1);
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
                case 5:
                    return;
            }
        }
    }

    /** g(Lio/sentry/android/replay/s;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "recorderConfig";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.io.sentry.android.replay.capture.a) self).B(arg1);
        return;
    }

    /** h(Lio/sentry/android/replay/s;ILio/sentry/protocol/r;Lio/sentry/r2$b;)V */
    public static void h(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        long lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recorderConfig";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "replayId";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = ((api.io.sentry.android.replay.capture.a) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.kotlin.jvm.functions.Function2) o0).invoke(arg3, arg1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.h.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.io.sentry.android.replay.h.$allocate();
                    o1 = ((api.io.sentry.android.replay.capture.a) self).b;
                    ((api.io.sentry.android.replay.h) o0).$init(o1, arg3, arg1);
                case 3:
                    ((api.io.sentry.android.replay.capture.a) self).i = o0;
                    ((api.io.sentry.android.replay.capture.a) self).A(arg3);
                    ((api.io.sentry.android.replay.capture.a) self).l(arg2);
                    if (arg4 != null) { block = 7; continue; }
                case 4:
                    arg2 = (self instanceof api.io.sentry.android.replay.capture.m ? 1 : 0);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.io.sentry.r2$b.SESSION;
                    block = 7; continue;
                case 6:
                    arg4 = api.io.sentry.r2$b.BUFFER;
                case 7:
                    ((api.io.sentry.android.replay.capture.a) self).C(arg4);
                    ((api.io.sentry.android.replay.capture.a) self).B(arg1);
                    arg1 = api.io.sentry.j.c();
                    ((api.io.sentry.android.replay.capture.a) self).k(arg1);
                    arg1 = ((api.io.sentry.android.replay.capture.a) self).l;
                    oA2 = ((api.io.sentry.android.replay.capture.a) self).d;
                    lA2 = ((api.io.sentry.transport.p) oA2).a();
                    ((api.java.util.concurrent.atomic.AtomicLong) arg1).set(lA2);
                    return;
            }
        }
    }

    /** i()Lio/sentry/protocol/r; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.a) self).n;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 3;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.r.class);
        return o0;
    }

    /** k(Ljava/util/Date;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.a) self).k;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        ((api.E6.d) o0).b(self, o1, arg1);
        return;
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.a) self).o;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 4;
        o1 = ((Object[]) o1)[i2];
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E6.d) o0).b(self, o1, oA1);
        return;
    }

    /** m()I */
    public static int m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.a) self).o;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 4;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        i0 = ((api.java.lang.Number) o0).intValue();
        return i0;
    }

    /** q()Lio/sentry/android/replay/h; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.capture.a) self).i;
        return o0;
    }

    /** r()Ljava/util/LinkedList; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.capture.a) self).q;
        return o0;
    }

    /** s()Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.android.replay.capture.a) self).f;
        o0 = ((api.m6.g) o0).getValue();
        o1 = "<get-persistingExecutor>(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledExecutorService.class);
        return o0;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.capture.a) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.replay.h) o0).close();
                case 2:
                    i0 = -1;
                    ((api.io.sentry.android.replay.capture.a) self).l(i0);
                    o0 = ((api.io.sentry.android.replay.capture.a) self).l;
                    l1 = 0L;
                    ((api.java.util.concurrent.atomic.AtomicLong) o0).set(l1);
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.replay.capture.a) self).k(o0);
                    o0 = api.io.sentry.protocol.r.i;
                    o1 = "EMPTY_ID";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    ((api.io.sentry.android.replay.capture.a) self).A(o0);
                    return;
            }
        }
    }

    /** t()Lio/sentry/android/replay/s; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.a) self).j;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.s.class);
        return o0;
    }

    /** u()Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.android.replay.capture.a) self).r;
        o0 = ((api.m6.g) o0).getValue();
        o1 = "<get-replayExecutor>(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledExecutorService.class);
        return o0;
    }

    /** v()Ljava/util/concurrent/atomic/AtomicLong; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.capture.a) self).l;
        return o0;
    }

    /** w()Lio/sentry/r2$b; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.a) self).p;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 5;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.r2$b.class);
        return o0;
    }

    /** x()Ljava/lang/String; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.a) self).m;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 2;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** y()Ljava/util/Date; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.a) self).k;
        o1 = api.io.sentry.android.replay.capture.a.t;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Date.class);
        return o0;
    }

    /** z()Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.capture.a) self).h;
        return o0;
    }
}
