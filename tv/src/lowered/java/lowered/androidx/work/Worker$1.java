package lowered.androidx.work;

/** Worker.java (androidx.work.Worker$1) */
public final class Worker$1 {
    /** Landroidx/work/Worker; */
    public Object this$0;

    /** <init>(Landroidx/work/Worker;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.work.Worker$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.work.Worker$1) self).this$0;
                        o0 = ((api.androidx.work.Worker) o0).doWork();
                        o1 = ((api.androidx.work.Worker$1) self).this$0;
                        o1 = ((api.androidx.work.Worker) o1).mFuture;
                        ((api.androidx.work.impl.utils.futures.SettableFuture) o1).set(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.androidx.work.Worker$1) self).this$0;
                    o1 = ((api.androidx.work.Worker) o1).mFuture;
                    ((api.androidx.work.impl.utils.futures.SettableFuture) o1).setException(o0);
                case 3:
                    return;
            }
        }
    }
}
