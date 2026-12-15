package lowered.androidx.work.impl.constraints.trackers;

/** ConstraintTracker.kt (androidx.work.impl.constraints.trackers.ConstraintTracker) */
public abstract class ConstraintTracker {
    /** Landroid/content/Context; */
    public Object appContext;
    /** Ljava/lang/Object; */
    public Object currentState;
    /** Ljava/util/LinkedHashSet; */
    public Object listeners;
    /** Ljava/lang/Object; */
    public Object lock;
    /** Landroidx/work/impl/utils/taskexecutor/TaskExecutor; */
    public Object taskExecutor;

    /** readSystemState()Ljava/lang/Object; */
    public abstract Object readSystemState();

    /** startTracking()V */
    public abstract void startTracking();

    /** stopTracking()V */
    public abstract void stopTracking();

    /** <init>(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;)V */
    public static void initialize(Object self, Object arg1, Object taskExecutor) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "taskExecutor";
        api.kotlin.jvm.internal.Intrinsics.f(taskExecutor, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).taskExecutor = taskExecutor;
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        taskExecutor = "context.applicationContext";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, taskExecutor);
        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).appContext = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).lock = arg1;
        arg1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) arg1).$init();
        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).listeners = arg1;
        return;
    }

    /** _set_state_$lambda$4$lambda$3(Ljava/util/List;Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V */
    public static void _set_state_$lambda$4$lambda$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$listenersList";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.impl.constraints.ConstraintListener.class);
                    o1 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) arg2).currentState;
                    ((api.androidx.work.impl.constraints.ConstraintListener) o0).onConstraintChanged(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** a(Ljava/util/List;Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.androidx.work.impl.constraints.trackers.ConstraintTracker._set_state_$lambda$4$lambda$3(arg1, arg2);
        return;
    }

    /** addListener(Landroidx/work/impl/constraints/ConstraintListener;)V */
    public static void addListener(Object self, Object listener) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
                    o0 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).listeners;
                        i1 = ((api.java.util.AbstractCollection) o1).add(listener);
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).listeners;
                        i1 = ((api.java.util.AbstractCollection) o1).size();
                        i2 = 1;
                        if (i1 != i2) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).readSystemState();
                        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).currentState = o1;
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.constraints.trackers.ConstraintTrackerKt.access$getTAG$p();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.java.lang.Object) self).$getClass();
                        o4 = ((api.java.lang.Class) o4).getSimpleName();
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ": initial state = ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).currentState;
                        ((api.java.lang.StringBuilder) o3).append$2(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).startTracking();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        listener = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).currentState;
                        ((api.androidx.work.impl.constraints.ConstraintListener) listener).onConstraintChanged(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        listener = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) listener;
            }
        }
    }

    /** getAppContext()Landroid/content/Context; */
    public static Object getAppContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).appContext;
        return o0;
    }

    /** getState()Ljava/lang/Object; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).currentState;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).readSystemState();
                case 2:
                    return o0;
            }
        }
    }

    /** removeListener(Landroidx/work/impl/constraints/ConstraintListener;)V */
    public static void removeListener(Object self, Object listener) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
                    o0 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).listeners;
                        iA1 = ((api.java.util.AbstractCollection) o1).remove(listener);
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        listener = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).listeners;
                        iA1 = ((api.java.util.AbstractCollection) listener).isEmpty();
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).stopTracking();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        listener = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        listener = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) listener;
            }
        }
    }

    /** setState(Ljava/lang/Object;)V */
    public static void setState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).currentState;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    bridge.Runtime.unlock(o0);
                    return;
                case 5:
                    arg1 = caughtError;
                    block = 8; continue;
                case 6:
                    try {
                        ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).currentState = arg1;
                        arg1 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).listeners;
                        arg1 = api.n6.q.Z0(arg1);
                        o1 = ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) self).taskExecutor;
                        o1 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).getMainThreadExecutor();
                        o2 = api.androidx.work.impl.constraints.trackers.a.$allocate();
                        ((api.androidx.work.impl.constraints.trackers.a) o2).$init(arg1, self);
                        ((api.java.util.concurrent.Executor) o1).execute(o2);
                        arg1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
