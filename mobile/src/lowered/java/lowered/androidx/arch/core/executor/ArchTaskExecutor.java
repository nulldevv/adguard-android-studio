package lowered.androidx.arch.core.executor;

/** ArchTaskExecutor.java (androidx.arch.core.executor.ArchTaskExecutor) */
public final class ArchTaskExecutor {
    /** Ljava/util/concurrent/Executor; */
    public static Object sIOThreadExecutor;
    /** Landroidx/arch/core/executor/ArchTaskExecutor; */
    public static volatile Object sInstance;
    /** Ljava/util/concurrent/Executor; */
    public static Object sMainThreadExecutor;
    /** Landroidx/arch/core/executor/TaskExecutor; */
    public Object mDefaultTaskExecutor;
    /** Landroidx/arch/core/executor/TaskExecutor; */
    public Object mDelegate;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.arch.core.executor.a.$allocate();
        ((api.androidx.arch.core.executor.a) o0).$init();
        api.androidx.arch.core.executor.ArchTaskExecutor.sMainThreadExecutor = o0;
        o0 = api.androidx.arch.core.executor.b.$allocate();
        ((api.androidx.arch.core.executor.b) o0).$init();
        api.androidx.arch.core.executor.ArchTaskExecutor.sIOThreadExecutor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.arch.core.executor.TaskExecutor) self).$init();
        o0 = api.androidx.arch.core.executor.DefaultTaskExecutor.$allocate();
        ((api.androidx.arch.core.executor.DefaultTaskExecutor) o0).$init();
        ((api.androidx.arch.core.executor.ArchTaskExecutor) self).mDefaultTaskExecutor = o0;
        ((api.androidx.arch.core.executor.ArchTaskExecutor) self).mDelegate = o0;
        return;
    }

    /** a(Ljava/lang/Runnable;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.arch.core.executor.ArchTaskExecutor.lambda$static$0(arg1);
        return;
    }

    /** b(Ljava/lang/Runnable;)V */
    public static void b(Object arg1) throws Throwable {
        api.androidx.arch.core.executor.ArchTaskExecutor.lambda$static$1(arg1);
        return;
    }

    /** getIOThreadExecutor()Ljava/util/concurrent/Executor; */
    public static Object getIOThreadExecutor() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.arch.core.executor.ArchTaskExecutor.sIOThreadExecutor;
        return o0;
    }

    /** getInstance()Landroidx/arch/core/executor/ArchTaskExecutor; */
    public static Object getInstance() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.arch.core.executor.ArchTaskExecutor.sInstance;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.arch.core.executor.ArchTaskExecutor.sInstance;
                    return o0;
                case 2:
                    o0 = api.androidx.arch.core.executor.ArchTaskExecutor.class;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = api.androidx.arch.core.executor.ArchTaskExecutor.sInstance;
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.arch.core.executor.ArchTaskExecutor.$allocate();
                        ((api.androidx.arch.core.executor.ArchTaskExecutor) o1).$init();
                        api.androidx.arch.core.executor.ArchTaskExecutor.sInstance = o1;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    o0 = api.androidx.arch.core.executor.ArchTaskExecutor.sInstance;
                    return o0;
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) o1;
            }
        }
    }

    /** getMainThreadExecutor()Ljava/util/concurrent/Executor; */
    public static Object getMainThreadExecutor() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.arch.core.executor.ArchTaskExecutor.sMainThreadExecutor;
        return o0;
    }

    /** lambda$static$0(Ljava/lang/Runnable;)V */
    public static void lambda$static$0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.arch.core.executor.ArchTaskExecutor.getInstance();
        ((api.androidx.arch.core.executor.ArchTaskExecutor) o0).postToMainThread(arg1);
        return;
    }

    /** lambda$static$1(Ljava/lang/Runnable;)V */
    public static void lambda$static$1(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.arch.core.executor.ArchTaskExecutor.getInstance();
        ((api.androidx.arch.core.executor.ArchTaskExecutor) o0).executeOnDiskIO(arg1);
        return;
    }

    /** executeOnDiskIO(Ljava/lang/Runnable;)V */
    public static void executeOnDiskIO(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.arch.core.executor.ArchTaskExecutor) self).mDelegate;
        ((api.androidx.arch.core.executor.TaskExecutor) o0).executeOnDiskIO(arg1);
        return;
    }

    /** isMainThread()Z */
    public static int isMainThread(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.arch.core.executor.ArchTaskExecutor) self).mDelegate;
        i0 = ((api.androidx.arch.core.executor.TaskExecutor) o0).isMainThread();
        return i0;
    }

    /** postToMainThread(Ljava/lang/Runnable;)V */
    public static void postToMainThread(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.arch.core.executor.ArchTaskExecutor) self).mDelegate;
        ((api.androidx.arch.core.executor.TaskExecutor) o0).postToMainThread(arg1);
        return;
    }

    /** setDelegate(Landroidx/arch/core/executor/TaskExecutor;)V */
    public static void setDelegate(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.arch.core.executor.ArchTaskExecutor) self).mDefaultTaskExecutor;
                case 2:
                    ((api.androidx.arch.core.executor.ArchTaskExecutor) self).mDelegate = arg1;
                    return;
            }
        }
    }
}
