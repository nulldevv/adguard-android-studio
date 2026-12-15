package lowered.androidx.core.provider;

/** RequestExecutor.java (androidx.core.provider.RequestExecutor$ReplyRunnable) */
public final class RequestExecutor$ReplyRunnable {
    /** Ljava/util/concurrent/Callable; */
    public Object mCallable;
    /** Landroidx/core/util/Consumer; */
    public Object mConsumer;
    /** Landroid/os/Handler; */
    public Object mHandler;

    /** <init>(Landroid/os/Handler;Ljava/util/concurrent/Callable;Landroidx/core/util/Consumer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.provider.RequestExecutor$ReplyRunnable) self).mCallable = arg2;
        ((api.androidx.core.provider.RequestExecutor$ReplyRunnable) self).mConsumer = arg3;
        ((api.androidx.core.provider.RequestExecutor$ReplyRunnable) self).mHandler = arg1;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.core.provider.RequestExecutor$ReplyRunnable) self).mCallable;
                        o0 = ((api.java.util.concurrent.Callable) o0).call();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.core.provider.RequestExecutor$ReplyRunnable) self).mConsumer;
                    o2 = ((api.androidx.core.provider.RequestExecutor$ReplyRunnable) self).mHandler;
                    o3 = api.androidx.core.provider.RequestExecutor$ReplyRunnable$1.$allocate();
                    ((api.androidx.core.provider.RequestExecutor$ReplyRunnable$1) o3).$init(self, o1, o0);
                    ((api.android.os.Handler) o2).post(o3);
                    return;
            }
        }
    }
}
