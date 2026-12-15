package lowered.androidx.work.impl.utils;

/** SerialExecutorImpl.java (androidx.work.impl.utils.SerialExecutorImpl) */
public final class SerialExecutorImpl {
    /** Ljava/lang/Runnable; */
    public Object mActive;
    /** Ljava/util/concurrent/Executor; */
    public Object mExecutor;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Ljava/util/ArrayDeque; */
    public Object mTasks;

    /** <init>(Ljava/util/concurrent/Executor;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mExecutor = arg1;
        arg1 = api.java.util.ArrayDeque.$allocate();
        ((api.java.util.ArrayDeque) arg1).$init();
        ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mTasks = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mLock = arg1;
        return;
    }

    /** execute(Ljava/lang/Runnable;)V */
    public static void execute(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mTasks;
                        o2 = api.androidx.work.impl.utils.SerialExecutorImpl$Task.$allocate();
                        ((api.androidx.work.impl.utils.SerialExecutorImpl$Task) o2).$init(self, arg1);
                        ((api.java.util.ArrayDeque) o1).add(o2);
                        arg1 = ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mActive;
                        if (arg1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.work.impl.utils.SerialExecutorImpl) self).scheduleNext();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getDelegatedExecutor()Ljava/util/concurrent/Executor; */
    public static Object getDelegatedExecutor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mExecutor;
        return o0;
    }

    /** hasPendingTasks()Z */
    public static int hasPendingTasks(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mTasks;
                        i1 = ((api.java.util.ArrayDeque) o1).isEmpty();
                        i1 = i1 ^ 1;
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** scheduleNext()V */
    public static void scheduleNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mTasks;
                    o0 = ((api.java.util.ArrayDeque) o0).poll();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Runnable.class);
                    ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mActive = o0;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.work.impl.utils.SerialExecutorImpl) self).mExecutor;
                    ((api.java.util.concurrent.Executor) o1).execute(o0);
                case 2:
                    return;
            }
        }
    }
}
