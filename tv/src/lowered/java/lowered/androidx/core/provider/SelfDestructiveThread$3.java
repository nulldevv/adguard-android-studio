package lowered.androidx.core.provider;

/** androidx.core.provider.SelfDestructiveThread$3 */
public final class SelfDestructiveThread$3 {
    /** Landroidx/core/provider/SelfDestructiveThread; */
    public Object this$0;
    /** Ljava/util/concurrent/Callable; */
    public Object val$callable;
    /** Ljava/util/concurrent/locks/Condition; */
    public Object val$cond;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object val$holder;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object val$lock;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object val$running;

    /** <init>(Landroidx/core/provider/SelfDestructiveThread;Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/Callable;Ljava/util/concurrent/locks/ReentrantLock;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/locks/Condition;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.androidx.core.provider.SelfDestructiveThread$3) self).this$0 = arg1;
        ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$holder = arg2;
        ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$callable = arg3;
        ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$lock = arg4;
        ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$running = arg5;
        ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$cond = arg6;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$holder;
                        o1 = ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$callable;
                        o1 = ((api.java.util.concurrent.Callable) o1).call();
                        ((api.java.util.concurrent.atomic.AtomicReference) o0).set(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    o0 = ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).lock();
                case 2:
                    try {
                        o0 = ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$running;
                        i1 = 0;
                        o1 = null;
                        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                        o0 = ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$cond;
                        ((api.java.util.concurrent.locks.Condition) o0).signal();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    o0 = ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).unlock();
                    return;
                case 4:
                    o0 = caughtError;
                    o1 = ((api.androidx.core.provider.SelfDestructiveThread$3) self).val$lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o1).unlock();
                    throw (Throwable) o0;
            }
        }
    }
}
