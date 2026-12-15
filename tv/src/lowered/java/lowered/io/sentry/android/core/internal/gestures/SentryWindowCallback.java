package lowered.io.sentry.android.core.internal.gestures;

/** SentryWindowCallback.java (io.sentry.android.core.internal.gestures.h) */
public final class SentryWindowCallback {
    /** Landroid/view/Window$Callback; */
    public Object i;
    /** Lio/sentry/android/core/internal/gestures/g; */
    public Object j;
    /** Landroidx/core/view/GestureDetectorCompat; */
    public Object k;
    /** Lio/sentry/q2; */
    public Object l;
    /** Lio/sentry/android/core/internal/gestures/h$b; */
    public Object m;

    /** <init>(Landroid/view/Window$Callback;Landroid/content/Context;Lio/sentry/android/core/internal/gestures/g;Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o2 = api.androidx.core.view.GestureDetectorCompat.$allocate();
        ((api.androidx.core.view.GestureDetectorCompat) o2).$init(arg2, arg3);
        o5 = api.io.sentry.android.core.internal.gestures.SentryWindowCallback$a.$allocate();
        ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback$a) o5).$init();
        o0 = self;
        o1 = arg1;
        o3 = arg3;
        o4 = arg4;
        ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Landroid/view/Window$Callback;Landroidx/core/view/GestureDetectorCompat;Lio/sentry/android/core/internal/gestures/g;Lio/sentry/q2;Lio/sentry/android/core/internal/gestures/h$b;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.io.sentry.android.core.internal.gestures.WindowCallbackAdapter) self).$init(arg1);
        ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).i = arg1;
        ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).j = arg3;
        ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).l = arg4;
        ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).k = arg2;
        ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).m = arg5;
        return;
    }

    /** a()Landroid/view/Window$Callback; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).i;
        return o0;
    }

    /** b(Landroid/view/MotionEvent;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).k;
                    ((api.androidx.core.view.GestureDetectorCompat) o0).onTouchEvent(arg1);
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).j;
                    ((api.io.sentry.android.core.internal.gestures.SentryGestureListener) o0).o(arg1);
                case 2:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).j;
        o1 = api.io.sentry.SpanStatus.CANCELLED;
        ((api.io.sentry.android.core.internal.gestures.SentryGestureListener) o0).q(o1);
        return;
    }

    /** dispatchTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int dispatchTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).m;
                    o0 = ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback$b) o0).a(arg1);
                case 2:
                    try {
                        ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).b(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.android.view.MotionEvent) o0).recycle();
                    block = 9; continue;
                case 4:
                    o1 = caughtError;
                case 5:
                    try {
                        o2 = ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).l;
                        if (o2 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.io.sentry.android.core.internal.gestures.SentryWindowCallback) self).l;
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        o3 = api.io.sentry.SentryLevel.ERROR;
                        o4 = "Error dispatching touch event";
                        ((api.io.sentry.ILogger) o2).b(o3, o4, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 3; continue;
                case 8:
                    arg1 = caughtError;
                    ((api.android.view.MotionEvent) o0).recycle();
                    throw (Throwable) arg1;
                case 9:
                    iA1 = ((api.io.sentry.android.core.internal.gestures.WindowCallbackAdapter) self).$parent$dispatchTouchEvent(arg1);
                    return iA1;
            }
        }
    }
}
