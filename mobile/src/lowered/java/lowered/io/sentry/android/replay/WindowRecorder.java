package lowered.io.sentry.android.replay;

/** WindowRecorder.kt (io.sentry.android.replay.w) */
public final class WindowRecorder {
    /** Lio/sentry/android/replay/w$a; */
    public static Object p;
    /** Lio/sentry/q2; */
    public Object options;
    /** Lio/sentry/android/replay/r; */
    public Object screenshotRecorderCallback;
    /** Lio/sentry/android/replay/util/i; */
    public Object mainLooperHandler;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object isRecording;
    /** Ljava/util/ArrayList; */
    public Object rootViews;
    /** Lio/sentry/android/replay/q; */
    public Object recorder;
    /** Ljava/util/concurrent/ScheduledFuture; */
    public Object capturingTask;
    /** Le7/g; */
    public Object capturer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.io.sentry.android.replay.WindowRecorder$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.WindowRecorder$a) o0).$init(o1);
        api.io.sentry.android.replay.WindowRecorder.p = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/android/replay/r;Lio/sentry/android/replay/util/i;)V */
    public static void initialize(Object self, Object options, Object screenshotRecorderCallback, Object mainLooperHandler) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "options";
        api.kotlin.jvm.internal.Intrinsics.g(options, o0);
        o0 = "mainLooperHandler";
        api.kotlin.jvm.internal.Intrinsics.g(mainLooperHandler, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.WindowRecorder) self).options = options;
        ((api.io.sentry.android.replay.WindowRecorder) self).screenshotRecorderCallback = screenshotRecorderCallback;
        ((api.io.sentry.android.replay.WindowRecorder) self).mainLooperHandler = mainLooperHandler;
        options = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 0;
        screenshotRecorderCallback = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) options).$init(iA2);
        ((api.io.sentry.android.replay.WindowRecorder) self).isRecording = options;
        options = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) options).$init();
        ((api.io.sentry.android.replay.WindowRecorder) self).rootViews = options;
        options = api.io.sentry.android.replay.WindowRecorder$c.e;
        options = api.e7.h.b(options);
        ((api.io.sentry.android.replay.WindowRecorder) self).capturer = options;
        return;
    }

    /** i(Lio/sentry/android/replay/w;)V */
    public static void i(Object arg1) throws Throwable {
        api.io.sentry.android.replay.WindowRecorder.p(arg1);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.io.sentry.android.replay.WindowRecorder) arg1).recorder;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).h();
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
                    o0 = ((api.io.sentry.android.replay.WindowRecorder) self).recorder;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) o0).t();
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
                    o0 = ((api.io.sentry.android.replay.WindowRecorder) self).recorder;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) o0).u();
                case 2:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.io.sentry.android.replay.WindowRecorder) self).stop();
        o0 = ((api.io.sentry.android.replay.WindowRecorder) self).getCapturer();
        o1 = "capturer";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = ((api.io.sentry.android.replay.WindowRecorder) self).options;
        api.io.sentry.android.replay.util.Executors.d(o0, o1);
        return;
    }

    /** f(Landroid/view/View;Z)V */
    public static void f(Object self, Object root, int added) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "root";
                    api.kotlin.jvm.internal.Intrinsics.g(root, o0);
                    if (added == 0) { block = 3; continue; }
                case 1:
                    oA2 = ((api.io.sentry.android.replay.WindowRecorder) self).rootViews;
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(root);
                    ((api.java.util.ArrayList) oA2).add(o0);
                    oA2 = ((api.io.sentry.android.replay.WindowRecorder) self).recorder;
                    if (oA2 == null) { block = 12; continue; }
                case 2:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) oA2).g(root);
                    block = 12; continue;
                case 3:
                    oA2 = ((api.io.sentry.android.replay.WindowRecorder) self).recorder;
                    if (oA2 == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) oA2).v(root);
                case 5:
                    oA2 = ((api.io.sentry.android.replay.WindowRecorder) self).rootViews;
                    o0 = api.io.sentry.android.replay.WindowRecorder$d.$allocate();
                    ((api.io.sentry.android.replay.WindowRecorder$d) o0).$init(root);
                    api.f7.q.I(oA2, o0);
                    oA2 = ((api.io.sentry.android.replay.WindowRecorder) self).rootViews;
                    oA2 = api.f7.q.y0(oA2);
                    oA2 = bridge.Runtime.cast(oA2, api.java.lang.ref.WeakReference.class);
                    if (oA2 == null) { block = 7; continue; }
                case 6:
                    oA2 = ((api.java.lang.ref.Reference) oA2).get();
                    oA2 = bridge.Runtime.cast(oA2, api.android.view.View.class);
                    block = 8; continue;
                case 7:
                    added = 0;
                    oA2 = null;
                case 8:
                    if (oA2 == null) { block = 12; continue; }
                case 9:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(root, oA2);
                    if (iA1 != 0) { block = 12; continue; }
                case 10:
                    root = ((api.io.sentry.android.replay.WindowRecorder) self).recorder;
                    if (root == null) { block = 12; continue; }
                case 11:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) root).g(oA2);
                case 12:
                    return;
            }
        }
    }

    /** n()Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object getCapturer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.WindowRecorder) self).capturer;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledExecutorService.class);
        return o0;
    }

    /** n0(Lio/sentry/android/replay/s;)V */
    public static void n0(Object self, Object recorderConfig) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recorderConfig";
                    api.kotlin.jvm.internal.Intrinsics.g(recorderConfig, o0);
                    o0 = ((api.io.sentry.android.replay.WindowRecorder) self).isRecording;
                    i1 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).getAndSet(i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.android.replay.ScreenshotRecorder$q.$allocate();
                    o1 = ((api.io.sentry.android.replay.WindowRecorder) self).options;
                    o2 = ((api.io.sentry.android.replay.WindowRecorder) self).mainLooperHandler;
                    o3 = ((api.io.sentry.android.replay.WindowRecorder) self).screenshotRecorderCallback;
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) o0).$init(recorderConfig, o1, o2, o3);
                    ((api.io.sentry.android.replay.WindowRecorder) self).recorder = o0;
                    o4 = ((api.io.sentry.android.replay.WindowRecorder) self).getCapturer();
                    o0 = "capturer";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    o5 = ((api.io.sentry.android.replay.WindowRecorder) self).options;
                    iA1 = ((api.io.sentry.android.replay.ScreenshotRecorder$s) recorderConfig).b();
                    l0 = (long) iA1;
                    l2 = 1000L;
                    l9 = l2 / l0;
                    o11 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    o12 = api.io.sentry.android.replay.v.$allocate();
                    ((api.io.sentry.android.replay.v) o12).$init(self);
                    o6 = "WindowRecorder.capture";
                    l7 = 100L;
                    recorderConfig = api.io.sentry.android.replay.util.Executors.e(o4, o5, o6, l7, l9, o11, o12);
                    ((api.io.sentry.android.replay.WindowRecorder) self).capturingTask = recorderConfig;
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
                    o0 = ((api.io.sentry.android.replay.WindowRecorder) self).rootViews;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.io.sentry.android.replay.WindowRecorder) self).recorder;
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) o2).v(o1);
                    block = 1; continue;
                case 4:
                    o0 = ((api.io.sentry.android.replay.WindowRecorder) self).recorder;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) o0).l();
                case 6:
                    o0 = ((api.io.sentry.android.replay.WindowRecorder) self).rootViews;
                    ((api.java.util.ArrayList) o0).clear();
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.replay.WindowRecorder) self).recorder = o0;
                    o1 = ((api.io.sentry.android.replay.WindowRecorder) self).capturingTask;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    ((api.java.util.concurrent.Future) o1).cancel(i2);
                case 8:
                    ((api.io.sentry.android.replay.WindowRecorder) self).capturingTask = o0;
                    o0 = ((api.io.sentry.android.replay.WindowRecorder) self).isRecording;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i2);
                    return;
            }
        }
    }
}
