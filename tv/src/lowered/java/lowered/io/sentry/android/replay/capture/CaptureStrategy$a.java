package lowered.io.sentry.android.replay.capture;

/** CaptureStrategy.kt (io.sentry.android.replay.capture.h$a) */
public final class CaptureStrategy$a {
    /** Lio/sentry/android/replay/capture/h$a; */
    public static Object a;
    /** Ljava/lang/Object; */
    public static Object currentEventsLock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.capture.CaptureStrategy$a.$allocate();
        ((api.io.sentry.android.replay.capture.CaptureStrategy$a) o0).$init();
        api.io.sentry.android.replay.capture.CaptureStrategy$a.a = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.io.sentry.android.replay.capture.CaptureStrategy$a.currentEventsLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lkotlin/jvm/internal/F;Lio/sentry/V;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.android.replay.capture.CaptureStrategy$a.d(arg1, arg2);
        return;
    }

    /** d(Lkotlin/jvm/internal/F;Lio/sentry/V;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$crumbs";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "scope";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.java.util.ArrayList.$allocate();
        arg2 = ((api.io.sentry.IScope) arg2).g();
        ((api.java.util.ArrayList) o0).$init(arg2);
        ((api.kotlin.jvm.internal.Ref$F) arg1).e = o0;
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
                    ((api.io.sentry.android.replay.capture.CaptureStrategy$a) arg1).f(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** b(Lio/sentry/q2;Ljava/io/File;Lio/sentry/protocol/r;Ljava/util/Date;IIIIIJLio/sentry/r2$b;Ljava/lang/String;Ljava/util/List;Ljava/util/LinkedList;)Lio/sentry/android/replay/capture/h$c; */
    public static Object b(Object self, Object options, Object video, Object currentReplayId, Object arg4, int segmentId, int height, int width, int frameCount, int frameRate, long arg10, Object replayType, Object screenAtStart, Object breadcrumbs, Object events) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l3 = 0L, l5 = 0L, l8 = 0L, l11 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = currentReplayId;
                    o1 = arg4;
                    i2 = segmentId;
                    i3 = height;
                    i4 = width;
                    l5 = arg10;
                    o7 = screenAtStart;
                    l8 = ((api.java.util.Date) arg4).getTime();
                    l8 = l8 + l5;
                    o8 = api.io.sentry.DateUtils.d(l8);
                    o9 = "getDateTime(segmentTimestamp.time + videoDuration)";
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o9);
                    o9 = api.io.sentry.SentryReplayEvent.$allocate();
                    ((api.io.sentry.SentryReplayEvent) o9).$init();
                    ((api.io.sentry.SentryBaseEvent) o9).V(o0);
                    ((api.io.sentry.SentryReplayEvent) o9).j0(o0);
                    ((api.io.sentry.SentryReplayEvent) o9).m0(i2);
                    ((api.io.sentry.SentryReplayEvent) o9).n0(o8);
                    ((api.io.sentry.SentryReplayEvent) o9).k0(o1);
                    o0 = replayType;
                    ((api.io.sentry.SentryReplayEvent) o9).l0(o0);
                    o0 = video;
                    ((api.io.sentry.SentryReplayEvent) o9).s0(o0);
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init();
                    o11 = api.io.sentry.rrweb.RRWebMetaEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebMetaEvent) o11).$init();
                    l12 = ((api.java.util.Date) arg4).getTime();
                    ((api.io.sentry.rrweb.RRWebEvent) o11).f(l12);
                    ((api.io.sentry.rrweb.RRWebMetaEvent) o11).l(i3);
                    ((api.io.sentry.rrweb.RRWebMetaEvent) o11).n(i4);
                    ((api.java.util.Collection) o10).add(o11);
                    o11 = api.io.sentry.rrweb.RRWebVideoEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o11).$init();
                    l12 = ((api.java.util.Date) arg4).getTime();
                    ((api.io.sentry.rrweb.RRWebEvent) o11).f(l12);
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o11).C(i2);
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o11).w(l5);
                    i5 = frameCount;
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o11).x(i5);
                    l5 = ((api.java.io.File) video).length();
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o11).D(l5);
                    i0 = frameRate;
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o11).y(i0);
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o11).z(i3);
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o11).G(i4);
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o11).A(i0);
                    ((api.io.sentry.rrweb.RRWebVideoEvent) o11).E(i0);
                    ((api.java.util.Collection) o10).add(o11);
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    o3 = ((api.java.lang.Iterable) breadcrumbs).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.io.sentry.Breadcrumb.class);
                    o5 = ((api.io.sentry.Breadcrumb) o4).k();
                    l5 = ((api.java.util.Date) o5).getTime();
                    l11 = 100L;
                    l5 = l5 + l11;
                    l11 = ((api.java.util.Date) arg4).getTime();
                    i5 = Long.compare(l5, l11);
                    if (i5 < 0) { block = 1; continue; }
                case 3:
                    o5 = ((api.io.sentry.Breadcrumb) o4).k();
                    l5 = ((api.java.util.Date) o5).getTime();
                    l11 = ((api.java.util.Date) o8).getTime();
                    i5 = Long.compare(l5, l11);
                    if (i5 >= 0) { block = 1; continue; }
                case 4:
                    o5 = ((api.io.sentry.SentryOptions) options).getReplayController();
                    o5 = ((api.io.sentry.ReplayController) o5).J();
                    o4 = ((api.io.sentry.ReplayBreadcrumbConverter) o5).a(o4);
                    if (o4 == null) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o10).add(o4);
                    i5 = (o4 instanceof api.io.sentry.rrweb.RRWebBreadcrumbEvent ? 1 : 0);
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.io.sentry.rrweb.RRWebBreadcrumbEvent.class);
                    block = 8; continue;
                case 7:
                    o5 = o6;
                case 8:
                    if (o5 == null) { block = 10; continue; }
                case 9:
                    o6 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) o5).n();
                case 10:
                    o5 = "navigation";
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o6, o5);
                    if (i5 == 0) { block = 1; continue; }
                case 11:
                    o4 = bridge.Runtime.cast(o4, api.io.sentry.rrweb.RRWebBreadcrumbEvent.class);
                    o4 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) o4).o();
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o5 = "to";
                    o4 = ((api.java.util.Map) o4).get(o5);
                    o5 = "null cannot be cast to non-null type kotlin.String";
                    api.kotlin.jvm.internal.Intrinsics.d(o4, o5);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    ((api.java.util.LinkedList) o0).add(o4);
                    block = 1; continue;
                case 12:
                    if (o7 == null) { block = 15; continue; }
                case 13:
                    o3 = api.n6.q.o0(o0);
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, o7);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    ((api.java.util.LinkedList) o0).addFirst(o7);
                case 15:
                    l3 = ((api.java.util.Date) o8).getTime();
                    o5 = api.io.sentry.android.replay.capture.CaptureStrategy$a$a.$allocate();
                    ((api.io.sentry.android.replay.capture.CaptureStrategy$a$a) o5).$init(o1, o10);
                    o1 = self;
                    o6 = events;
                    ((api.io.sentry.android.replay.capture.CaptureStrategy$a) self).f(o6, l3, o5);
                    o3 = api.io.sentry.ReplayRecording.$allocate();
                    ((api.io.sentry.ReplayRecording) o3).$init();
                    o2 = api.java.lang.Integer.valueOf(segmentId);
                    ((api.io.sentry.ReplayRecording) o3).c(o2);
                    o2 = api.io.sentry.android.replay.capture.Comparisons$a$b.$allocate();
                    ((api.io.sentry.android.replay.capture.Comparisons$a$b) o2).$init();
                    o2 = api.n6.q.S0(o10, o2);
                    ((api.io.sentry.ReplayRecording) o3).b(o2);
                    ((api.io.sentry.SentryReplayEvent) o9).r0(o0);
                    o0 = api.io.sentry.android.replay.capture.CaptureStrategy$c$a.$allocate();
                    ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) o0).$init(o9, o3);
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/O;Lio/sentry/q2;JLjava/util/Date;Lio/sentry/protocol/r;IIILio/sentry/r2$b;Lio/sentry/android/replay/h;ILjava/lang/String;Ljava/util/List;Ljava/util/LinkedList;)Lio/sentry/android/replay/capture/h$c; */
    public static Object c(Object self, Object hub, Object options, long duration, Object currentSegmentTimestamp, Object replayId, int segmentId, int height, int width, Object replayType, Object cache, int frameRate, Object screenAtStart, Object breadcrumbs, Object events) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o14 = null, o15 = null, o16 = null, o17 = null, o24 = null, o26 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0;
        long l12 = 0L, l17 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = hub;
                    o1 = "options";
                    o3 = options;
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                    o1 = "currentSegmentTimestamp";
                    o6 = currentSegmentTimestamp;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o1);
                    o1 = "replayId";
                    o5 = replayId;
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o1);
                    o1 = "replayType";
                    o14 = replayType;
                    api.kotlin.jvm.internal.Intrinsics.f(o14, o1);
                    o1 = "events";
                    o15 = events;
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o1);
                    if (cache == null) { block = 9; continue; }
                case 1:
                    l19 = ((api.java.util.Date) currentSegmentTimestamp).getTime();
                    i25 = 32;
                    i26 = 0;
                    o26 = null;
                    i24 = 0;
                    o24 = null;
                    o16 = cache;
                    l17 = duration;
                    i21 = segmentId;
                    i22 = height;
                    i23 = width;
                    o1 = api.io.sentry.android.replay.ReplayCache$h.N(o16, l17, l19, i21, i22, i23, o24, i25, o26);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o4 = ((api.io.sentry.android.replay.b) o1).a();
                    i10 = ((api.io.sentry.android.replay.b) o1).b();
                    l12 = ((api.io.sentry.android.replay.b) o1).c();
                    if (breadcrumbs != null) { block = 7; continue; }
                case 4:
                    o1 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o1).$init();
                    o2 = api.n6.q.m();
                    ((api.kotlin.jvm.internal.Ref$F) o1).e = o2;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = api.io.sentry.android.replay.capture.g.$allocate();
                    ((api.io.sentry.android.replay.capture.g) o2).$init(o1);
                    ((api.io.sentry.IHub) o0).s(o2);
                case 6:
                    o0 = ((api.kotlin.jvm.internal.Ref$F) o1).e;
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o16 = o0;
                    block = 8; continue;
                case 7:
                    o16 = breadcrumbs;
                case 8:
                    o2 = self;
                    o3 = options;
                    o5 = replayId;
                    o6 = currentSegmentTimestamp;
                    i7 = segmentId;
                    i8 = height;
                    i9 = width;
                    i11 = frameRate;
                    o14 = replayType;
                    o15 = screenAtStart;
                    o17 = events;
                    o0 = ((api.io.sentry.android.replay.capture.CaptureStrategy$a) o2).b(o3, o4, o5, o6, i7, i8, i9, i10, i11, l12, o14, o15, o16, o17);
                    return o0;
                case 9:
                    o0 = api.io.sentry.android.replay.capture.CaptureStrategy$c$b.a;
                    return o0;
            }
        }
    }

    /** e()Ljava/lang/Object; */
    public static Object getCurrentEventsLock(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.capture.CaptureStrategy$a.currentEventsLock;
        return o0;
    }

    /** f(Ljava/util/LinkedList;JLkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object events, long until, Object callback) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "events";
                    api.kotlin.jvm.internal.Intrinsics.f(events, o0);
                    o0 = api.io.sentry.android.replay.capture.CaptureStrategy$a.currentEventsLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.java.util.LinkedList) events).peek();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.rrweb.RRWebEvent.class);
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
                        l2 = ((api.io.sentry.rrweb.RRWebEvent) o1).e();
                        i2 = Long.compare(l2, until);
                        if (i2 >= 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (callback == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.kotlin.jvm.functions.Function1) callback).invoke(o1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        events = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        ((api.java.util.LinkedList) events).remove();
                        o1 = ((api.java.util.LinkedList) events).peek();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.rrweb.RRWebEvent.class);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        events = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) events;
            }
        }
    }
}
