package lowered.io.sentry.android.replay.capture;

/** io.sentry.android.replay.capture.h$a */
public final class h$a {
    /** Lio/sentry/android/replay/capture/h$a; */
    public static Object a;
    /** Ljava/lang/Object; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.capture.h$a.$allocate();
        ((api.io.sentry.android.replay.capture.h$a) o0).$init();
        api.io.sentry.android.replay.capture.h$a.a = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.io.sentry.android.replay.capture.h$a.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lio/sentry/V;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.android.replay.capture.h$a.d(arg1, arg2);
        return;
    }

    /** d(Lkotlin/jvm/internal/G;Lio/sentry/V;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$crumbs";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "scope";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.java.util.ArrayList.$allocate();
        arg2 = ((api.io.sentry.V) arg2).g();
        ((api.java.util.ArrayList) o0).$init(arg2);
        ((api.kotlin.jvm.internal.G) arg1).e = o0;
        return;
    }

    /** g(Lio/sentry/android/replay/capture/h$a;Ljava/util/LinkedList;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void g(Object arg1, Object arg2, long arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA4 = 0;
                    arg4 = null;
                case 2:
                    ((api.io.sentry.android.replay.capture.h$a) arg1).f(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** b(Lio/sentry/q2;Ljava/io/File;Lio/sentry/protocol/r;Ljava/util/Date;IIIIIJLio/sentry/r2$b;Ljava/lang/String;Ljava/util/List;Ljava/util/LinkedList;)Lio/sentry/android/replay/capture/h$c; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10, Object arg11, Object arg12, Object arg13, Object arg14) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l3 = 0L, l5 = 0L, l8 = 0L, l11 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg3;
                    o1 = arg4;
                    i2 = arg5;
                    i3 = arg6;
                    i4 = arg7;
                    l5 = arg10;
                    o7 = arg12;
                    l8 = ((api.java.util.Date) arg4).getTime();
                    l8 = l8 + l5;
                    o8 = api.io.sentry.j.d(l8);
                    o9 = "getDateTime(segmentTimestamp.time + videoDuration)";
                    api.kotlin.jvm.internal.p.f(o8, o9);
                    o9 = api.io.sentry.r2.$allocate();
                    ((api.io.sentry.r2) o9).$init();
                    ((api.io.sentry.u1) o9).V(o0);
                    ((api.io.sentry.r2) o9).j0(o0);
                    ((api.io.sentry.r2) o9).m0(i2);
                    ((api.io.sentry.r2) o9).n0(o8);
                    ((api.io.sentry.r2) o9).k0(o1);
                    o0 = arg11;
                    ((api.io.sentry.r2) o9).l0(o0);
                    o0 = arg2;
                    ((api.io.sentry.r2) o9).s0(o0);
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init();
                    o11 = api.io.sentry.rrweb.g.$allocate();
                    ((api.io.sentry.rrweb.g) o11).$init();
                    l12 = ((api.java.util.Date) arg4).getTime();
                    ((api.io.sentry.rrweb.b) o11).f(l12);
                    ((api.io.sentry.rrweb.g) o11).l(i3);
                    ((api.io.sentry.rrweb.g) o11).n(i4);
                    ((api.java.util.Collection) o10).add(o11);
                    o11 = api.io.sentry.rrweb.i.$allocate();
                    ((api.io.sentry.rrweb.i) o11).$init();
                    l12 = ((api.java.util.Date) arg4).getTime();
                    ((api.io.sentry.rrweb.b) o11).f(l12);
                    ((api.io.sentry.rrweb.i) o11).C(i2);
                    ((api.io.sentry.rrweb.i) o11).w(l5);
                    i5 = arg8;
                    ((api.io.sentry.rrweb.i) o11).x(i5);
                    l5 = ((api.java.io.File) arg2).length();
                    ((api.io.sentry.rrweb.i) o11).D(l5);
                    i0 = arg9;
                    ((api.io.sentry.rrweb.i) o11).y(i0);
                    ((api.io.sentry.rrweb.i) o11).z(i3);
                    ((api.io.sentry.rrweb.i) o11).G(i4);
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.rrweb.i) o11).A(i0);
                    ((api.io.sentry.rrweb.i) o11).E(i0);
                    ((api.java.util.Collection) o10).add(o11);
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    o3 = ((api.java.lang.Iterable) arg13).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.io.sentry.e.class);
                    o5 = ((api.io.sentry.e) o4).k();
                    l5 = ((api.java.util.Date) o5).getTime();
                    l11 = 100L;
                    l5 = l5 + l11;
                    l11 = ((api.java.util.Date) arg4).getTime();
                    i5 = Long.compare(l5, l11);
                    if (i5 < 0) { block = 1; continue; }
                case 3:
                    o5 = ((api.io.sentry.e) o4).k();
                    l5 = ((api.java.util.Date) o5).getTime();
                    l11 = ((api.java.util.Date) o8).getTime();
                    i5 = Long.compare(l5, l11);
                    if (i5 >= 0) { block = 1; continue; }
                case 4:
                    o5 = ((api.io.sentry.q2) arg1).getReplayController();
                    o5 = ((api.io.sentry.Z0) o5).K();
                    o4 = ((api.io.sentry.Y0) o5).a(o4);
                    if (o4 == null) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o10).add(o4);
                    i5 = (o4 instanceof api.io.sentry.rrweb.a ? 1 : 0);
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.io.sentry.rrweb.a.class);
                    block = 8; continue;
                case 7:
                    o5 = o6;
                case 8:
                    if (o5 == null) { block = 10; continue; }
                case 9:
                    o6 = ((api.io.sentry.rrweb.a) o5).n();
                case 10:
                    o5 = "navigation";
                    i5 = api.kotlin.jvm.internal.p.b(o6, o5);
                    if (i5 == 0) { block = 1; continue; }
                case 11:
                    o4 = bridge.Runtime.cast(o4, api.io.sentry.rrweb.a.class);
                    o4 = ((api.io.sentry.rrweb.a) o4).o();
                    api.kotlin.jvm.internal.p.d(o4);
                    o5 = "to";
                    o4 = ((api.java.util.Map) o4).get(o5);
                    o5 = "null cannot be cast to non-null type kotlin.String";
                    api.kotlin.jvm.internal.p.e(o4, o5);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    ((api.java.util.LinkedList) o0).add(o4);
                    block = 1; continue;
                case 12:
                    if (o7 == null) { block = 15; continue; }
                case 13:
                    o3 = api.f7.q.n0(o0);
                    i3 = api.kotlin.jvm.internal.p.b(o3, o7);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    ((api.java.util.LinkedList) o0).addFirst(o7);
                case 15:
                    l3 = ((api.java.util.Date) o8).getTime();
                    o5 = api.io.sentry.android.replay.capture.h$a$a.$allocate();
                    ((api.io.sentry.android.replay.capture.h$a$a) o5).$init(o1, o10);
                    o1 = self;
                    o6 = arg14;
                    ((api.io.sentry.android.replay.capture.h$a) self).f(o6, l3, o5);
                    o3 = api.io.sentry.a1.$allocate();
                    ((api.io.sentry.a1) o3).$init();
                    o2 = api.java.lang.Integer.valueOf(arg5);
                    ((api.io.sentry.a1) o3).c(o2);
                    o2 = api.io.sentry.android.replay.capture.h$a$b.$allocate();
                    ((api.io.sentry.android.replay.capture.h$a$b) o2).$init();
                    o2 = api.f7.q.S0(o10, o2);
                    ((api.io.sentry.a1) o3).b(o2);
                    ((api.io.sentry.r2) o9).r0(o0);
                    o0 = api.io.sentry.android.replay.capture.h$c$a.$allocate();
                    ((api.io.sentry.android.replay.capture.h$c$a) o0).$init(o9, o3);
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/O;Lio/sentry/q2;JLjava/util/Date;Lio/sentry/protocol/r;IIILio/sentry/r2$b;Lio/sentry/android/replay/h;ILjava/lang/String;Ljava/util/List;Ljava/util/LinkedList;)Lio/sentry/android/replay/capture/h$c; */
    public static Object c(Object self, Object arg1, Object arg2, long arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8, Object arg9, Object arg10, int arg11, Object arg12, Object arg13, Object arg14) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o14 = null, o15 = null, o16 = null, o17 = null, o24 = null, o26 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0;
        long l12 = 0L, l17 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "options";
                    o3 = arg2;
                    api.kotlin.jvm.internal.p.g(o3, o1);
                    o1 = "currentSegmentTimestamp";
                    o6 = arg4;
                    api.kotlin.jvm.internal.p.g(o6, o1);
                    o1 = "replayId";
                    o5 = arg5;
                    api.kotlin.jvm.internal.p.g(o5, o1);
                    o1 = "replayType";
                    o14 = arg9;
                    api.kotlin.jvm.internal.p.g(o14, o1);
                    o1 = "events";
                    o15 = arg14;
                    api.kotlin.jvm.internal.p.g(o15, o1);
                    if (arg10 == null) { block = 9; continue; }
                case 1:
                    l19 = ((api.java.util.Date) arg4).getTime();
                    i25 = 32;
                    i26 = 0;
                    o26 = null;
                    i24 = 0;
                    o24 = null;
                    o16 = arg10;
                    l17 = arg3;
                    i21 = arg6;
                    i22 = arg7;
                    i23 = arg8;
                    o1 = api.io.sentry.android.replay.h.N(o16, l17, l19, i21, i22, i23, o24, i25, o26);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o4 = ((api.io.sentry.android.replay.b) o1).a();
                    i10 = ((api.io.sentry.android.replay.b) o1).b();
                    l12 = ((api.io.sentry.android.replay.b) o1).c();
                    if (arg13 != null) { block = 7; continue; }
                case 4:
                    o1 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o1).$init();
                    o2 = api.f7.q.m();
                    ((api.kotlin.jvm.internal.G) o1).e = o2;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = api.io.sentry.android.replay.capture.g.$allocate();
                    ((api.io.sentry.android.replay.capture.g) o2).$init(o1);
                    ((api.io.sentry.O) o0).s(o2);
                case 6:
                    o0 = ((api.kotlin.jvm.internal.G) o1).e;
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o16 = o0;
                    block = 8; continue;
                case 7:
                    o16 = arg13;
                case 8:
                    o2 = self;
                    o3 = arg2;
                    o5 = arg5;
                    o6 = arg4;
                    i7 = arg6;
                    i8 = arg7;
                    i9 = arg8;
                    i11 = arg11;
                    o14 = arg9;
                    o15 = arg12;
                    o17 = arg14;
                    o0 = ((api.io.sentry.android.replay.capture.h$a) o2).b(o3, o4, o5, o6, i7, i8, i9, i10, i11, l12, o14, o15, o16, o17);
                    return o0;
                case 9:
                    o0 = api.io.sentry.android.replay.capture.h$c$b.a;
                    return o0;
            }
        }
    }

    /** e()Ljava/lang/Object; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.capture.h$a.b;
        return o0;
    }

    /** f(Ljava/util/LinkedList;JLkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "events";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.io.sentry.android.replay.capture.h$a.b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.java.util.LinkedList) arg1).peek();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.rrweb.b.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        l2 = ((api.io.sentry.rrweb.b) o1).e();
                        i2 = Long.compare(l2, arg2);
                        if (i2 >= 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (arg3 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg3).invoke(o1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        ((api.java.util.LinkedList) arg1).remove();
                        o1 = ((api.java.util.LinkedList) arg1).peek();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.rrweb.b.class);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
