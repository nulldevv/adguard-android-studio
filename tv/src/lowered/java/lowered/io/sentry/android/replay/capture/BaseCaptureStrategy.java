package lowered.io.sentry.android.replay.capture;

/** BaseCaptureStrategy.kt (io.sentry.android.replay.capture.a) */
public final class BaseCaptureStrategy {
    /** Lio/sentry/android/replay/capture/a$a; */
    public static Object s;
    /** [LI6/k; */
    public static Object[] t;
    /** Lio/sentry/q2; */
    public Object options;
    /** Lio/sentry/O; */
    public Object hub;
    /** Lio/sentry/transport/p; */
    public Object dateProvider;
    /** Lkotlin/jvm/functions/Function2; */
    public Object replayCacheProvider;
    /** Lm6/g; */
    public Object persistingExecutor;
    /** Lio/sentry/android/replay/gestures/b; */
    public Object gestureConverter;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object isTerminating;
    /** Lio/sentry/android/replay/h; */
    public Object cache;
    /** LE6/d; */
    public Object recorderConfig;
    /** LE6/d; */
    public Object segmentTimestamp;
    /** Ljava/util/concurrent/atomic/AtomicLong; */
    public Object replayStartTimestamp;
    /** LE6/d; */
    public Object screenAtStart;
    /** LE6/d; */
    public Object currentReplayId;
    /** LE6/d; */
    public Object currentSegment;
    /** LE6/d; */
    public Object replayType;
    /** Ljava/util/LinkedList; */
    public Object currentEvents;
    /** Lm6/g; */
    public Object replayExecutor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0, i7 = 0;
        o0 = api.kotlin.jvm.internal.MutablePropertyReference1Impl.$allocate();
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.class;
        o2 = "recorderConfig";
        o3 = "getRecorderConfig()Lio/sentry/android/replay/ScreenshotRecorderConfig;";
        i4 = 0;
        o4 = null;
        ((api.kotlin.jvm.internal.MutablePropertyReference1Impl) o0).$init(o1, o2, o3, i4);
        o0 = api.kotlin.jvm.internal.Reflection.f(o0);
        o2 = api.kotlin.jvm.internal.MutablePropertyReference1Impl.$allocate();
        o3 = "segmentTimestamp";
        o5 = "getSegmentTimestamp()Ljava/util/Date;";
        ((api.kotlin.jvm.internal.MutablePropertyReference1Impl) o2).$init(o1, o3, o5, i4);
        o2 = api.kotlin.jvm.internal.Reflection.f(o2);
        o3 = api.kotlin.jvm.internal.MutablePropertyReference1Impl.$allocate();
        o5 = "screenAtStart";
        o6 = "getScreenAtStart()Ljava/lang/String;";
        ((api.kotlin.jvm.internal.MutablePropertyReference1Impl) o3).$init(o1, o5, o6, i4);
        o3 = api.kotlin.jvm.internal.Reflection.f(o3);
        o5 = api.kotlin.jvm.internal.MutablePropertyReference1Impl.$allocate();
        o6 = "currentReplayId";
        o7 = "getCurrentReplayId()Lio/sentry/protocol/SentryId;";
        ((api.kotlin.jvm.internal.MutablePropertyReference1Impl) o5).$init(o1, o6, o7, i4);
        o5 = api.kotlin.jvm.internal.Reflection.f(o5);
        o6 = api.kotlin.jvm.internal.MutablePropertyReference1Impl.$allocate();
        o7 = "currentSegment";
        o8 = "getCurrentSegment()I";
        ((api.kotlin.jvm.internal.MutablePropertyReference1Impl) o6).$init(o1, o7, o8, i4);
        o6 = api.kotlin.jvm.internal.Reflection.f(o6);
        o7 = api.kotlin.jvm.internal.MutablePropertyReference1Impl.$allocate();
        o8 = "replayType";
        o9 = "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;";
        ((api.kotlin.jvm.internal.MutablePropertyReference1Impl) o7).$init(o1, o8, o9, i4);
        o1 = api.kotlin.jvm.internal.Reflection.f(o7);
        i7 = 6;
        o7 = new api.I6.KProperty$k[i7];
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
        api.io.sentry.android.replay.capture.BaseCaptureStrategy.t = o7;
        o0 = api.io.sentry.android.replay.capture.BaseCaptureStrategy$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy$a) o0).$init(o1);
        api.io.sentry.android.replay.capture.BaseCaptureStrategy.s = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/O;Lio/sentry/transport/p;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object options, Object hub, Object dateProvider, Object executor, Object replayCacheProvider) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0;
        o1 = "options";
        api.kotlin.jvm.internal.Intrinsics.f(options, o1);
        o1 = "dateProvider";
        api.kotlin.jvm.internal.Intrinsics.f(dateProvider, o1);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).options = options;
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).hub = hub;
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).dateProvider = dateProvider;
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayCacheProvider = replayCacheProvider;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy$e.e;
        o1 = api.m6.h.a(o1);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).persistingExecutor = o1;
        o1 = api.io.sentry.android.replay.gestures.ReplayGestureConverter.$allocate();
        ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o1).$init(dateProvider);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).gestureConverter = o1;
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).isTerminating = o0;
        o0 = api.io.sentry.android.replay.capture.BaseCaptureStrategy$g.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "";
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy$g) o0).$init(o1, self, o2, self);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).recorderConfig = o0;
        o0 = api.io.sentry.android.replay.capture.BaseCaptureStrategy$k.$allocate();
        o2 = "segment.timestamp";
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy$k) o0).$init(o1, self, o2, self);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).segmentTimestamp = o0;
        o0 = api.java.util.concurrent.atomic.AtomicLong.$allocate();
        ((api.java.util.concurrent.atomic.AtomicLong) o0).$init();
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayStartTimestamp = o0;
        o6 = api.io.sentry.android.replay.capture.BaseCaptureStrategy$l.$allocate();
        o5 = "replay.screen-at-start";
        o0 = o6;
        o2 = self;
        o3 = o5;
        o4 = self;
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy$l) o0).$init(o1, o2, o3, o4, o5);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).screenAtStart = o6;
        o1 = api.io.sentry.protocol.SentryId.i;
        o6 = api.io.sentry.android.replay.capture.BaseCaptureStrategy$h.$allocate();
        o5 = "replay.id";
        o0 = o6;
        o3 = o5;
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy$h) o0).$init(o1, o2, o3, o4, o5);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).currentReplayId = o6;
        i0 = -1;
        o1 = api.java.lang.Integer.valueOf(i0);
        o6 = api.io.sentry.android.replay.capture.BaseCaptureStrategy$i.$allocate();
        o5 = "segment.id";
        o0 = o6;
        o3 = o5;
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy$i) o0).$init(o1, o2, o3, o4, o5);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).currentSegment = o6;
        o6 = api.io.sentry.android.replay.capture.BaseCaptureStrategy$j.$allocate();
        i1 = 0;
        o1 = null;
        o5 = "replay.type";
        o0 = o6;
        o3 = o5;
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy$j) o0).$init(o1, o2, o3, o4, o5);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayType = o6;
        o0 = api.io.sentry.android.replay.util.Persistable.$allocate();
        o1 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).getPersistingExecutor();
        o2 = api.io.sentry.android.replay.capture.BaseCaptureStrategy$d.$allocate();
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy$d) o2).$init(self);
        o3 = "replay.recording";
        ((api.io.sentry.android.replay.util.Persistable) o0).$init(o3, options, o1, o2);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).currentEvents = o0;
        o0 = api.io.sentry.android.replay.capture.BaseCaptureStrategy$f.$allocate();
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy$f) o0).$init(executor);
        o0 = api.m6.h.a(o0);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayExecutor = o0;
        return;
    }

    /** b(Lio/sentry/android/replay/capture/a;)Lio/sentry/q2; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) arg1).options;
        return arg1;
    }

    /** d(Lio/sentry/android/replay/capture/a;)Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) arg1).getPersistingExecutor();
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
                    o2 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) arg1).getReplayType();
                    o8 = o2;
                    block = 4; continue;
                case 3:
                    o8 = arg8;
                case 4:
                    i2 = i1 & 128;
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) o0).cache;
                    o9 = o2;
                    block = 7; continue;
                case 6:
                    o9 = arg9;
                case 7:
                    i2 = i1 & 256;
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) arg1).getRecorderConfig();
                    i2 = ((api.io.sentry.android.replay.ScreenshotRecorder$s) o2).b();
                    i10 = i2;
                    block = 10; continue;
                case 9:
                    i10 = arg10;
                case 10:
                    i2 = i1 & 512;
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) arg1).getScreenAtStart();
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
                    o1 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) o0).currentEvents;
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
                    o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) o0).e(l1, o3, o4, i5, i6, i7, o8, o9, i10, o11, o12, o13);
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
    public static void setCurrentReplayId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).currentReplayId;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 3;
        o1 = ((Object[]) o1)[i2];
        ((api.E6.Interfaces$d) o0).b(self, o1, arg1);
        return;
    }

    /** B(Lio/sentry/android/replay/s;)V */
    public static void setRecorderConfig(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).recorderConfig;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        ((api.E6.Interfaces$d) o0).b(self, o1, arg1);
        return;
    }

    /** C(Lio/sentry/r2$b;)V */
    public static void setReplayType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayType;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 5;
        o1 = ((Object[]) o1)[i2];
        ((api.E6.Interfaces$d) o0).b(self, o1, arg1);
        return;
    }

    /** D(Ljava/lang/String;)V */
    public static void setScreenAtStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).screenAtStart;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 2;
        o1 = ((Object[]) o1)[i2];
        ((api.E6.Interfaces$d) o0).b(self, o1, arg1);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.DateUtils.c();
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).setSegmentTimestamp(o0);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).getReplayExecutor();
        o1 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).options;
        api.io.sentry.android.replay.util.Executors.d(o0, o1);
        return;
    }

    /** e(JLjava/util/Date;Lio/sentry/protocol/r;IIILio/sentry/r2$b;Lio/sentry/android/replay/h;ILjava/lang/String;Ljava/util/List;Ljava/util/LinkedList;)Lio/sentry/android/replay/capture/h$c; */
    public static Object e(Object self, long duration, Object currentSegmentTimestamp, Object replayId, int segmentId, int height, int width, Object replayType, Object cache, int frameRate, Object screenAtStart, Object breadcrumbs, Object events) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o12 = null, o13 = null, o15 = null, o16 = null, o17 = null;
        int i9 = 0, i10 = 0, i11 = 0, i14 = 0;
        long l5 = 0L;
        o0 = self;
        o1 = "currentSegmentTimestamp";
        o7 = currentSegmentTimestamp;
        api.kotlin.jvm.internal.Intrinsics.f(o7, o1);
        o1 = "replayId";
        o8 = replayId;
        api.kotlin.jvm.internal.Intrinsics.f(o8, o1);
        o1 = "replayType";
        o12 = replayType;
        api.kotlin.jvm.internal.Intrinsics.f(o12, o1);
        o1 = "events";
        o15 = events;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o1);
        o2 = api.io.sentry.android.replay.capture.CaptureStrategy.a;
        o3 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) o0).hub;
        o4 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) o0).options;
        l5 = duration;
        i9 = segmentId;
        i10 = height;
        i11 = width;
        o13 = cache;
        i14 = frameRate;
        o15 = screenAtStart;
        o16 = breadcrumbs;
        o17 = events;
        o1 = ((api.io.sentry.android.replay.capture.CaptureStrategy$a) o2).c(o3, o4, l5, o7, o8, i9, i10, i11, o12, o13, i14, o15, o16, o17);
        return o1;
    }

    /** f(Landroid/view/MotionEvent;)V */
    public static void f(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.f(event, o0);
                    o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).gestureConverter;
                    o1 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).getRecorderConfig();
                    event = ((api.io.sentry.android.replay.gestures.ReplayGestureConverter) o0).a(event, o1);
                    if (event == null) { block = 5; continue; }
                case 1:
                    o0 = api.io.sentry.android.replay.capture.CaptureStrategy.a;
                    o0 = ((api.io.sentry.android.replay.capture.CaptureStrategy$a) o0).getCurrentEventsLock();
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).currentEvents;
                        api.n6.q.C(o1, event);
                        event = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    block = 5; continue;
                case 4:
                    event = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) event;
                case 5:
                    return;
            }
        }
    }

    /** g(Lio/sentry/android/replay/s;)V */
    public static void g(Object self, Object recorderConfig) throws Throwable {
        Object o0 = null;
        o0 = "recorderConfig";
        api.kotlin.jvm.internal.Intrinsics.f(recorderConfig, o0);
        ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).setRecorderConfig(recorderConfig);
        return;
    }

    /** h(Lio/sentry/android/replay/s;ILio/sentry/protocol/r;Lio/sentry/r2$b;)V */
    public static void h(Object self, Object recorderConfig, int segmentId, Object replayId, Object replayType) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        long lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recorderConfig";
                    api.kotlin.jvm.internal.Intrinsics.f(recorderConfig, o0);
                    o0 = "replayId";
                    api.kotlin.jvm.internal.Intrinsics.f(replayId, o0);
                    o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayCacheProvider;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.kotlin.jvm.functions.Function2) o0).invoke(replayId, recorderConfig);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.ReplayCache$h.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.io.sentry.android.replay.ReplayCache$h.$allocate();
                    o1 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).options;
                    ((api.io.sentry.android.replay.ReplayCache$h) o0).$init(o1, replayId, recorderConfig);
                case 3:
                    ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).cache = o0;
                    ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).setCurrentReplayId(replayId);
                    ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).setCurrentSegment(segmentId);
                    if (replayType != null) { block = 7; continue; }
                case 4:
                    segmentId = (self instanceof api.io.sentry.android.replay.capture.SessionCaptureStrategy ? 1 : 0);
                    if (segmentId == 0) { block = 6; continue; }
                case 5:
                    replayType = api.io.sentry.SentryReplayEvent$b.SESSION;
                    block = 7; continue;
                case 6:
                    replayType = api.io.sentry.SentryReplayEvent$b.BUFFER;
                case 7:
                    ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).setReplayType(replayType);
                    ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).setRecorderConfig(recorderConfig);
                    recorderConfig = api.io.sentry.DateUtils.c();
                    ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).setSegmentTimestamp(recorderConfig);
                    recorderConfig = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayStartTimestamp;
                    oA2 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).dateProvider;
                    lA2 = ((api.io.sentry.transport.ICurrentDateProvider) oA2).a();
                    ((api.java.util.concurrent.atomic.AtomicLong) recorderConfig).set(lA2);
                    return;
            }
        }
    }

    /** i()Lio/sentry/protocol/r; */
    public static Object getCurrentReplayId(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).currentReplayId;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 3;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.Interfaces$d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.SentryId.class);
        return o0;
    }

    /** k(Ljava/util/Date;)V */
    public static void setSegmentTimestamp(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).segmentTimestamp;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        ((api.E6.Interfaces$d) o0).b(self, o1, arg1);
        return;
    }

    /** l(I)V */
    public static void setCurrentSegment(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).currentSegment;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 4;
        o1 = ((Object[]) o1)[i2];
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E6.Interfaces$d) o0).b(self, o1, oA1);
        return;
    }

    /** m()I */
    public static int getCurrentSegment(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).currentSegment;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 4;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.Interfaces$d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        i0 = ((api.java.lang.Number) o0).intValue();
        return i0;
    }

    /** q()Lio/sentry/android/replay/h; */
    public static Object getCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).cache;
        return o0;
    }

    /** r()Ljava/util/LinkedList; */
    public static Object getCurrentEvents(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).currentEvents;
        return o0;
    }

    /** s()Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object getPersistingExecutor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).persistingExecutor;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o1 = "<get-persistingExecutor>(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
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
                    o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).cache;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.replay.ReplayCache$h) o0).close();
                case 2:
                    i0 = -1;
                    ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).setCurrentSegment(i0);
                    o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayStartTimestamp;
                    l1 = 0L;
                    ((api.java.util.concurrent.atomic.AtomicLong) o0).set(l1);
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).setSegmentTimestamp(o0);
                    o0 = api.io.sentry.protocol.SentryId.i;
                    o1 = "EMPTY_ID";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).setCurrentReplayId(o0);
                    return;
            }
        }
    }

    /** t()Lio/sentry/android/replay/s; */
    public static Object getRecorderConfig(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).recorderConfig;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.Interfaces$d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.ScreenshotRecorder$s.class);
        return o0;
    }

    /** u()Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object getReplayExecutor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayExecutor;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o1 = "<get-replayExecutor>(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledExecutorService.class);
        return o0;
    }

    /** v()Ljava/util/concurrent/atomic/AtomicLong; */
    public static Object getReplayStartTimestamp(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayStartTimestamp;
        return o0;
    }

    /** w()Lio/sentry/r2$b; */
    public static Object getReplayType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).replayType;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 5;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.Interfaces$d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.SentryReplayEvent$b.class);
        return o0;
    }

    /** x()Ljava/lang/String; */
    public static Object getScreenAtStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).screenAtStart;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 2;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.Interfaces$d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** y()Ljava/util/Date; */
    public static Object getSegmentTimestamp(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).segmentTimestamp;
        o1 = api.io.sentry.android.replay.capture.BaseCaptureStrategy.t;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.E6.Interfaces$d) o0).a(self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Date.class);
        return o0;
    }

    /** z()Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object isTerminating(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.capture.BaseCaptureStrategy) self).isTerminating;
        return o0;
    }
}
