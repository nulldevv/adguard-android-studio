package lowered.io.sentry.android.replay.gestures;

/** GestureRecorder.kt (io.sentry.android.replay.gestures.a) */
public final class a {
    /** Lio/sentry/q2; */
    public Object options;
    /** Lio/sentry/android/replay/gestures/c; */
    public Object touchRecorderCallback;
    /** Ljava/util/ArrayList; */
    public Object rootViews;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/android/replay/gestures/c;)V */
    public static void initialize(Object self, Object options, Object touchRecorderCallback) throws Throwable {
        Object o0 = null;
        o0 = "options";
        api.kotlin.jvm.internal.Intrinsics.g(options, o0);
        o0 = "touchRecorderCallback";
        api.kotlin.jvm.internal.Intrinsics.g(touchRecorderCallback, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.gestures.a) self).options = options;
        ((api.io.sentry.android.replay.gestures.a) self).touchRecorderCallback = touchRecorderCallback;
        options = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) options).$init();
        ((api.io.sentry.android.replay.gestures.a) self).rootViews = options;
        return;
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.io.sentry.android.replay.Windows$y.a(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.replay.gestures.a) self).options;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Window is invalid, not tracking gestures";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    return;
                case 2:
                    o0 = ((api.android.view.Window) arg1).getCallback();
                    i1 = (o0 instanceof api.io.sentry.android.replay.gestures.GestureRecorder$a ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = api.io.sentry.android.replay.gestures.GestureRecorder$a.$allocate();
                    o2 = ((api.io.sentry.android.replay.gestures.a) self).options;
                    o3 = ((api.io.sentry.android.replay.gestures.a) self).touchRecorderCallback;
                    ((api.io.sentry.android.replay.gestures.GestureRecorder$a) o1).$init(o2, o3, o0);
                    ((api.android.view.Window) arg1).setCallback(o1);
                case 4:
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.gestures.a) self).rootViews;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    o2 = "get()";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    ((api.io.sentry.android.replay.gestures.a) self).c(o1);
                    block = 1; continue;
                case 4:
                    o0 = ((api.io.sentry.android.replay.gestures.a) self).rootViews;
                    ((api.java.util.ArrayList) o0).clear();
                    return;
            }
        }
    }

    /** c(Landroid/view/View;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.io.sentry.android.replay.Windows$y.a(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.replay.gestures.a) self).options;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Window was null in stopGestureTracking";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    return;
                case 2:
                    o0 = ((api.android.view.Window) arg1).getCallback();
                    i0 = (o0 instanceof api.io.sentry.android.replay.gestures.GestureRecorder$a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.view.Window) arg1).getCallback();
                    o1 = "null cannot be cast to non-null type io.sentry.android.replay.gestures.GestureRecorder.SentryReplayGestureRecorder";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.gestures.GestureRecorder$a.class);
                    o0 = ((api.io.sentry.android.replay.util.FixedWindowCallback) o0).e;
                    ((api.android.view.Window) arg1).setCallback(o0);
                case 4:
                    return;
            }
        }
    }

    /** f(Landroid/view/View;Z)V */
    public static void f(Object self, Object root, int added) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "root";
                    api.kotlin.jvm.internal.Intrinsics.g(root, o0);
                    if (added == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.io.sentry.android.replay.gestures.a) self).rootViews;
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(root);
                    ((api.java.util.ArrayList) oA2).add(o0);
                    ((api.io.sentry.android.replay.gestures.a) self).a(root);
                    block = 3; continue;
                case 2:
                    ((api.io.sentry.android.replay.gestures.a) self).c(root);
                    oA2 = ((api.io.sentry.android.replay.gestures.a) self).rootViews;
                    o0 = api.io.sentry.android.replay.gestures.GestureRecorder$b.$allocate();
                    ((api.io.sentry.android.replay.gestures.GestureRecorder$b) o0).$init(root);
                    api.f7.q.I(oA2, o0);
                case 3:
                    return;
            }
        }
    }
}
