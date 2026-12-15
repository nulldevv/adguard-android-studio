package lowered.io.sentry.android.replay;

/** ReplayIntegration.kt (io.sentry.android.replay.ReplayIntegration) */
public final class ReplayIntegration {
    /** Landroid/content/Context; */
    public Object context;
    /** Lio/sentry/transport/p; */
    public Object dateProvider;
    /** Lt7/a; */
    public Object recorderProvider;
    /** Lkotlin/jvm/functions/Function1; */
    public Object recorderConfigProvider;
    /** Lkotlin/jvm/functions/Function2; */
    public Object replayCacheProvider;
    /** Lio/sentry/q2; */
    public Object options;
    /** Lio/sentry/O; */
    public Object hub;
    /** Lio/sentry/android/replay/f; */
    public Object recorder;
    /** Lio/sentry/android/replay/gestures/a; */
    public Object gestureRecorder;
    /** Le7/g; */
    public Object random;
    /** Le7/g; */
    public Object rootViewsSpy;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object isEnabled;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object isRecording;
    /** Lio/sentry/android/replay/capture/h; */
    public Object captureStrategy;
    /** Lio/sentry/Y0; */
    public Object replayBreadcrumbConverter;
    /** Lkotlin/jvm/functions/Function1; */
    public Object replayCaptureStrategyProvider;
    /** Lio/sentry/android/replay/util/i; */
    public Object mainLooperHandler;
    /** Lt7/a; */
    public Object gestureRecorderProvider;
    /** Lio/sentry/android/replay/s; */
    public Object recorderConfig;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/content/Context;Lio/sentry/transport/p;)V */
    public static void initialize(Object self, Object context, Object dateProvider) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "dateProvider";
        api.kotlin.jvm.internal.Intrinsics.g(dateProvider, o0);
        o2 = api.io.sentry.android.replay.util.Context.a(context);
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o3 = dateProvider;
        ((api.io.sentry.android.replay.ReplayIntegration) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Lio/sentry/transport/p;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize$2(Object self, Object context, Object dateProvider, Object recorderProvider, Object recorderConfigProvider, Object replayCacheProvider) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "dateProvider";
        api.kotlin.jvm.internal.Intrinsics.g(dateProvider, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.ReplayIntegration) self).context = context;
        ((api.io.sentry.android.replay.ReplayIntegration) self).dateProvider = dateProvider;
        ((api.io.sentry.android.replay.ReplayIntegration) self).recorderProvider = recorderProvider;
        ((api.io.sentry.android.replay.ReplayIntegration) self).recorderConfigProvider = recorderConfigProvider;
        ((api.io.sentry.android.replay.ReplayIntegration) self).replayCacheProvider = replayCacheProvider;
        context = api.io.sentry.android.replay.ReplayIntegration$d.e;
        context = api.e7.h.b(context);
        ((api.io.sentry.android.replay.ReplayIntegration) self).random = context;
        context = api.e7.Lazy$k.NONE;
        dateProvider = api.io.sentry.android.replay.ReplayIntegration$e.e;
        context = api.e7.h.a(context, dateProvider);
        ((api.io.sentry.android.replay.ReplayIntegration) self).rootViewsSpy = context;
        context = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 0;
        dateProvider = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) context).$init(iA2);
        ((api.io.sentry.android.replay.ReplayIntegration) self).isEnabled = context;
        context = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        ((api.java.util.concurrent.atomic.AtomicBoolean) context).$init(iA2);
        ((api.io.sentry.android.replay.ReplayIntegration) self).isRecording = context;
        context = api.io.sentry.NoOpReplayBreadcrumbConverter.b();
        dateProvider = "getInstance()";
        api.kotlin.jvm.internal.Intrinsics.f(context, dateProvider);
        ((api.io.sentry.android.replay.ReplayIntegration) self).replayBreadcrumbConverter = context;
        context = api.io.sentry.android.replay.util.MainLooperHandler.$allocate();
        iA2 = 0;
        dateProvider = null;
        iA3 = 1;
        ((api.io.sentry.android.replay.util.MainLooperHandler) context).$init(dateProvider, iA3, dateProvider);
        ((api.io.sentry.android.replay.ReplayIntegration) self).mainLooperHandler = context;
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
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    o2 = "options";
                    i3 = 0;
                    o3 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o1 = o3;
                case 2:
                    o4 = "replay.json";
                    o5 = api.java.lang.String.class;
                    o1 = api.io.sentry.cache.PersistingScopeObserver.B(o1, o4, o5);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i4 = 1;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    api.io.sentry.android.replay.ReplayIntegration.s0(o0, o3, i4, o3);
                    return;
                case 4:
                    o11 = api.io.sentry.protocol.SentryId.$allocate();
                    ((api.io.sentry.protocol.SentryId) o11).$init(o1);
                    o5 = api.io.sentry.protocol.SentryId.i;
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o11, o5);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    api.io.sentry.android.replay.ReplayIntegration.s0(o0, o3, i4, o3);
                    return;
                case 6:
                    o5 = api.io.sentry.android.replay.ReplayCache$h.r;
                    o6 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    if (o6 != null) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o6 = o3;
                case 8:
                    o7 = ((api.io.sentry.android.replay.ReplayIntegration) o0).replayCacheProvider;
                    o5 = ((api.io.sentry.android.replay.ReplayCache$a) o5).c(o6, o11, o7);
                    if (o5 != null) { block = 10; continue; }
                case 9:
                    api.io.sentry.android.replay.ReplayIntegration.s0(o0, o3, i4, o3);
                    return;
                case 10:
                    o4 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    if (o4 != null) { block = 12; continue; }
                case 11:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o4 = o3;
                case 12:
                    o6 = api.io.sentry.Breadcrumb$a.$allocate();
                    ((api.io.sentry.Breadcrumb$a) o6).$init();
                    o7 = "breadcrumbs.json";
                    o8 = api.java.util.List.class;
                    o4 = api.io.sentry.cache.PersistingScopeObserver.C(o4, o7, o8, o6);
                    i6 = (o4 instanceof api.java.util.List ? 1 : 0);
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    o19 = o4;
                    block = 15; continue;
                case 14:
                    o19 = o3;
                case 15:
                    o4 = api.io.sentry.android.replay.capture.CaptureStrategy.a;
                    o6 = ((api.io.sentry.android.replay.ReplayIntegration) o0).hub;
                    o7 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    if (o7 != null) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o7 = o3;
                case 17:
                    l8 = ((api.io.sentry.android.replay.c) o5).getDuration();
                    o10 = ((api.io.sentry.android.replay.c) o5).getTimestamp();
                    i12 = ((api.io.sentry.android.replay.c) o5).getId();
                    o2 = ((api.io.sentry.android.replay.c) o5).getRecorderConfig();
                    i13 = ((api.io.sentry.android.replay.ScreenshotRecorder$s) o2).c();
                    o2 = ((api.io.sentry.android.replay.c) o5).getRecorderConfig();
                    i14 = ((api.io.sentry.android.replay.ScreenshotRecorder$s) o2).d();
                    o2 = ((api.io.sentry.android.replay.c) o5).getRecorderConfig();
                    i17 = ((api.io.sentry.android.replay.ScreenshotRecorder$s) o2).b();
                    o16 = ((api.io.sentry.android.replay.c) o5).getCache();
                    o15 = ((api.io.sentry.android.replay.c) o5).getReplayType();
                    o18 = ((api.io.sentry.android.replay.c) o5).getScreenAtStart();
                    o2 = api.java.util.LinkedList.$allocate();
                    o3 = ((api.io.sentry.android.replay.c) o5).getEvents();
                    ((api.java.util.LinkedList) o2).$init(o3);
                    o5 = o4;
                    o20 = o2;
                    o2 = ((api.io.sentry.android.replay.capture.CaptureStrategy$a) o5).c(o6, o7, l8, o10, o11, i12, i13, i14, o15, o16, i17, o18, o19, o20);
                    i3 = (o2 instanceof api.io.sentry.android.replay.capture.CaptureStrategy$c$a ? 1 : 0);
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    o3 = api.io.sentry.android.replay.ReplayIntegration$a.$allocate();
                    ((api.io.sentry.android.replay.ReplayIntegration$a) o3).$init();
                    o3 = api.io.sentry.util.HintUtils.e(o3);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.android.replay.capture.CaptureStrategy$c$a.class);
                    o4 = ((api.io.sentry.android.replay.ReplayIntegration) o0).hub;
                    o5 = "hint";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o5);
                    ((api.io.sentry.android.replay.capture.CaptureStrategy$c$a) o2).a(o4, o3);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = ((api.io.sentry.IScope) arg2).v();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i1 = 46;
                    i2 = 2;
                    o0 = api.N8.o.T0(arg2, i1, o0, i2, o0);
                case 2:
                    ((api.kotlin.jvm.internal.Ref$G) arg1).e = o0;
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
        arg1 = ((api.io.sentry.android.replay.ReplayIntegration) arg1).captureStrategy;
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
    public static void D(Object self, Object bitmap) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bitmap";
                    api.kotlin.jvm.internal.Intrinsics.g(bitmap, o0);
                    o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o0).$init();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).hub;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = api.io.sentry.android.replay.k.$allocate();
                    ((api.io.sentry.android.replay.k) o2).$init(o0);
                    ((api.io.sentry.IHub) o1).s(o2);
                case 2:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = api.io.sentry.android.replay.ReplayIntegration$c.$allocate();
                    ((api.io.sentry.android.replay.ReplayIntegration$c) o2).$init(bitmap, o0, self);
                    ((api.io.sentry.android.replay.capture.CaptureStrategy) o1).o(bitmap, o2);
                case 4:
                    return;
            }
        }
    }

    /** I0()Lio/sentry/util/s; */
    public static Object getRandom(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).random;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.util.Random.class);
        return o0;
    }

    /** K()Lio/sentry/Y0; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).replayBreadcrumbConverter;
        return o0;
    }

    /** P0()Lio/sentry/protocol/r; */
    public static Object P0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.capture.CaptureStrategy) o0).getCurrentReplayId();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.io.sentry.protocol.SentryId.i;
                    o1 = "EMPTY_ID";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                case 3:
                    return o0;
            }
        }
    }

    /** Q0()Lio/sentry/android/replay/m; */
    public static Object getRootViewsSpy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).rootViewsSpy;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.Windows$m.class);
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
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).recorder;
                    i0 = (o0 instanceof api.io.sentry.android.replay.Windows$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).getRootViewsSpy();
                    o0 = ((api.io.sentry.android.replay.Windows$m) o0).c();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).recorder;
                    o2 = "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.Windows$d.class);
                    ((api.java.util.Collection) o0).add(o1);
                case 2:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).getRootViewsSpy();
                    o0 = ((api.io.sentry.android.replay.Windows$m) o0).c();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).gestureRecorder;
                    ((api.java.util.Collection) o0).add(o1);
                    return;
            }
        }
    }

    /** T0(Lio/sentry/Y0;)V */
    public static void T0(Object self, Object converter) throws Throwable {
        Object o0 = null;
        o0 = "converter";
        api.kotlin.jvm.internal.Intrinsics.g(converter, o0);
        ((api.io.sentry.android.replay.ReplayIntegration) self).replayBreadcrumbConverter = converter;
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
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).recorder;
                    i0 = (o0 instanceof api.io.sentry.android.replay.Windows$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).getRootViewsSpy();
                    o0 = ((api.io.sentry.android.replay.Windows$m) o0).c();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).recorder;
                    o2 = "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.Windows$d.class);
                    ((api.java.util.Collection) o0).remove(o1);
                case 2:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).getRootViewsSpy();
                    o0 = ((api.io.sentry.android.replay.Windows$m) o0).c();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).gestureRecorder;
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
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isEnabled;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isRecording;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).recorder;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.android.replay.Recorder) o0).a();
                case 5:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.android.replay.capture.CaptureStrategy) o0).a();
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
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isEnabled;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isRecording;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.android.replay.capture.CaptureStrategy) o0).c();
                case 5:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).recorder;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.android.replay.Recorder) o0).c();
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
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isEnabled;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).options;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 4:
                    o0 = ((api.io.sentry.SentryOptions) o0).getConnectionStatusProvider();
                    ((api.io.sentry.IConnectionStatusProvider) o0).d(self);
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).hub;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.io.sentry.IHub) o0).d();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.transport.RateLimiter) o0).E0(self);
                case 7:
                    try {
                        o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).context;
                        ((api.android.content.Context) o0).unregisterComponentCallbacks(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).stop();
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).recorder;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.java.io.Closeable) o0).close();
                case 10:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).recorder = o1;
                    return;
            }
        }
    }

    /** f(Landroid/view/MotionEvent;)V */
    public static void f(Object self, Object event) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.replay.capture.CaptureStrategy) o0).f(event);
                case 2:
                    return;
            }
        }
    }

    /** i(Ljava/lang/Boolean;)V */
    public static void i(Object self, Object isTerminating) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isEnabled;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isRecording;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    o0 = api.io.sentry.protocol.SentryId.i;
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.io.sentry.android.replay.capture.CaptureStrategy) o1).getCurrentReplayId();
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    i0 = ((api.io.sentry.protocol.SentryId) o0).$equals(o1);
                    if (i0 == 0) { block = 11; continue; }
                case 7:
                    isTerminating = ((api.io.sentry.android.replay.ReplayIntegration) self).options;
                    if (isTerminating != null) { block = 9; continue; }
                case 8:
                    isTerminating = "options";
                    api.kotlin.jvm.internal.Intrinsics.x(isTerminating);
                    block = 10; continue;
                case 9:
                    o2 = isTerminating;
                case 10:
                    isTerminating = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Replay id is not set, not capturing for event";
                    ((api.io.sentry.ILogger) isTerminating).c(o0, o2, o1);
                    return;
                case 11:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o1 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(isTerminating, o1);
                    o1 = api.io.sentry.android.replay.ReplayIntegration$b.$allocate();
                    ((api.io.sentry.android.replay.ReplayIntegration$b) o1).$init(self);
                    ((api.io.sentry.android.replay.capture.CaptureStrategy) o0).n(iA1, o1);
                case 13:
                    isTerminating = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    if (isTerminating == null) { block = 15; continue; }
                case 14:
                    o2 = ((api.io.sentry.android.replay.capture.CaptureStrategy) isTerminating).j();
                case 15:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy = o2;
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
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    i0 = (o0 instanceof api.io.sentry.android.replay.capture.SessionCaptureStrategy ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).options;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    o0 = ((api.io.sentry.SentryOptions) o0).getConnectionStatusProvider();
                    o0 = ((api.io.sentry.IConnectionStatusProvider) o0).b();
                    o1 = api.io.sentry.IConnectionStatusProvider$a.DISCONNECTED;
                    if (o0 == o1) { block = 11; continue; }
                case 4:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).hub;
                    i1 = 1;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.io.sentry.IHub) o0).d();
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o2 = api.io.sentry.DataCategory.All;
                    i0 = ((api.io.sentry.transport.RateLimiter) o0).N(o2);
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).hub;
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    o0 = ((api.io.sentry.IHub) o0).d();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o2 = api.io.sentry.DataCategory.Replay;
                    i0 = ((api.io.sentry.transport.RateLimiter) o0).N(o2);
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).a();
                case 12:
                    return;
            }
        }
    }

    /** n(Lio/sentry/L$a;)V */
    public static void n(Object self, Object status) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "status";
                    api.kotlin.jvm.internal.Intrinsics.g(status, o0);
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    i0 = (o0 instanceof api.io.sentry.android.replay.capture.SessionCaptureStrategy ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.IConnectionStatusProvider$a.DISCONNECTED;
                    if (status != o0) { block = 4; continue; }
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
    public static void onConfigurationChanged(Object self, Object newConfig) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newConfig";
                    api.kotlin.jvm.internal.Intrinsics.g(newConfig, o0);
                    newConfig = ((api.io.sentry.android.replay.ReplayIntegration) self).isEnabled;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) newConfig).get();
                    if (iA1 == 0) { block = 19; continue; }
                case 1:
                    newConfig = ((api.io.sentry.android.replay.ReplayIntegration) self).isRecording;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) newConfig).get();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 19; continue;
                case 3:
                    newConfig = ((api.io.sentry.android.replay.ReplayIntegration) self).recorder;
                    if (newConfig == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.android.replay.Recorder) newConfig).stop();
                case 5:
                    newConfig = ((api.io.sentry.android.replay.ReplayIntegration) self).recorderConfigProvider;
                    i0 = 0;
                    o0 = null;
                    if (newConfig == null) { block = 7; continue; }
                case 6:
                    o1 = api.java.lang.Boolean.TRUE;
                    newConfig = ((api.kotlin.jvm.functions.Function1) newConfig).invoke(o1);
                    newConfig = bridge.Runtime.cast(newConfig, api.io.sentry.android.replay.ScreenshotRecorder$s.class);
                    if (newConfig != null) { block = 10; continue; }
                case 7:
                    newConfig = api.io.sentry.android.replay.ScreenshotRecorder$s.g;
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).context;
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) self).options;
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = "options";
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o2 = o0;
                case 9:
                    o2 = ((api.io.sentry.SentryOptions) o2).getExperimental();
                    o2 = ((api.io.sentry.ExperimentalOptions) o2).a();
                    o3 = "options.experimental.sessionReplay";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    newConfig = ((api.io.sentry.android.replay.ScreenshotRecorder$a$s$a) newConfig).b(o1, o2);
                case 10:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).recorderConfig = newConfig;
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    o2 = "recorderConfig";
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    if (newConfig != null) { block = 13; continue; }
                case 12:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    newConfig = o0;
                case 13:
                    ((api.io.sentry.android.replay.capture.CaptureStrategy) o1).g(newConfig);
                case 14:
                    newConfig = ((api.io.sentry.android.replay.ReplayIntegration) self).recorder;
                    if (newConfig == null) { block = 19; continue; }
                case 15:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).recorderConfig;
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    block = 18; continue;
                case 17:
                    o0 = o1;
                case 18:
                    ((api.io.sentry.android.replay.Recorder) newConfig).n0(o0);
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
    public static void p(Object self, Object rateLimiter) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rateLimiter";
                    api.kotlin.jvm.internal.Intrinsics.g(rateLimiter, o0);
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    i0 = (o0 instanceof api.io.sentry.android.replay.capture.SessionCaptureStrategy ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.DataCategory.All;
                    i0 = ((api.io.sentry.transport.RateLimiter) rateLimiter).N(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = api.io.sentry.DataCategory.Replay;
                    iA1 = ((api.io.sentry.transport.RateLimiter) rateLimiter).N(o0);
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
    public static void p0(Object self, Object unfinishedReplayId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).options;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o0 = ((api.io.sentry.SentryOptions) o0).getCacheDirPath();
                    if (o0 == null) { block = 12; continue; }
                case 3:
                    o2 = api.java.io.File.$allocate();
                    ((api.java.io.File) o2).$init(o0);
                    o0 = ((api.java.io.File) o2).listFiles();
                    if (o0 == null) { block = 12; continue; }
                case 4:
                    o2 = "listFiles()";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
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
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    o7 = "replay_";
                    i8 = 2;
                    i7 = api.N8.o.K(o6, o7, i3, i8, o1);
                    if (i7 == 0) { block = 11; continue; }
                case 7:
                    o7 = ((api.io.sentry.android.replay.ReplayIntegration) self).P0();
                    o7 = ((api.io.sentry.protocol.SentryId) o7).$toString();
                    o9 = "replayId.toString()";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o9);
                    i7 = api.N8.o.P(o6, o7, i3, i8, o1);
                    if (i7 != 0) { block = 11; continue; }
                case 8:
                    i7 = api.N8.o.y(unfinishedReplayId);
                    i7 = i7 ^ 1;
                    if (i7 == 0) { block = 10; continue; }
                case 9:
                    i6 = api.N8.o.P(o6, unfinishedReplayId, i3, i8, o1);
                    if (i6 != 0) { block = 11; continue; }
                case 10:
                    api.io.sentry.util.FileUtils.a(o5);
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
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).isEnabled;
                    i1 = ((api.java.util.concurrent.atomic.AtomicBoolean) o1).get();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).isRecording;
                    i2 = 1;
                    i1 = ((api.java.util.concurrent.atomic.AtomicBoolean) o1).getAndSet(i2);
                    i2 = 0;
                    o2 = null;
                    o3 = "options";
                    i4 = 0;
                    o4 = null;
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    block = 6; continue;
                case 5:
                    o4 = o1;
                case 6:
                    o1 = ((api.io.sentry.SentryOptions) o4).getLogger();
                    o3 = api.io.sentry.SentryLevel.DEBUG;
                    o4 = "Session replay is already being recorded, not starting a new one";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o1).c(o3, o4, o2);
                    return;
                case 7:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).getRandom();
                    o5 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    o5 = o4;
                case 9:
                    o5 = ((api.io.sentry.SentryOptions) o5).getExperimental();
                    o5 = ((api.io.sentry.ExperimentalOptions) o5).a();
                    o5 = ((api.io.sentry.SentryReplayOptions) o5).j();
                    i1 = api.io.sentry.android.replay.util.Sampling.a(o1, o5);
                    if (i1 != 0) { block = 17; continue; }
                case 10:
                    o5 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    if (o5 != null) { block = 12; continue; }
                case 11:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    o5 = o4;
                case 12:
                    o5 = ((api.io.sentry.SentryOptions) o5).getExperimental();
                    o5 = ((api.io.sentry.ExperimentalOptions) o5).a();
                    i5 = ((api.io.sentry.SentryReplayOptions) o5).o();
                    if (i5 != 0) { block = 17; continue; }
                case 13:
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    if (o1 != null) { block = 15; continue; }
                case 14:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    block = 16; continue;
                case 15:
                    o4 = o1;
                case 16:
                    o1 = ((api.io.sentry.SentryOptions) o4).getLogger();
                    o3 = api.io.sentry.SentryLevel.INFO;
                    o4 = "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o1).c(o3, o4, o2);
                    return;
                case 17:
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) o0).recorderConfigProvider;
                    if (o2 == null) { block = 19; continue; }
                case 18:
                    o5 = api.java.lang.Boolean.FALSE;
                    o2 = ((api.kotlin.jvm.functions.Function1) o2).invoke(o5);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.android.replay.ScreenshotRecorder$s.class);
                    if (o2 != null) { block = 22; continue; }
                case 19:
                    o2 = api.io.sentry.android.replay.ScreenshotRecorder$s.g;
                    o5 = ((api.io.sentry.android.replay.ReplayIntegration) o0).context;
                    o6 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    if (o6 != null) { block = 21; continue; }
                case 20:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    o6 = o4;
                case 21:
                    o6 = ((api.io.sentry.SentryOptions) o6).getExperimental();
                    o6 = ((api.io.sentry.ExperimentalOptions) o6).a();
                    o7 = "options.experimental.sessionReplay";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    o2 = ((api.io.sentry.android.replay.ScreenshotRecorder$a$s$a) o2).b(o5, o6);
                case 22:
                    ((api.io.sentry.android.replay.ReplayIntegration) o0).recorderConfig = o2;
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) o0).replayCaptureStrategyProvider;
                    if (o2 == null) { block = 26; continue; }
                case 23:
                    o5 = api.java.lang.Boolean.valueOf(i1);
                    o2 = ((api.kotlin.jvm.functions.Function1) o2).invoke(o5);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.android.replay.capture.CaptureStrategy.class);
                    if (o2 != null) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    o5 = o2;
                    block = 36; continue;
                case 26:
                    if (i1 == 0) { block = 32; continue; }
                case 27:
                    o1 = api.io.sentry.android.replay.capture.SessionCaptureStrategy.$allocate();
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    o6 = o4;
                    block = 30; continue;
                case 29:
                    o6 = o2;
                case 30:
                    o7 = ((api.io.sentry.android.replay.ReplayIntegration) o0).hub;
                    o8 = ((api.io.sentry.android.replay.ReplayIntegration) o0).dateProvider;
                    o10 = ((api.io.sentry.android.replay.ReplayIntegration) o0).replayCacheProvider;
                    i11 = 8;
                    i12 = 0;
                    o12 = null;
                    i9 = 0;
                    o9 = null;
                    o5 = o1;
                    ((api.io.sentry.android.replay.capture.SessionCaptureStrategy) o5).$init(o6, o7, o8, o9, o10, i11, o12);
                case 31:
                    o2 = o1;
                    block = 25; continue;
                case 32:
                    o1 = api.io.sentry.android.replay.capture.BufferCaptureStrategy.$allocate();
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) o0).options;
                    if (o2 != null) { block = 34; continue; }
                case 33:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    o14 = o4;
                    block = 35; continue;
                case 34:
                    o14 = o2;
                case 35:
                    o15 = ((api.io.sentry.android.replay.ReplayIntegration) o0).hub;
                    o2 = ((api.io.sentry.android.replay.ReplayIntegration) o0).dateProvider;
                    o17 = ((api.io.sentry.android.replay.ReplayIntegration) self).getRandom();
                    o3 = ((api.io.sentry.android.replay.ReplayIntegration) o0).replayCacheProvider;
                    i20 = 16;
                    i21 = 0;
                    o21 = null;
                    i18 = 0;
                    o18 = null;
                    o13 = o1;
                    o16 = o2;
                    o19 = o3;
                    ((api.io.sentry.android.replay.capture.BufferCaptureStrategy) o13).$init(o14, o15, o16, o17, o18, o19, i20, o21);
                    block = 31; continue;
                case 36:
                    ((api.io.sentry.android.replay.ReplayIntegration) o0).captureStrategy = o5;
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).recorderConfig;
                    o2 = "recorderConfig";
                    if (o1 != null) { block = 38; continue; }
                case 37:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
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
                    api.io.sentry.android.replay.capture.CaptureStrategy$b.a(o5, o6, i7, o8, o9, i10, o11);
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) o0).recorder;
                    if (o1 == null) { block = 44; continue; }
                case 40:
                    o3 = ((api.io.sentry.android.replay.ReplayIntegration) o0).recorderConfig;
                    if (o3 != null) { block = 42; continue; }
                case 41:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    block = 43; continue;
                case 42:
                    o4 = o3;
                case 43:
                    ((api.io.sentry.android.replay.Recorder) o1).n0(o4);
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
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isEnabled;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isRecording;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).U0();
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).recorder;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.android.replay.Recorder) o0).stop();
                case 5:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).gestureRecorder;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.android.replay.gestures.a) o0).b();
                case 7:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.io.sentry.android.replay.capture.CaptureStrategy) o0).stop();
                case 9:
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isRecording;
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.io.sentry.android.replay.capture.CaptureStrategy) o0).close();
                case 11:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.replay.ReplayIntegration) self).captureStrategy = o0;
                case 12:
                    return;
            }
        }
    }

    /** v(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void v(Object self, Object hub, Object options) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "hub";
                    api.kotlin.jvm.internal.Intrinsics.g(hub, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.g(options, o0);
                    ((api.io.sentry.android.replay.ReplayIntegration) self).options = options;
                    o0 = ((api.io.sentry.SentryOptions) options).getExperimental();
                    o0 = ((api.io.sentry.ExperimentalOptions) o0).a();
                    i0 = ((api.io.sentry.SentryReplayOptions) o0).n();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryOptions) options).getExperimental();
                    o0 = ((api.io.sentry.ExperimentalOptions) o0).a();
                    i0 = ((api.io.sentry.SentryReplayOptions) o0).o();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    hub = ((api.io.sentry.SentryOptions) options).getLogger();
                    options = api.io.sentry.SentryLevel.INFO;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "Session replay is disabled, no sample rate specified";
                    ((api.io.sentry.ILogger) hub).c(options, o1, o0);
                    return;
                case 3:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).hub = hub;
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).recorderProvider;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.Recorder.class);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.io.sentry.android.replay.WindowRecorder.$allocate();
                    o1 = ((api.io.sentry.android.replay.ReplayIntegration) self).mainLooperHandler;
                    ((api.io.sentry.android.replay.WindowRecorder) o0).$init(options, self, o1);
                case 6:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).recorder = o0;
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).gestureRecorderProvider;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.gestures.a.class);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.io.sentry.android.replay.gestures.a.$allocate();
                    ((api.io.sentry.android.replay.gestures.a) o0).$init(options, self);
                case 9:
                    ((api.io.sentry.android.replay.ReplayIntegration) self).gestureRecorder = o0;
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).isEnabled;
                    i1 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    o0 = ((api.io.sentry.SentryOptions) options).getConnectionStatusProvider();
                    ((api.io.sentry.IConnectionStatusProvider) o0).c(self);
                    hub = ((api.io.sentry.IHub) hub).d();
                    if (hub == null) { block = 11; continue; }
                case 10:
                    ((api.io.sentry.transport.RateLimiter) hub).p(self);
                case 11:
                    try {
                        hub = ((api.io.sentry.android.replay.ReplayIntegration) self).context;
                        ((api.android.content.Context) hub).registerComponentCallbacks(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    hub = caughtError;
                    options = ((api.io.sentry.SentryOptions) options).getLogger();
                    o0 = api.io.sentry.SentryLevel.INFO;
                    o1 = "ComponentCallbacks is not available, orientation changes won\'t be handled by Session replay";
                    ((api.io.sentry.ILogger) options).b(o0, o1, hub);
                case 14:
                    hub = "Replay";
                    api.io.sentry.util.IntegrationUtils.a(hub);
                    hub = api.io.sentry.SentryIntegrationPackageStorage.c();
                    options = "maven:io.sentry:sentry-android-replay";
                    o0 = "7.18.0";
                    ((api.io.sentry.SentryIntegrationPackageStorage) hub).b(options, o0);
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
                    o0 = ((api.io.sentry.android.replay.ReplayIntegration) self).options;
                    i1 = 0;
                    o1 = null;
                    o2 = "options";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o0 = o1;
                case 2:
                    o0 = ((api.io.sentry.SentryOptions) o0).getExecutorService();
                    o3 = "options.executorService";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    o3 = ((api.io.sentry.android.replay.ReplayIntegration) self).options;
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    block = 5; continue;
                case 4:
                    o1 = o3;
                case 5:
                    o2 = api.io.sentry.android.replay.j.$allocate();
                    ((api.io.sentry.android.replay.j) o2).$init(self);
                    o3 = "ReplayIntegration.finalize_previous_replay";
                    api.io.sentry.android.replay.util.Executors.g(o0, o1, o3, o2);
                    return;
            }
        }
    }
}
