package lowered.androidx.recyclerview.widget;

/** AsyncDifferConfig.java (androidx.recyclerview.widget.AsyncDifferConfig$Builder) */
public final class AsyncDifferConfig$Builder {
    /** Ljava/util/concurrent/Executor; */
    public static Object sDiffExecutor;
    /** Ljava/lang/Object; */
    public static Object sExecutorLock;
    /** Ljava/util/concurrent/Executor; */
    public Object mBackgroundThreadExecutor;
    /** Landroidx/recyclerview/widget/DiffUtil$ItemCallback; */
    public Object mDiffCallback;
    /** Ljava/util/concurrent/Executor; */
    public Object mMainThreadExecutor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.recyclerview.widget.AsyncDifferConfig$Builder.sExecutorLock = o0;
        return;
    }

    /** <init>(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.recyclerview.widget.AsyncDifferConfig$Builder) self).mDiffCallback = arg1;
        return;
    }

    /** build()Landroidx/recyclerview/widget/AsyncDifferConfig; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AsyncDifferConfig$Builder) self).mBackgroundThreadExecutor;
                    if (o0 != null) { block = 9; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.AsyncDifferConfig$Builder.sExecutorLock;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.androidx.recyclerview.widget.AsyncDifferConfig$Builder.sDiffExecutor;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        i1 = 2;
                        o1 = api.java.util.concurrent.Executors.newFixedThreadPool(i1);
                        api.androidx.recyclerview.widget.AsyncDifferConfig$Builder.sDiffExecutor = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    o0 = api.androidx.recyclerview.widget.AsyncDifferConfig$Builder.sDiffExecutor;
                    ((api.androidx.recyclerview.widget.AsyncDifferConfig$Builder) self).mBackgroundThreadExecutor = o0;
                    block = 9; continue;
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    throw (Throwable) o1;
                case 9:
                    o0 = api.androidx.recyclerview.widget.AsyncDifferConfig.$allocate();
                    o1 = ((api.androidx.recyclerview.widget.AsyncDifferConfig$Builder) self).mMainThreadExecutor;
                    o2 = ((api.androidx.recyclerview.widget.AsyncDifferConfig$Builder) self).mBackgroundThreadExecutor;
                    o3 = ((api.androidx.recyclerview.widget.AsyncDifferConfig$Builder) self).mDiffCallback;
                    ((api.androidx.recyclerview.widget.AsyncDifferConfig) o0).$init(o1, o2, o3);
                    return o0;
            }
        }
    }

    /** setBackgroundThreadExecutor(Ljava/util/concurrent/Executor;)Landroidx/recyclerview/widget/AsyncDifferConfig$Builder; */
    public static Object setBackgroundThreadExecutor(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.AsyncDifferConfig$Builder) self).mBackgroundThreadExecutor = arg1;
        return self;
    }

    /** setMainThreadExecutor(Ljava/util/concurrent/Executor;)Landroidx/recyclerview/widget/AsyncDifferConfig$Builder; */
    public static Object setMainThreadExecutor(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.AsyncDifferConfig$Builder) self).mMainThreadExecutor = arg1;
        return self;
    }
}
