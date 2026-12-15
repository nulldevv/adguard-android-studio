package lowered.androidx.arch.core.executor;

/** DefaultTaskExecutor.java (androidx.arch.core.executor.DefaultTaskExecutor) */
public final class DefaultTaskExecutor {
    /** Ljava/util/concurrent/ExecutorService; */
    public Object mDiskIO;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Landroid/os/Handler; */
    public volatile Object mMainHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.androidx.arch.core.executor.TaskExecutor) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.arch.core.executor.DefaultTaskExecutor) self).mLock = o0;
        o0 = api.androidx.arch.core.executor.DefaultTaskExecutor$1.$allocate();
        ((api.androidx.arch.core.executor.DefaultTaskExecutor$1) o0).$init(self);
        i1 = 4;
        o0 = api.java.util.concurrent.Executors.newFixedThreadPool(i1, o0);
        ((api.androidx.arch.core.executor.DefaultTaskExecutor) self).mDiskIO = o0;
        return;
    }

    /** createAsync(Landroid/os/Looper;)Landroid/os/Handler; */
    public static Object createAsync(Object arg1) throws Throwable {
        arg1 = api.androidx.arch.core.executor.DefaultTaskExecutor$Api28Impl.createAsync(arg1);
        return arg1;
    }

    /** executeOnDiskIO(Ljava/lang/Runnable;)V */
    public static void executeOnDiskIO(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.arch.core.executor.DefaultTaskExecutor) self).mDiskIO;
        ((api.java.util.concurrent.Executor) o0).execute(arg1);
        return;
    }

    /** isMainThread()Z */
    public static int isMainThread(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Looper.getMainLooper();
                    o0 = ((api.android.os.Looper) o0).getThread();
                    o1 = api.java.lang.Thread.currentThread();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** postToMainThread(Ljava/lang/Runnable;)V */
    public static void postToMainThread(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.arch.core.executor.DefaultTaskExecutor) self).mMainHandler;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.arch.core.executor.DefaultTaskExecutor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = ((api.androidx.arch.core.executor.DefaultTaskExecutor) self).mMainHandler;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.android.os.Looper.getMainLooper();
                        o1 = api.androidx.arch.core.executor.DefaultTaskExecutor.createAsync(o1);
                        ((api.androidx.arch.core.executor.DefaultTaskExecutor) self).mMainHandler = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    o0 = ((api.androidx.arch.core.executor.DefaultTaskExecutor) self).mMainHandler;
                    ((api.android.os.Handler) o0).post(arg1);
                    return;
            }
        }
    }
}
