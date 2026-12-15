package lowered.androidx.lifecycle;

/** ProcessLifecycleOwner.kt (androidx.lifecycle.ProcessLifecycleOwner) */
public final class ProcessLifecycleOwner {
    /** Landroidx/lifecycle/ProcessLifecycleOwner$Companion; */
    public static Object Companion;
    public static final long TIMEOUT_MS = 700L;
    /** Landroidx/lifecycle/ProcessLifecycleOwner; */
    public static Object newInstance;
    /** Ljava/lang/Runnable; */
    public Object delayedPauseRunnable;
    /** Landroid/os/Handler; */
    public Object handler;
    /** Landroidx/lifecycle/ReportFragment$ActivityInitializationListener; */
    public Object initializationListener;
    public boolean pauseSent;
    /** Landroidx/lifecycle/LifecycleRegistry; */
    public Object registry;
    public int resumedCounter;
    public int startedCounter;
    public boolean stopSent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.lifecycle.ProcessLifecycleOwner$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.ProcessLifecycleOwner$Companion) o0).$init(o1);
        api.androidx.lifecycle.ProcessLifecycleOwner.Companion = o0;
        o0 = api.androidx.lifecycle.ProcessLifecycleOwner.$allocate();
        ((api.androidx.lifecycle.ProcessLifecycleOwner) o0).$init();
        api.androidx.lifecycle.ProcessLifecycleOwner.newInstance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.androidx.lifecycle.ProcessLifecycleOwner) self).pauseSent = i0;
        ((api.androidx.lifecycle.ProcessLifecycleOwner) self).stopSent = i0;
        o0 = api.androidx.lifecycle.LifecycleRegistry.$allocate();
        ((api.androidx.lifecycle.LifecycleRegistry) o0).$init(self);
        ((api.androidx.lifecycle.ProcessLifecycleOwner) self).registry = o0;
        o0 = api.androidx.lifecycle.f.$allocate();
        ((api.androidx.lifecycle.f) o0).$init(self);
        ((api.androidx.lifecycle.ProcessLifecycleOwner) self).delayedPauseRunnable = o0;
        o0 = api.androidx.lifecycle.ProcessLifecycleOwner$initializationListener$1.$allocate();
        ((api.androidx.lifecycle.ProcessLifecycleOwner$initializationListener$1) o0).$init(self);
        ((api.androidx.lifecycle.ProcessLifecycleOwner) self).initializationListener = o0;
        return;
    }

    /** a(Landroidx/lifecycle/ProcessLifecycleOwner;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.lifecycle.ProcessLifecycleOwner.delayedPauseRunnable$lambda$0(arg1);
        return;
    }

    /** access$getInitializationListener$p(Landroidx/lifecycle/ProcessLifecycleOwner;)Landroidx/lifecycle/ReportFragment$ActivityInitializationListener; */
    public static Object access$getInitializationListener$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.lifecycle.ProcessLifecycleOwner) arg1).initializationListener;
        return arg1;
    }

    /** access$getNewInstance$cp()Landroidx/lifecycle/ProcessLifecycleOwner; */
    public static Object access$getNewInstance$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ProcessLifecycleOwner.newInstance;
        return o0;
    }

    /** delayedPauseRunnable$lambda$0(Landroidx/lifecycle/ProcessLifecycleOwner;)V */
    public static void delayedPauseRunnable$lambda$0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.androidx.lifecycle.ProcessLifecycleOwner) arg1).dispatchPauseIfNeeded();
        ((api.androidx.lifecycle.ProcessLifecycleOwner) arg1).dispatchStopIfNeeded();
        return;
    }

    /** get()Landroidx/lifecycle/LifecycleOwner; */
    public static Object get() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ProcessLifecycleOwner.Companion;
        o0 = ((api.androidx.lifecycle.ProcessLifecycleOwner$Companion) o0).get();
        return o0;
    }

    /** init$lifecycle_process_release(Landroid/content/Context;)V */
    public static void init$lifecycle_process_release(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ProcessLifecycleOwner.Companion;
        ((api.androidx.lifecycle.ProcessLifecycleOwner$Companion) o0).init(arg1);
        return;
    }

    /** activityPaused$lifecycle_process_release()V */
    public static void activityPaused(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).resumedCounter;
                    i0 = i0 + -1;
                    ((api.androidx.lifecycle.ProcessLifecycleOwner) self).resumedCounter = i0;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).handler;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o1 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).delayedPauseRunnable;
                    l2 = 700L;
                    ((api.android.os.Handler) o0).postDelayed(o1, l2);
                case 2:
                    return;
            }
        }
    }

    /** activityResumed$lifecycle_process_release()V */
    public static void activityResumed(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).resumedCounter;
                    i1 = 1;
                    i0 = i0 + i1;
                    ((api.androidx.lifecycle.ProcessLifecycleOwner) self).resumedCounter = i0;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).pauseSent;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).registry;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.lifecycle.ProcessLifecycleOwner) self).pauseSent = i0;
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).handler;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o1 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).delayedPauseRunnable;
                    ((api.android.os.Handler) o0).removeCallbacks(o1);
                case 4:
                    return;
            }
        }
    }

    /** activityStarted$lifecycle_process_release()V */
    public static void activityStarted(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).startedCounter;
                    i1 = 1;
                    i0 = i0 + i1;
                    ((api.androidx.lifecycle.ProcessLifecycleOwner) self).startedCounter = i0;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).stopSent;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).registry;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_START;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.lifecycle.ProcessLifecycleOwner) self).stopSent = i0;
                case 3:
                    return;
            }
        }
    }

    /** activityStopped$lifecycle_process_release()V */
    public static void activityStopped(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).startedCounter;
        i0 = i0 + -1;
        ((api.androidx.lifecycle.ProcessLifecycleOwner) self).startedCounter = i0;
        ((api.androidx.lifecycle.ProcessLifecycleOwner) self).dispatchStopIfNeeded();
        return;
    }

    /** attach$lifecycle_process_release(Landroid/content/Context;)V */
    public static void attach(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = api.android.os.Handler.$allocate();
        ((api.android.os.Handler) o0).$init();
        ((api.androidx.lifecycle.ProcessLifecycleOwner) self).handler = o0;
        o0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).registry;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
        context = ((api.android.content.Context) context).getApplicationContext();
        o0 = "null cannot be cast to non-null type android.app.Application";
        api.kotlin.jvm.internal.Intrinsics.e(context, o0);
        context = bridge.Runtime.cast(context, api.android.app.Application.class);
        o0 = api.androidx.lifecycle.ProcessLifecycleOwner$attach$1.$allocate();
        ((api.androidx.lifecycle.ProcessLifecycleOwner$attach$1) o0).$init(self);
        ((api.android.app.Application) context).registerActivityLifecycleCallbacks(o0);
        return;
    }

    /** dispatchPauseIfNeeded$lifecycle_process_release()V */
    public static void dispatchPauseIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).resumedCounter;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.lifecycle.ProcessLifecycleOwner) self).pauseSent = i0;
                    o0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).registry;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
                case 2:
                    return;
            }
        }
    }

    /** dispatchStopIfNeeded$lifecycle_process_release()V */
    public static void dispatchStopIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).startedCounter;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).pauseSent;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).registry;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
                    i0 = 1;
                    ((api.androidx.lifecycle.ProcessLifecycleOwner) self).stopSent = i0;
                case 3:
                    return;
            }
        }
    }

    /** getLifecycle()Landroidx/lifecycle/Lifecycle; */
    public static Object getLifecycle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.ProcessLifecycleOwner) self).registry;
        return o0;
    }
}
