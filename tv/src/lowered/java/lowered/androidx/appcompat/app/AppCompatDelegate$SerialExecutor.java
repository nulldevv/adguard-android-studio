package lowered.androidx.appcompat.app;

/** AppCompatDelegate.java (androidx.appcompat.app.AppCompatDelegate$SerialExecutor) */
public final class AppCompatDelegate$SerialExecutor {
    /** Ljava/lang/Runnable; */
    public Object mActive;
    /** Ljava/util/concurrent/Executor; */
    public Object mExecutor;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Ljava/util/Queue; */
    public Object mTasks;

    /** <init>(Ljava/util/concurrent/Executor;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).mLock = o0;
        o0 = api.java.util.ArrayDeque.$allocate();
        ((api.java.util.ArrayDeque) o0).$init();
        ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).mTasks = o0;
        ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).mExecutor = arg1;
        return;
    }

    /** a(Landroidx/appcompat/app/AppCompatDelegate$SerialExecutor;Ljava/lang/Runnable;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) arg1).lambda$execute$0(arg2);
        return;
    }

    /** lambda$execute$0(Ljava/lang/Runnable;)V */
    public static void lambda$execute$0(Object self, Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.lang.Runnable) arg1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).scheduleNext();
                    return;
                case 2:
                    arg1 = caughtError;
                    ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).scheduleNext();
                    throw (Throwable) arg1;
            }
        }
    }

    /** execute(Ljava/lang/Runnable;)V */
    public static void execute(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).mTasks;
                        o2 = api.androidx.appcompat.app.c.$allocate();
                        ((api.androidx.appcompat.app.c) o2).$init(self, arg1);
                        ((api.java.util.Queue) o1).add(o2);
                        arg1 = ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).mActive;
                        if (arg1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).scheduleNext();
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

    /** scheduleNext()V */
    public static void scheduleNext(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).mTasks;
                        o1 = ((api.java.util.Queue) o1).poll();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Runnable.class);
                        ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).mActive = o1;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) self).mExecutor;
                        ((api.java.util.concurrent.Executor) o2).execute(o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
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
                    throw (Throwable) o1;
            }
        }
    }
}
