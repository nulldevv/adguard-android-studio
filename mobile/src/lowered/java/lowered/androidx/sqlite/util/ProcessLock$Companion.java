package lowered.androidx.sqlite.util;

/** ProcessLock.kt (androidx.sqlite.util.ProcessLock$Companion) */
public final class ProcessLock$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.sqlite.util.ProcessLock$Companion) self).$init();
        return;
    }

    /** access$getThreadLock(Landroidx/sqlite/util/ProcessLock$Companion;Ljava/lang/String;)Ljava/util/concurrent/locks/Lock; */
    public static Object access$getThreadLock(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.sqlite.util.ProcessLock$Companion) arg1).getThreadLock(arg2);
        return arg1;
    }

    /** getThreadLock(Ljava/lang/String;)Ljava/util/concurrent/locks/Lock; */
    public static Object getThreadLock(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.sqlite.util.ProcessLock.access$getThreadLocksMap$cp();
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.sqlite.util.ProcessLock.access$getThreadLocksMap$cp();
                        o2 = ((api.java.util.Map) o1).get(key);
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
                        ((api.java.util.concurrent.locks.ReentrantLock) o2).$init();
                        ((api.java.util.Map) o1).put(key, o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        key = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.java.util.concurrent.locks.Lock.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) key;
            }
        }
    }
}
