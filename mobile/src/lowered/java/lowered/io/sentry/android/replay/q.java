package lowered.io.sentry.android.replay;

/** io.sentry.android.replay.q */
public final class q {
    /** Lio/sentry/android/replay/s; */
    public Object e;
    /** Lio/sentry/q2; */
    public Object i;
    /** Lio/sentry/android/replay/util/i; */
    public Object j;
    /** Lio/sentry/android/replay/r; */
    public Object k;
    /** Le7/g; */
    public Object l;
    /** Ljava/lang/ref/WeakReference; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object o;
    /** Le7/g; */
    public Object p;
    /** Le7/g; */
    public Object q;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object r;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object s;
    /** Landroid/graphics/Bitmap; */
    public Object t;

    /** <init>(Lio/sentry/android/replay/s;Lio/sentry/q2;Lio/sentry/android/replay/util/i;Lio/sentry/android/replay/r;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "config";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "options";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "mainLooperHandler";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.q) self).e = arg1;
        ((api.io.sentry.android.replay.q) self).i = arg2;
        ((api.io.sentry.android.replay.q) self).j = arg3;
        ((api.io.sentry.android.replay.q) self).k = arg4;
        arg1 = api.io.sentry.android.replay.q$e.e;
        arg1 = api.e7.h.b(arg1);
        ((api.io.sentry.android.replay.q) self).l = arg1;
        arg1 = api.e7.k.NONE;
        arg2 = api.io.sentry.android.replay.q$c.e;
        arg2 = api.e7.h.a(arg1, arg2);
        ((api.io.sentry.android.replay.q) self).n = arg2;
        arg2 = api.io.sentry.android.replay.q$f.e;
        arg2 = api.e7.h.a(arg1, arg2);
        ((api.io.sentry.android.replay.q) self).o = arg2;
        arg2 = api.io.sentry.android.replay.q$g.$allocate();
        ((api.io.sentry.android.replay.q$g) arg2).$init(self);
        arg2 = api.e7.h.a(arg1, arg2);
        ((api.io.sentry.android.replay.q) self).p = arg2;
        arg2 = api.io.sentry.android.replay.q$d.$allocate();
        ((api.io.sentry.android.replay.q$d) arg2).$init(self);
        arg1 = api.e7.h.a(arg1, arg2);
        ((api.io.sentry.android.replay.q) self).q = arg1;
        arg1 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 0;
        arg2 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).$init(iA2);
        ((api.io.sentry.android.replay.q) self).r = arg1;
        arg1 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).$init(iA2);
        ((api.io.sentry.android.replay.q) self).s = arg1;
        return;
    }

    /** a(Lio/sentry/android/replay/q;Landroid/graphics/Bitmap;Landroid/view/View;I)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        api.io.sentry.android.replay.q.j(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Landroid/graphics/Bitmap;Lio/sentry/android/replay/q;Lio/sentry/android/replay/viewhierarchy/b;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.io.sentry.android.replay.q.k(arg1, arg2, arg3);
        return;
    }

    /** c(Lio/sentry/android/replay/q;Landroid/view/Window;Landroid/graphics/Bitmap;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.io.sentry.android.replay.q.i(arg1, arg2, arg3, arg4);
        return;
    }

    /** d(Lio/sentry/android/replay/q;Landroid/graphics/Bitmap;Landroid/graphics/Rect;)I */
    public static int d(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.android.replay.q) arg1).m(arg2, arg3);
        return iA0;
    }

    /** e(Lio/sentry/android/replay/q;)Landroid/graphics/Paint; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.q) arg1).o();
        return arg1;
    }

    /** f(Lio/sentry/android/replay/q;)Landroid/graphics/Bitmap; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.replay.q) arg1).r();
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$bitmap";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                case 1:
                    try {
                        o0 = ((api.io.sentry.android.replay.q) arg1).r;
                        i1 = 0;
                        o1 = null;
                        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                        o0 = api.io.sentry.android.replay.o.$allocate();
                        ((api.io.sentry.android.replay.o) o0).$init(arg1, arg3, arg4);
                        arg4 = ((api.io.sentry.android.replay.q) arg1).j;
                        arg4 = ((api.io.sentry.android.replay.util.i) arg4).a();
                        api.android.view.PixelCopy.request(arg2, arg3, o0, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = caughtError;
                    arg1 = ((api.io.sentry.android.replay.q) arg1).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg4 = api.io.sentry.h2.WARNING;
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$bitmap";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.replay.q) arg1).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg3 = api.io.sentry.h2.INFO;
                    oA3 = api.java.lang.Integer.valueOf(arg4);
                    oA3 = new api.java.lang.Object[] {(api.java.lang.Object) oA3};
                    o0 = "Failed to capture replay recording: %d";
                    ((api.io.sentry.ILogger) arg1).c(arg3, o0, oA3);
                    ((api.android.graphics.Bitmap) arg2).recycle();
                    return;
                case 2:
                    oA3 = ((api.io.sentry.android.replay.q) arg1).r;
                    arg4 = ((api.java.util.concurrent.atomic.AtomicBoolean) oA3).get();
                    i0 = 0;
                    o0 = null;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.android.replay.q) arg1).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg3 = api.io.sentry.h2.INFO;
                    oA3 = "Failed to determine view hierarchy, not capturing";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg1).c(arg3, oA3, o0);
                    ((api.android.graphics.Bitmap) arg2).recycle();
                    return;
                case 4:
                    oA3 = api.io.sentry.android.replay.viewhierarchy.b.m;
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.io.sentry.android.replay.q) arg1).i;
                    oA3 = ((api.io.sentry.android.replay.viewhierarchy.b$a) oA3).a(arg3, o1, i0, o2);
                    o0 = ((api.io.sentry.android.replay.q) arg1).i;
                    api.io.sentry.android.replay.util.p.f(arg3, oA3, o0);
                    arg3 = ((api.io.sentry.android.replay.q) arg1).q();
                    o0 = "recorder";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = ((api.io.sentry.android.replay.q) arg1).i;
                    o1 = api.io.sentry.android.replay.p.$allocate();
                    ((api.io.sentry.android.replay.p) o1).$init(arg2, arg1, oA3);
                    arg1 = "screenshot_recorder.mask";
                    api.io.sentry.android.replay.util.g.h(arg3, o0, arg1, o1);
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "$viewHierarchy";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o0).$init(arg1);
                    o1 = ((api.io.sentry.android.replay.q) arg2).p();
                    ((api.android.graphics.Canvas) o0).setMatrix(o1);
                    o1 = api.io.sentry.android.replay.q$b.$allocate();
                    ((api.io.sentry.android.replay.q$b) o1).$init(arg2, arg1, o0);
                    ((api.io.sentry.android.replay.viewhierarchy.b) arg3).h(o1);
                    arg3 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    i0 = 0;
                    o0 = null;
                    arg3 = ((api.android.graphics.Bitmap) arg1).copy(arg3, i0);
                    o1 = ((api.io.sentry.android.replay.q) arg2).k;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = "screenshot";
                    api.kotlin.jvm.internal.p.f(arg3, o2);
                    ((api.io.sentry.android.replay.r) o1).D(arg3);
                case 2:
                    o1 = ((api.io.sentry.android.replay.q) arg2).t;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.Bitmap) o1).recycle();
                case 4:
                    ((api.io.sentry.android.replay.q) arg2).t = arg3;
                    arg2 = ((api.io.sentry.android.replay.q) arg2).r;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg2).set(i0);
                    ((api.android.graphics.Bitmap) arg1).recycle();
                    return;
            }
        }
    }

    /** g(Landroid/view/View;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "root";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.io.sentry.android.replay.q) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.io.sentry.android.replay.q) self).v(o0);
                    o0 = ((api.io.sentry.android.replay.q) self).m;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.java.lang.ref.Reference) o0).clear();
                case 5:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.io.sentry.android.replay.q) self).m = o0;
                    arg1 = ((api.android.view.View) arg1).getViewTreeObserver();
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    ((api.android.view.ViewTreeObserver) arg1).addOnDrawListener(self);
                case 7:
                    arg1 = ((api.io.sentry.android.replay.q) self).r;
                    i0 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).set(i0);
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
                    o0 = ((api.io.sentry.android.replay.q) self).s;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.q) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o2 = api.io.sentry.h2.DEBUG;
                    o3 = "ScreenshotRecorder is paused, not capturing screenshot";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    return;
                case 2:
                    o0 = ((api.io.sentry.android.replay.q) self).r;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.replay.q) self).t;
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    api.kotlin.jvm.internal.p.d(o0);
                    i0 = ((api.android.graphics.Bitmap) o0).isRecycled();
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.io.sentry.android.replay.q) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o2 = api.io.sentry.h2.DEBUG;
                    o3 = "Content hasn\'t changed, repeating last known frame";
                    o4 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o4);
                    o0 = ((api.io.sentry.android.replay.q) self).t;
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o2 = ((api.io.sentry.android.replay.q) self).k;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o3 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o0 = ((api.android.graphics.Bitmap) o0).copy(o3, i1);
                    o1 = "it.copy(ARGB_8888, false)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.io.sentry.android.replay.r) o2).D(o0);
                case 8:
                    return;
                case 9:
                    o0 = ((api.io.sentry.android.replay.q) self).m;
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
                    o2 = api.io.sentry.android.replay.y.a(o0);
                    if (o2 != null) { block = 19; continue; }
                case 18:
                    o0 = ((api.io.sentry.android.replay.q) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o2 = api.io.sentry.h2.DEBUG;
                    o3 = "Window is invalid, not capturing screenshot";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    return;
                case 19:
                    o1 = ((api.io.sentry.android.replay.q) self).e;
                    i1 = ((api.io.sentry.android.replay.s) o1).d();
                    o3 = ((api.io.sentry.android.replay.q) self).e;
                    i3 = ((api.io.sentry.android.replay.s) o3).c();
                    o4 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o1 = api.android.graphics.Bitmap.createBitmap(i1, i3, o4);
                    o3 = "createBitmap(\n          \u2026onfig.ARGB_8888\n        )";
                    api.kotlin.jvm.internal.p.f(o1, o3);
                    o3 = ((api.io.sentry.android.replay.q) self).j;
                    o4 = api.io.sentry.android.replay.n.$allocate();
                    ((api.io.sentry.android.replay.n) o4).$init(self, o2, o1, o0);
                    ((api.io.sentry.android.replay.util.i) o3).b(o4);
                    return;
                case 20:
                    o0 = ((api.io.sentry.android.replay.q) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o2 = api.io.sentry.h2.DEBUG;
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
                    o0 = ((api.io.sentry.android.replay.q) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.io.sentry.android.replay.q) self).v(o0);
                    o0 = ((api.io.sentry.android.replay.q) self).m;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.java.lang.ref.Reference) o0).clear();
                case 5:
                    o0 = ((api.io.sentry.android.replay.q) self).t;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.Bitmap) o0).recycle();
                case 7:
                    o0 = ((api.io.sentry.android.replay.q) self).s;
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    o0 = ((api.io.sentry.android.replay.q) self).q();
                    o1 = "recorder";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = ((api.io.sentry.android.replay.q) self).i;
                    api.io.sentry.android.replay.util.g.d(o0, o1);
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
        o1 = ((api.io.sentry.android.replay.q) self).p();
        ((api.android.graphics.Matrix) o1).mapRect(arg2);
        ((api.android.graphics.RectF) arg2).round(o0);
        arg2 = ((api.io.sentry.android.replay.q) self).s();
        o1 = api.android.graphics.Rect.$allocate();
        i2 = 1;
        i3 = 0;
        o3 = null;
        ((api.android.graphics.Rect) o1).$init(i3, i3, i2, i2);
        i2 = 0;
        o2 = null;
        ((api.android.graphics.Canvas) arg2).drawBitmap(arg1, o0, o1, o2);
        arg1 = ((api.io.sentry.android.replay.q) self).r();
        iA1 = ((api.android.graphics.Bitmap) arg1).getPixel(i3, i3);
        return iA1;
    }

    /** n()Lio/sentry/android/replay/s; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.q) self).e;
        return o0;
    }

    /** o()Landroid/graphics/Paint; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.q) self).n;
        o0 = ((api.e7.g) o0).getValue();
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
                    o0 = ((api.io.sentry.android.replay.q) self).m;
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
                    o0 = ((api.io.sentry.android.replay.q) self).r;
                    i1 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    return;
                case 9:
                    o0 = ((api.io.sentry.android.replay.q) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.DEBUG;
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
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.q) self).q;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.graphics.Matrix.class);
        return o0;
    }

    /** q()Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.q) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledExecutorService.class);
        return o0;
    }

    /** r()Landroid/graphics/Bitmap; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.q) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.graphics.Bitmap.class);
        return o0;
    }

    /** s()Landroid/graphics/Canvas; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.q) self).p;
        o0 = ((api.e7.g) o0).getValue();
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
                    o0 = ((api.io.sentry.android.replay.q) self).s;
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    o0 = ((api.io.sentry.android.replay.q) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.io.sentry.android.replay.q) self).v(o0);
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
                    o0 = ((api.io.sentry.android.replay.q) self).m;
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
                    o0 = ((api.io.sentry.android.replay.q) self).s;
                    i1 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    return;
            }
        }
    }

    /** v(Landroid/view/View;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getViewTreeObserver();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.view.ViewTreeObserver) arg1).removeOnDrawListener(self);
                case 3:
                    return;
            }
        }
    }
}
