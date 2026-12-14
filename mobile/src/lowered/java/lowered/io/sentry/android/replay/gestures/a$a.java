package lowered.io.sentry.android.replay.gestures;

/** io.sentry.android.replay.gestures.a$a */
public final class a$a {
    /** Lio/sentry/q2; */
    public Object i;
    /** Lio/sentry/android/replay/gestures/c; */
    public Object j;

    /** <init>(Lio/sentry/q2;Lio/sentry/android/replay/gestures/c;Landroid/view/Window$Callback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "options";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.io.sentry.android.replay.util.h) self).$init(arg3);
        ((api.io.sentry.android.replay.gestures.a$a) self).i = arg1;
        ((api.io.sentry.android.replay.gestures.a$a) self).j = arg2;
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
                    api.kotlin.jvm.internal.p.f(o0, o1);
                case 2:
                    try {
                        o1 = ((api.io.sentry.android.replay.gestures.a$a) self).j;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.io.sentry.android.replay.gestures.c) o1).f(o0);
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
                        o2 = ((api.io.sentry.android.replay.gestures.a$a) self).i;
                        o2 = ((api.io.sentry.q2) o2).getLogger();
                        o3 = api.io.sentry.h2.ERROR;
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
                    iA1 = ((api.io.sentry.android.replay.util.h) self).$parent$dispatchTouchEvent(arg1);
                    return iA1;
            }
        }
    }
}
