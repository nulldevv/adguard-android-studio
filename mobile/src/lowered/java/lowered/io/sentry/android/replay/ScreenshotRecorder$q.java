package lowered.io.sentry.android.replay;

/** ScreenshotRecorder.kt (io.sentry.android.replay.q) */
public final class ScreenshotRecorder$q {
    /** Lio/sentry/android/replay/s; */
    public Object config;
    /** Lio/sentry/q2; */
    public Object options;
    /** Lio/sentry/android/replay/util/i; */
    public Object mainLooperHandler;
    /** Lio/sentry/android/replay/r; */
    public Object screenshotRecorderCallback;
    /** Le7/g; */
    public Object recorder;
    /** Ljava/lang/ref/WeakReference; */
    public Object rootView;
    /** Le7/g; */
    public Object maskingPaint;
    /** Le7/g; */
    public Object singlePixelBitmap;
    /** Le7/g; */
    public Object singlePixelBitmapCanvas;
    /** Le7/g; */
    public Object prescaledMatrix;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object contentChanged;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object isCapturing;
    /** Landroid/graphics/Bitmap; */
    public Object lastScreenshot;

    /** <init>(Lio/sentry/android/replay/s;Lio/sentry/q2;Lio/sentry/android/replay/util/i;Lio/sentry/android/replay/r;)V */
    public static void initialize(Object self, Object config, Object options, Object mainLooperHandler, Object screenshotRecorderCallback) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "config";
        api.kotlin.jvm.internal.Intrinsics.g(config, o0);
        o0 = "options";
        api.kotlin.jvm.internal.Intrinsics.g(options, o0);
        o0 = "mainLooperHandler";
        api.kotlin.jvm.internal.Intrinsics.g(mainLooperHandler, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).config = config;
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).options = options;
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).mainLooperHandler = mainLooperHandler;
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).screenshotRecorderCallback = screenshotRecorderCallback;
        config = api.io.sentry.android.replay.ScreenshotRecorder$e.e;
        config = api.e7.h.b(config);
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).recorder = config;
        config = api.e7.Lazy$k.NONE;
        options = api.io.sentry.android.replay.ScreenshotRecorder$c.e;
        options = api.e7.h.a(config, options);
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).maskingPaint = options;
        options = api.io.sentry.android.replay.ScreenshotRecorder$f.e;
        options = api.e7.h.a(config, options);
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).singlePixelBitmap = options;
        options = api.io.sentry.android.replay.ScreenshotRecorder$g.$allocate();
        ((api.io.sentry.android.replay.ScreenshotRecorder$g) options).$init(self);
        options = api.e7.h.a(config, options);
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).singlePixelBitmapCanvas = options;
        options = api.io.sentry.android.replay.ScreenshotRecorder$d.$allocate();
        ((api.io.sentry.android.replay.ScreenshotRecorder$d) options).$init(self);
        config = api.e7.h.a(config, options);
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).prescaledMatrix = config;
        config = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 0;
        options = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) config).$init(iA2);
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).contentChanged = config;
        config = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) config).$init(iA2);
        ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).isCapturing = config;
        return;
    }

    /** a(Lio/sentry/android/replay/q;Landroid/graphics/Bitmap;Landroid/view/View;I)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        api.io.sentry.android.replay.ScreenshotRecorder$q.j(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Landroid/graphics/Bitmap;Lio/sentry/android/replay/q;Lio/sentry/android/replay/viewhierarchy/b;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.io.sentry.android.replay.ScreenshotRecorder$q.k(arg1, arg2, arg3);
        return;
    }

    /** c(Lio/sentry/android/replay/q;Landroid/view/Window;Landroid/graphics/Bitmap;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.io.sentry.android.replay.ScreenshotRecorder$q.i(arg1, arg2, arg3, arg4);
        return;
    }

    /** d(Lio/sentry/android/replay/q;Landroid/graphics/Bitmap;Landroid/graphics/Rect;)I */
    public static int d(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).m(arg2, arg3);
        return iA0;
    }

    /** e(Lio/sentry/android/replay/q;)Landroid/graphics/Paint; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).getMaskingPaint();
        return arg1;
    }

    /** f(Lio/sentry/android/replay/q;)Landroid/graphics/Bitmap; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).getSinglePixelBitmap();
        return arg1;
    }

    /** i(Lio/sentry/android/replay/q;Landroid/view/Window;Landroid/graphics/Bitmap;Landroid/view/View;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$bitmap";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                case 1:
                    try {
                        o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).contentChanged;
                        i1 = 0;
                        o1 = null;
                        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                        o0 = api.io.sentry.android.replay.o.$allocate();
                        ((api.io.sentry.android.replay.o) o0).$init(arg1, arg3, arg4);
                        arg4 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).mainLooperHandler;
                        arg4 = ((api.io.sentry.android.replay.util.MainLooperHandler) arg4).getHandler();
                        api.android.view.PixelCopy.request(arg2, arg3, o0, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = caughtError;
                    arg1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).options;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg4 = api.io.sentry.SentryLevel.WARNING;
                    o0 = "Failed to capture replay recording";
                    ((api.io.sentry.ILogger) arg1).b(arg4, o0, arg2);
                    ((api.android.graphics.Bitmap) arg3).recycle();
                case 4:
                    return;
            }
        }
    }

    /** j(Lio/sentry/android/replay/q;Landroid/graphics/Bitmap;Landroid/view/View;I)V */
    public static void j(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$bitmap";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).options;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg3 = api.io.sentry.SentryLevel.INFO;
                    oA3 = api.java.lang.Integer.valueOf(arg4);
                    oA3 = new api.java.lang.Object[] {(api.java.lang.Object) oA3};
                    o0 = "Failed to capture replay recording: %d";
                    ((api.io.sentry.ILogger) arg1).c(arg3, o0, oA3);
                    ((api.android.graphics.Bitmap) arg2).recycle();
                    return;
                case 2:
                    oA3 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).contentChanged;
                    arg4 = ((api.java.util.concurrent.atomic.AtomicBoolean) oA3).get();
                    i0 = 0;
                    o0 = null;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).options;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg3 = api.io.sentry.SentryLevel.INFO;
                    oA3 = "Failed to determine view hierarchy, not capturing";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg1).c(arg3, oA3, o0);
                    ((api.android.graphics.Bitmap) arg2).recycle();
                    return;
                case 4:
                    oA3 = api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode.m;
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).options;
                    oA3 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$a) oA3).a(arg3, o1, i0, o2);
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).options;
                    api.io.sentry.android.replay.util.Views$p.f(arg3, oA3, o0);
                    arg3 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).getRecorder();
                    o0 = "recorder";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg1).options;
                    o1 = api.io.sentry.android.replay.p.$allocate();
                    ((api.io.sentry.android.replay.p) o1).$init(arg2, arg1, oA3);
                    arg1 = "screenshot_recorder.mask";
                    api.io.sentry.android.replay.util.Executors.h(arg3, o0, arg1, o1);
                    return;
            }
        }
    }

    /** k(Landroid/graphics/Bitmap;Lio/sentry/android/replay/q;Lio/sentry/android/replay/viewhierarchy/b;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$bitmap";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$viewHierarchy";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o0).$init(arg1);
                    o1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg2).getPrescaledMatrix();
                    ((api.android.graphics.Canvas) o0).setMatrix(o1);
                    o1 = api.io.sentry.android.replay.ScreenshotRecorder$b.$allocate();
                    ((api.io.sentry.android.replay.ScreenshotRecorder$b) o1).$init(arg2, arg1, o0);
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg3).h(o1);
                    arg3 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    i0 = 0;
                    o0 = null;
                    arg3 = ((api.android.graphics.Bitmap) arg1).copy(arg3, i0);
                    o1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg2).screenshotRecorderCallback;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = "screenshot";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o2);
                    ((api.io.sentry.android.replay.ScreenshotRecorder$r) o1).D(arg3);
                case 2:
                    o1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg2).lastScreenshot;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.Bitmap) o1).recycle();
                case 4:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg2).lastScreenshot = arg3;
                    arg2 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) arg2).contentChanged;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg2).set(i0);
                    ((api.android.graphics.Bitmap) arg1).recycle();
                    return;
            }
        }
    }

    /** g(Landroid/view/View;)V */
    public static void g(Object self, Object root) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "root";
                    api.kotlin.jvm.internal.Intrinsics.g(root, o0);
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).rootView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).v(o0);
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).rootView;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.java.lang.ref.Reference) o0).clear();
                case 5:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(root);
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).rootView = o0;
                    root = ((api.android.view.View) root).getViewTreeObserver();
                    if (root == null) { block = 7; continue; }
                case 6:
                    ((api.android.view.ViewTreeObserver) root).addOnDrawListener(self);
                case 7:
                    root = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).contentChanged;
                    i0 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) root).set(i0);
                    return;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).isCapturing;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).options;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "ScreenshotRecorder is paused, not capturing screenshot";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    return;
                case 2:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).contentChanged;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).lastScreenshot;
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i0 = ((api.android.graphics.Bitmap) o0).isRecycled();
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).options;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Content hasn\'t changed, repeating last known frame";
                    o4 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o4);
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).lastScreenshot;
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o2 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).screenshotRecorderCallback;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o3 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o0 = ((api.android.graphics.Bitmap) o0).copy(o3, i1);
                    o1 = "it.copy(ARGB_8888, false)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.io.sentry.android.replay.ScreenshotRecorder$r) o2).D(o0);
                case 8:
                    return;
                case 9:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).rootView;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                case 12:
                    if (o0 == null) { block = 20; continue; }
                case 13:
                    i2 = ((api.android.view.View) o0).getWidth();
                    if (i2 <= 0) { block = 20; continue; }
                case 14:
                    i2 = ((api.android.view.View) o0).getHeight();
                    if (i2 <= 0) { block = 20; continue; }
                case 15:
                    i2 = ((api.android.view.View) o0).isShown();
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    block = 20; continue;
                case 17:
                    o2 = api.io.sentry.android.replay.Windows$y.a(o0);
                    if (o2 != null) { block = 19; continue; }
                case 18:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).options;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Window is invalid, not capturing screenshot";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    return;
                case 19:
                    o1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).config;
                    i1 = ((api.io.sentry.android.replay.ScreenshotRecorder$s) o1).d();
                    o3 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).config;
                    i3 = ((api.io.sentry.android.replay.ScreenshotRecorder$s) o3).c();
                    o4 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o1 = api.android.graphics.Bitmap.createBitmap(i1, i3, o4);
                    o3 = "createBitmap(\n          \u2026onfig.ARGB_8888\n        )";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o3 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).mainLooperHandler;
                    o4 = api.io.sentry.android.replay.n.$allocate();
                    ((api.io.sentry.android.replay.n) o4).$init(self, o2, o1, o0);
                    ((api.io.sentry.android.replay.util.MainLooperHandler) o3).b(o4);
                    return;
                case 20:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).options;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Root view is invalid, not capturing screenshot";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    return;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).rootView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).v(o0);
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).rootView;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.java.lang.ref.Reference) o0).clear();
                case 5:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).lastScreenshot;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.Bitmap) o0).recycle();
                case 7:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).isCapturing;
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).getRecorder();
                    o1 = "recorder";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).options;
                    api.io.sentry.android.replay.util.Executors.d(o0, o1);
                    return;
            }
        }
    }

    /** m(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)I */
    public static int m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, iA1 = 0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init(arg2);
        arg2 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) arg2).$init$2(o0);
        o1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).getPrescaledMatrix();
        ((api.android.graphics.Matrix) o1).mapRect(arg2);
        ((api.android.graphics.RectF) arg2).round(o0);
        arg2 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).getSinglePixelBitmapCanvas();
        o1 = api.android.graphics.Rect.$allocate();
        i2 = 1;
        i3 = 0;
        o3 = null;
        ((api.android.graphics.Rect) o1).$init(i3, i3, i2, i2);
        i2 = 0;
        o2 = null;
        ((api.android.graphics.Canvas) arg2).drawBitmap(arg1, o0, o1, o2);
        arg1 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).getSinglePixelBitmap();
        iA1 = ((api.android.graphics.Bitmap) arg1).getPixel(i3, i3);
        return iA1;
    }

    /** n()Lio/sentry/android/replay/s; */
    public static Object getConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).config;
        return o0;
    }

    /** o()Landroid/graphics/Paint; */
    public static Object getMaskingPaint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).maskingPaint;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.graphics.Paint.class);
        return o0;
    }

    /** onDraw()V */
    public static void onDraw(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).rootView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    i1 = ((api.android.view.View) o0).getWidth();
                    if (i1 <= 0) { block = 9; continue; }
                case 5:
                    i1 = ((api.android.view.View) o0).getHeight();
                    if (i1 <= 0) { block = 9; continue; }
                case 6:
                    i0 = ((api.android.view.View) o0).isShown();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).contentChanged;
                    i1 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    return;
                case 9:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).options;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Root view is invalid, not capturing screenshot";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    return;
            }
        }
    }

    /** p()Landroid/graphics/Matrix; */
    public static Object getPrescaledMatrix(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).prescaledMatrix;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.graphics.Matrix.class);
        return o0;
    }

    /** q()Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object getRecorder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).recorder;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledExecutorService.class);
        return o0;
    }

    /** r()Landroid/graphics/Bitmap; */
    public static Object getSinglePixelBitmap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).singlePixelBitmap;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.graphics.Bitmap.class);
        return o0;
    }

    /** s()Landroid/graphics/Canvas; */
    public static Object getSinglePixelBitmapCanvas(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).singlePixelBitmapCanvas;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.graphics.Canvas.class);
        return o0;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).isCapturing;
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).rootView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).v(o0);
                    return;
            }
        }
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).rootView;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.android.view.View) o0).getViewTreeObserver();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.ViewTreeObserver) o0).addOnDrawListener(self);
                case 4:
                    o0 = ((api.io.sentry.android.replay.ScreenshotRecorder$q) self).isCapturing;
                    i1 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    return;
            }
        }
    }

    /** v(Landroid/view/View;)V */
    public static void v(Object self, Object root) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (root == null) { block = 3; continue; }
                case 1:
                    root = ((api.android.view.View) root).getViewTreeObserver();
                    if (root == null) { block = 3; continue; }
                case 2:
                    ((api.android.view.ViewTreeObserver) root).removeOnDrawListener(self);
                case 3:
                    return;
            }
        }
    }
}
