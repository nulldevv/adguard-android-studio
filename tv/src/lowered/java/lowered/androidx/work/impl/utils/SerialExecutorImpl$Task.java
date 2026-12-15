package lowered.androidx.work.impl.utils;

/** SerialExecutorImpl.java (androidx.work.impl.utils.SerialExecutorImpl$Task) */
public final class SerialExecutorImpl$Task {
    /** Ljava/lang/Runnable; */
    public Object mRunnable;
    /** Landroidx/work/impl/utils/SerialExecutorImpl; */
    public Object mSerialExecutor;

    /** <init>(Landroidx/work/impl/utils/SerialExecutorImpl;Ljava/lang/Runnable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.utils.SerialExecutorImpl$Task) self).mSerialExecutor = arg1;
        ((api.androidx.work.impl.utils.SerialExecutorImpl$Task) self).mRunnable = arg2;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.work.impl.utils.SerialExecutorImpl$Task) self).mRunnable;
                        ((api.java.lang.Runnable) o0).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    o0 = ((api.androidx.work.impl.utils.SerialExecutorImpl$Task) self).mSerialExecutor;
                    o0 = ((api.androidx.work.impl.utils.SerialExecutorImpl) o0).mLock;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = ((api.androidx.work.impl.utils.SerialExecutorImpl$Task) self).mSerialExecutor;
                        ((api.androidx.work.impl.utils.SerialExecutorImpl) o1).scheduleNext();
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    throw (Throwable) o1;
                case 5:
                    o0 = caughtError;
                    o1 = ((api.androidx.work.impl.utils.SerialExecutorImpl$Task) self).mSerialExecutor;
                    o1 = ((api.androidx.work.impl.utils.SerialExecutorImpl) o1).mLock;
                    bridge.Runtime.lock(o1);
                case 6:
                    try {
                        o2 = ((api.androidx.work.impl.utils.SerialExecutorImpl$Task) self).mSerialExecutor;
                        ((api.androidx.work.impl.utils.SerialExecutorImpl) o2).scheduleNext();
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    throw (Throwable) o0;
                case 8:
                    o0 = caughtError;
                case 9:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    throw (Throwable) o0;
            }
        }
    }
}
