package lowered.androidx.lifecycle;

/** DispatchQueue.kt (androidx.lifecycle.DispatchQueue) */
public final class DispatchQueue {
    public boolean finished;
    public boolean isDraining;
    public boolean paused;
    /** Ljava/util/Queue; */
    public Object queue;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.androidx.lifecycle.DispatchQueue) self).paused = i0;
        o0 = api.java.util.ArrayDeque.$allocate();
        ((api.java.util.ArrayDeque) o0).$init();
        ((api.androidx.lifecycle.DispatchQueue) self).queue = o0;
        return;
    }

    /** a(Landroidx/lifecycle/DispatchQueue;Ljava/lang/Runnable;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.androidx.lifecycle.DispatchQueue.dispatchAndEnqueue$lambda$2$lambda$1(arg1, arg2);
        return;
    }

    /** dispatchAndEnqueue$lambda$2$lambda$1(Landroidx/lifecycle/DispatchQueue;Ljava/lang/Runnable;)V */
    public static void dispatchAndEnqueue$lambda$2$lambda$1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "$runnable";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.androidx.lifecycle.DispatchQueue) arg1).enqueue(arg2);
        return;
    }

    /** enqueue(Ljava/lang/Runnable;)V */
    public static void enqueue(Object self, Object runnable) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.DispatchQueue) self).queue;
                    iA1 = ((api.java.util.Queue) o0).offer(runnable);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.DispatchQueue) self).drainQueue();
                    return;
                case 2:
                    runnable = api.java.lang.IllegalStateException.$allocate();
                    o0 = "cannot enqueue any more runnables";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) runnable).$init(o0);
                    throw (Throwable) runnable;
            }
        }
    }

    /** canRun()Z */
    public static int canRun(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.DispatchQueue) self).finished;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.lifecycle.DispatchQueue) self).paused;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** dispatchAndEnqueue(Lr6/g;Ljava/lang/Runnable;)V */
    public static void dispatchAndEnqueue(Object self, Object context, Object runnable) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = "runnable";
                    api.kotlin.jvm.internal.Intrinsics.f(runnable, o0);
                    o0 = api.X7.Dispatchers.c();
                    o0 = ((api.X7.MainCoroutineDispatcher) o0).getImmediate();
                    i1 = ((api.X7.CoroutineDispatcher) o0).isDispatchNeeded(context);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.androidx.lifecycle.DispatchQueue) self).canRun();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.androidx.lifecycle.DispatchQueue) self).enqueue(runnable);
                    block = 5; continue;
                case 4:
                    o1 = api.androidx.lifecycle.c.$allocate();
                    ((api.androidx.lifecycle.c) o1).$init(self, runnable);
                    ((api.X7.CoroutineDispatcher) o0).dispatch(context, o1);
                case 5:
                    return;
            }
        }
    }

    /** drainQueue()V */
    public static void drainQueue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.DispatchQueue) self).isDraining;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                case 3:
                    try {
                        ((api.androidx.lifecycle.DispatchQueue) self).isDraining = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.androidx.lifecycle.DispatchQueue) self).queue;
                        i2 = ((api.java.util.Collection) o2).isEmpty();
                        i2 = i2 ^ i1;
                        if (i2 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        i2 = ((api.androidx.lifecycle.DispatchQueue) self).canRun();
                        if (i2 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.androidx.lifecycle.DispatchQueue) self).queue;
                        o2 = ((api.java.util.Queue) o2).poll();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Runnable.class);
                        if (o2 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        ((api.java.lang.Runnable) o2).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 4; continue;
                case 10:
                    o1 = caughtError;
                    block = 12; continue;
                case 11:
                    ((api.androidx.lifecycle.DispatchQueue) self).isDraining = i0;
                    return;
                case 12:
                    ((api.androidx.lifecycle.DispatchQueue) self).isDraining = i0;
                    throw (Throwable) o1;
            }
        }
    }

    /** finish()V */
    public static void finish(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.lifecycle.DispatchQueue) self).finished = i0;
        ((api.androidx.lifecycle.DispatchQueue) self).drainQueue();
        return;
    }

    /** pause()V */
    public static void pause(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.lifecycle.DispatchQueue) self).paused = i0;
        return;
    }

    /** resume()V */
    public static void resume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.DispatchQueue) self).paused;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.lifecycle.DispatchQueue) self).finished;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.lifecycle.DispatchQueue) self).paused = i0;
                    ((api.androidx.lifecycle.DispatchQueue) self).drainQueue();
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Cannot resume a finished dispatcher";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
