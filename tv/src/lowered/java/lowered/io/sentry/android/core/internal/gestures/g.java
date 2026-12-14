package lowered.io.sentry.android.core.internal.gestures;

/** io.sentry.android.core.internal.gestures.g */
public final class g {
    /** Ljava/lang/ref/WeakReference; */
    public Object a;
    /** Lio/sentry/O; */
    public Object b;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object c;
    /** Lio/sentry/internal/gestures/b; */
    public Object d;
    /** Lio/sentry/b0; */
    public Object e;
    /** Lio/sentry/android/core/internal/gestures/g$b; */
    public Object f;
    /** Lio/sentry/android/core/internal/gestures/g$c; */
    public Object g;

    /** <init>(Landroid/app/Activity;Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.internal.gestures.g) self).d = o0;
        ((api.io.sentry.android.core.internal.gestures.g) self).e = o0;
        o1 = api.io.sentry.android.core.internal.gestures.g$b.Unknown;
        ((api.io.sentry.android.core.internal.gestures.g) self).f = o1;
        o1 = api.io.sentry.android.core.internal.gestures.g$c.$allocate();
        ((api.io.sentry.android.core.internal.gestures.g$c) o1).$init(o0);
        ((api.io.sentry.android.core.internal.gestures.g) self).g = o1;
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        ((api.io.sentry.android.core.internal.gestures.g) self).a = o0;
        ((api.io.sentry.android.core.internal.gestures.g) self).b = arg2;
        ((api.io.sentry.android.core.internal.gestures.g) self).c = arg3;
        return;
    }

    /** a(Lio/sentry/android/core/internal/gestures/g;Lio/sentry/b0;Lio/sentry/V;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.internal.gestures.g) arg1).m(arg2, arg3);
        return;
    }

    /** b(Lio/sentry/android/core/internal/gestures/g;Lio/sentry/V;Lio/sentry/b0;Lio/sentry/b0;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.io.sentry.android.core.internal.gestures.g) arg1).k(arg2, arg3, arg4);
        return;
    }

    /** c(Lio/sentry/android/core/internal/gestures/g;Lio/sentry/V;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.internal.gestures.g) arg1).n(arg2);
        return;
    }

    /** d(Lio/sentry/android/core/internal/gestures/g;Lio/sentry/V;Lio/sentry/b0;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.internal.gestures.g) arg1).l(arg2, arg3);
        return;
    }

    /** j(Lio/sentry/android/core/internal/gestures/g$b;)Ljava/lang/String; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.internal.gestures.g$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA0 == i0) { block = 4; continue; }
                case 3:
                    arg1 = "unknown";
                    block = 7; continue;
                case 4:
                    arg1 = "swipe";
                    block = 7; continue;
                case 5:
                    arg1 = "scroll";
                    block = 7; continue;
                case 6:
                    arg1 = "click";
                case 7:
                    return arg1;
            }
        }
    }

    /** e(Lio/sentry/internal/gestures/b;Lio/sentry/android/core/internal/gestures/g$b;Ljava/util/Map;Landroid/view/MotionEvent;)V */
    public static void e(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    i0 = ((api.io.sentry.q2) o0).isEnableUserInteractionBreadcrumbs();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.io.sentry.android.core.internal.gestures.g.j(arg2);
                    o0 = api.io.sentry.C.$allocate();
                    ((api.io.sentry.C) o0).$init();
                    o1 = "android:motionEvent";
                    ((api.io.sentry.C) o0).k(o1, arg4);
                    arg4 = ((api.io.sentry.internal.gestures.b) arg1).f();
                    o1 = "android:view";
                    ((api.io.sentry.C) o0).k(o1, arg4);
                    arg4 = ((api.io.sentry.android.core.internal.gestures.g) self).b;
                    o1 = ((api.io.sentry.internal.gestures.b) arg1).d();
                    o2 = ((api.io.sentry.internal.gestures.b) arg1).a();
                    arg1 = ((api.io.sentry.internal.gestures.b) arg1).e();
                    arg1 = api.io.sentry.e.s(arg2, o1, o2, arg1, arg3);
                    ((api.io.sentry.O) arg4).h(arg1, o0);
                    return;
            }
        }
    }

    /** f(Lio/sentry/V;Lio/sentry/b0;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.internal.gestures.e.$allocate();
        ((api.io.sentry.android.core.internal.gestures.e) o0).$init(self, arg1, arg2);
        ((api.io.sentry.V) arg1).w(o0);
        return;
    }

    /** g(Lio/sentry/V;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.internal.gestures.f.$allocate();
        ((api.io.sentry.android.core.internal.gestures.f) o0).$init(self, arg1);
        ((api.io.sentry.V) arg1).w(o0);
        return;
    }

    /** h(Ljava/lang/String;)Landroid/view/View; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).a;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = ". No breadcrumb captured.";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o4 = api.io.sentry.h2.DEBUG;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Activity is null in ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(arg1);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) o5).$toString();
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o0).c(o4, arg1, o2);
                    return o1;
                case 2:
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o4 = api.io.sentry.h2.DEBUG;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Window is null in ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(arg1);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) o5).$toString();
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o0).c(o4, arg1, o2);
                    return o1;
                case 4:
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o4 = api.io.sentry.h2.DEBUG;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "DecorView is null in ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(arg1);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) o5).$toString();
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o0).c(o4, arg1, o2);
                    return o1;
                case 6:
                    return o0;
            }
        }
    }

    /** i(Landroid/app/Activity;)Ljava/lang/String; */
    public static Object i(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.java.lang.Class) arg1).getSimpleName();
        return arg1;
    }

    /** k(Lio/sentry/V;Lio/sentry/b0;Lio/sentry/b0;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.V) arg1).x(arg2);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg3 = api.io.sentry.h2.DEBUG;
                    arg2 = ((api.io.sentry.b0) arg2).getName();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    o0 = "Transaction \'%s\' won\'t be bound to the Scope since there\'s one already in there.";
                    ((api.io.sentry.ILogger) arg1).c(arg3, o0, arg2);
                case 3:
                    return;
            }
        }
    }

    /** l(Lio/sentry/V;Lio/sentry/b0;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).e;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.V) arg1).e();
                case 2:
                    return;
            }
        }
    }

    /** m(Lio/sentry/b0;Lio/sentry/V;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.internal.gestures.g) self).f(arg2, arg1);
        return;
    }

    /** n(Lio/sentry/V;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.core.internal.gestures.g) self).g(arg1);
        return;
    }

    /** o(Landroid/view/MotionEvent;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onUp";
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).h(o0);
                    o1 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    o1 = api.io.sentry.android.core.internal.gestures.g$c.a(o1);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    o0 = api.io.sentry.android.core.internal.gestures.g$c.b(o0);
                    o2 = api.io.sentry.android.core.internal.gestures.g$b.Unknown;
                    if (o0 != o2) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    o0 = api.io.sentry.h2.DEBUG;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Unable to define scroll type. No breadcrumb captured.";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    return;
                case 5:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    o0 = api.io.sentry.android.core.internal.gestures.g$c.d(o0, arg1);
                    o2 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    o2 = api.io.sentry.android.core.internal.gestures.g$c.b(o2);
                    o3 = "direction";
                    o0 = api.java.util.Collections.singletonMap(o3, o0);
                    ((api.io.sentry.android.core.internal.gestures.g) self).e(o1, o2, o0, arg1);
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    arg1 = api.io.sentry.android.core.internal.gestures.g$c.b(arg1);
                    ((api.io.sentry.android.core.internal.gestures.g) self).p(o1, arg1);
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    api.io.sentry.android.core.internal.gestures.g$c.e(arg1);
                case 6:
                    return;
            }
        }
    }

    /** onDown(Landroid/view/MotionEvent;)Z */
    public static int onDown(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    api.io.sentry.android.core.internal.gestures.g$c.e(o1);
                    o1 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    api.io.sentry.android.core.internal.gestures.g$c.f(o1, Float.intBitsToFloat(i2));
                    o1 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    api.io.sentry.android.core.internal.gestures.g$c.g(o1, Float.intBitsToFloat(iA1));
                    return i0;
            }
        }
    }

    /** onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z */
    public static int onFling(Object self, Object arg1, Object arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int iA1 = 0;
        arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
        arg2 = api.io.sentry.android.core.internal.gestures.g$b.Swipe;
        api.io.sentry.android.core.internal.gestures.g$c.c(arg1, arg2);
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** onLongPress(Landroid/view/MotionEvent;)V */
    public static void onLongPress(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z */
    public static int onScroll(Object self, Object arg1, Object arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, oA3 = null, oA4 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "onScroll";
                    arg2 = ((api.io.sentry.android.core.internal.gestures.g) self).h(arg2);
                    bits3 = 0;
                    oA3 = null;
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    oA4 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    oA4 = api.io.sentry.android.core.internal.gestures.g$c.b(oA4);
                    o0 = api.io.sentry.android.core.internal.gestures.g$b.Unknown;
                    if (oA4 != o0) { block = 7; continue; }
                case 4:
                    oA4 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    o1 = api.io.sentry.internal.gestures.b$a.SCROLLABLE;
                    arg1 = api.io.sentry.android.core.internal.gestures.i.a(oA4, arg2, Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1), o1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.DEBUG;
                    oA4 = "Unable to find scroll target. No breadcrumb captured.";
                    o0 = new api.java.lang.Object[bits3];
                    ((api.io.sentry.ILogger) arg1).c(arg2, oA4, o0);
                    return bits3;
                case 6:
                    arg2 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    arg2 = ((api.io.sentry.q2) arg2).getLogger();
                    oA4 = api.io.sentry.h2.DEBUG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Scroll target found: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.io.sentry.internal.gestures.b) arg1).b();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = new api.java.lang.Object[bits3];
                    ((api.io.sentry.ILogger) arg2).c(oA4, o0, o1);
                    arg2 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    api.io.sentry.android.core.internal.gestures.g$c.h(arg2, arg1);
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).g;
                    arg2 = api.io.sentry.android.core.internal.gestures.g$b.Scroll;
                    api.io.sentry.android.core.internal.gestures.g$c.c(arg1, arg2);
                case 7:
                    return bits3;
            }
        }
    }

    /** onShowPress(Landroid/view/MotionEvent;)V */
    public static void onShowPress(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onSingleTapUp(Landroid/view/MotionEvent;)Z */
    public static int onSingleTapUp(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onSingleTapUp";
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).h(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o2 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    o5 = api.io.sentry.internal.gestures.b$a.CLICKABLE;
                    o0 = api.io.sentry.android.core.internal.gestures.i.a(o2, o0, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), o5);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    o0 = api.io.sentry.h2.DEBUG;
                    o2 = "Unable to find click target. No breadcrumb captured.";
                    o3 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o3);
                    return i1;
                case 5:
                    o2 = api.io.sentry.android.core.internal.gestures.g$b.Click;
                    o3 = api.java.util.Collections.emptyMap();
                    ((api.io.sentry.android.core.internal.gestures.g) self).e(o0, o2, o3, arg1);
                    ((api.io.sentry.android.core.internal.gestures.g) self).p(o0, o2);
                case 6:
                    return i1;
            }
        }
    }

    /** p(Lio/sentry/internal/gestures/b;Lio/sentry/android/core/internal/gestures/g$b;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).f;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg2 != o0) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).d;
                    i0 = ((api.io.sentry.internal.gestures.b) arg1).$equals(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = i2;
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    o3 = api.io.sentry.android.core.internal.gestures.g$b.Click;
                    if (arg2 != o3) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i0 = i2;
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    o3 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    i3 = ((api.io.sentry.q2) o3).isTracingEnabled();
                    if (i3 == 0) { block = 22; continue; }
                case 10:
                    o3 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    i3 = ((api.io.sentry.q2) o3).isEnableUserInteractionTracing();
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 22; continue;
                case 12:
                    o3 = ((api.io.sentry.android.core.internal.gestures.g) self).a;
                    o3 = ((api.java.lang.ref.Reference) o3).get();
                    o3 = bridge.Runtime.cast(o3, api.android.app.Activity.class);
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.DEBUG;
                    o0 = "Activity is null, no transaction captured.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, o1);
                    return;
                case 14:
                    o4 = ((api.io.sentry.internal.gestures.b) arg1).b();
                    o5 = ((api.io.sentry.android.core.internal.gestures.g) self).e;
                    if (o5 == null) { block = 21; continue; }
                case 15:
                    if (i0 != 0) { block = 20; continue; }
                case 16:
                    i0 = ((api.io.sentry.a0) o5).d();
                    if (i0 != 0) { block = 20; continue; }
                case 17:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.DEBUG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "The view with id: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o2 = " already has an ongoing transaction assigned. Rescheduling finish";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, o1);
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    arg1 = ((api.io.sentry.q2) arg1).getIdleTimeout();
                    if (arg1 == null) { block = 19; continue; }
                case 18:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).e;
                    ((api.io.sentry.b0) arg1).p();
                case 19:
                    return;
                case 20:
                    o0 = api.io.sentry.P2.OK;
                    ((api.io.sentry.android.core.internal.gestures.g) self).q(o0);
                case 21:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.io.sentry.android.core.internal.gestures.g) self).i(o3);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ".";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "ui.action.";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = api.io.sentry.android.core.internal.gestures.g.j(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o3 = api.io.sentry.a3.$allocate();
                    ((api.io.sentry.a3) o3).$init();
                    ((api.io.sentry.a3) o3).r(i2);
                    l4 = 30000L;
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.io.sentry.a3) o3).n(o4);
                    o4 = ((api.io.sentry.android.core.internal.gestures.g) self).c;
                    o4 = ((api.io.sentry.q2) o4).getIdleTimeout();
                    ((api.io.sentry.a3) o3).o(o4);
                    ((api.io.sentry.O2) o3).d(i2);
                    o2 = ((api.io.sentry.android.core.internal.gestures.g) self).b;
                    o4 = api.io.sentry.Y2.$allocate();
                    o5 = api.io.sentry.protocol.A.COMPONENT;
                    ((api.io.sentry.Y2) o4).$init$2(o0, o5, o1);
                    o0 = ((api.io.sentry.O) o2).q(o4, o3);
                    o1 = ((api.io.sentry.a0) o0).q();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "auto.ui.gesture_listener.";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.io.sentry.internal.gestures.b) arg1).c();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.io.sentry.L2) o1).m(o2);
                    o1 = ((api.io.sentry.android.core.internal.gestures.g) self).b;
                    o2 = api.io.sentry.android.core.internal.gestures.d.$allocate();
                    ((api.io.sentry.android.core.internal.gestures.d) o2).$init(self, o0);
                    ((api.io.sentry.O) o1).s(o2);
                    ((api.io.sentry.android.core.internal.gestures.g) self).e = o0;
                    ((api.io.sentry.android.core.internal.gestures.g) self).d = arg1;
                    ((api.io.sentry.android.core.internal.gestures.g) self).f = arg2;
                    return;
                case 22:
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).b;
                    api.io.sentry.util.z.h(o0);
                    ((api.io.sentry.android.core.internal.gestures.g) self).d = arg1;
                    ((api.io.sentry.android.core.internal.gestures.g) self).f = arg2;
                case 24:
                    return;
            }
        }
    }

    /** q(Lio/sentry/P2;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).e;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.io.sentry.a0) o0).r();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).e;
                    ((api.io.sentry.a0) o0).h(arg1);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).e;
                    ((api.io.sentry.a0) arg1).j();
                case 4:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.g) self).b;
                    o0 = api.io.sentry.android.core.internal.gestures.c.$allocate();
                    ((api.io.sentry.android.core.internal.gestures.c) o0).$init(self);
                    ((api.io.sentry.O) arg1).s(o0);
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.android.core.internal.gestures.g) self).e = arg1;
                    o0 = ((api.io.sentry.android.core.internal.gestures.g) self).d;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.io.sentry.android.core.internal.gestures.g) self).d = arg1;
                case 6:
                    arg1 = api.io.sentry.android.core.internal.gestures.g$b.Unknown;
                    ((api.io.sentry.android.core.internal.gestures.g) self).f = arg1;
                    return;
            }
        }
    }
}
