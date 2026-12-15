package lowered.androidx.core.provider;

/** SelfDestructiveThread.java (androidx.core.provider.SelfDestructiveThread$2) */
public final class SelfDestructiveThread$2 {
    /** Landroidx/core/provider/SelfDestructiveThread; */
    public Object this$0;
    /** Ljava/util/concurrent/Callable; */
    public Object val$callable;
    /** Landroid/os/Handler; */
    public Object val$calleeHandler;
    /** Landroidx/core/provider/SelfDestructiveThread$ReplyCallback; */
    public Object val$reply;

    /** <init>(Landroidx/core/provider/SelfDestructiveThread;Ljava/util/concurrent/Callable;Landroid/os/Handler;Landroidx/core/provider/SelfDestructiveThread$ReplyCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.core.provider.SelfDestructiveThread$2) self).this$0 = arg1;
        ((api.androidx.core.provider.SelfDestructiveThread$2) self).val$callable = arg2;
        ((api.androidx.core.provider.SelfDestructiveThread$2) self).val$calleeHandler = arg3;
        ((api.androidx.core.provider.SelfDestructiveThread$2) self).val$reply = arg4;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.core.provider.SelfDestructiveThread$2) self).val$callable;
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
                    o1 = ((api.androidx.core.provider.SelfDestructiveThread$2) self).val$calleeHandler;
                    o2 = api.androidx.core.provider.SelfDestructiveThread$2$1.$allocate();
                    ((api.androidx.core.provider.SelfDestructiveThread$2$1) o2).$init(self, o0);
                    ((api.android.os.Handler) o1).post(o2);
                    return;
            }
        }
    }
}
