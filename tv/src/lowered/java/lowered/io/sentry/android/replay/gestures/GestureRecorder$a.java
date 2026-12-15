package lowered.io.sentry.android.replay.gestures;

/** GestureRecorder.kt (io.sentry.android.replay.gestures.a$a) */
public final class GestureRecorder$a {
    /** Lio/sentry/q2; */
    public Object options;
    /** Lio/sentry/android/replay/gestures/c; */
    public Object touchRecorderCallback;

    /** <init>(Lio/sentry/q2;Lio/sentry/android/replay/gestures/c;Landroid/view/Window$Callback;)V */
    public static void initialize(Object self, Object options, Object touchRecorderCallback, Object delegate) throws Throwable {
        Object o0 = null;
        o0 = "options";
        api.kotlin.jvm.internal.Intrinsics.f(options, o0);
        ((api.io.sentry.android.replay.util.FixedWindowCallback) self).$init(delegate);
        ((api.io.sentry.android.replay.gestures.GestureRecorder$a) self).options = options;
        ((api.io.sentry.android.replay.gestures.GestureRecorder$a) self).touchRecorderCallback = touchRecorderCallback;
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
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    o0 = api.android.view.MotionEvent.obtainNoHistory(arg1);
                    o1 = "obtainNoHistory(event)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 2:
                    try {
                        o1 = ((api.io.sentry.android.replay.gestures.GestureRecorder$a) self).touchRecorderCallback;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.io.sentry.android.replay.gestures.GestureRecorder$c) o1).f(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.android.view.MotionEvent) o0).recycle();
                    block = 10; continue;
                case 7:
                    try {
                        o2 = ((api.io.sentry.android.replay.gestures.GestureRecorder$a) self).options;
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        o3 = api.io.sentry.SentryLevel.ERROR;
                        o4 = "Error dispatching touch event";
                        ((api.io.sentry.ILogger) o2).b(o3, o4, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 6; continue;
                case 9:
                    arg1 = caughtError;
                    ((api.android.view.MotionEvent) o0).recycle();
                    throw (Throwable) arg1;
                case 10:
                    iA1 = ((api.io.sentry.android.replay.util.FixedWindowCallback) self).$parent$dispatchTouchEvent(arg1);
                    return iA1;
            }
        }
    }
}
