package lowered.androidx.work.impl;

/** androidx.work.impl.WorkerWrapper$1 */
public final class WorkerWrapper$1 {
    /** Landroidx/work/impl/WorkerWrapper; */
    public Object this$0;
    /** La6/a; */
    public Object val$runExpedited;

    /** <init>(Landroidx/work/impl/WorkerWrapper;La6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.WorkerWrapper$1) self).this$0 = arg1;
        ((api.androidx.work.impl.WorkerWrapper$1) self).val$runExpedited = arg2;
        ((api.java.lang.Object) self).$init();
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
                    o0 = ((api.androidx.work.impl.WorkerWrapper$1) self).this$0;
                    o0 = ((api.androidx.work.impl.WorkerWrapper) o0).mWorkerResultFuture;
                    i0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).isCancelled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper$1) self).val$runExpedited;
                        ((api.java.util.concurrent.Future) o0).get();
                        o0 = api.androidx.work.Logger.get();
                        o1 = api.androidx.work.impl.WorkerWrapper.TAG;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Starting work for ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = ((api.androidx.work.impl.WorkerWrapper$1) self).this$0;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) o3).mWorkSpec;
                        o3 = ((api.androidx.work.impl.model.WorkSpec) o3).workerClassName;
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.androidx.work.Logger) o0).debug(o1, o2);
                        o0 = ((api.androidx.work.impl.WorkerWrapper$1) self).this$0;
                        o1 = ((api.androidx.work.impl.WorkerWrapper) o0).mWorkerResultFuture;
                        o0 = ((api.androidx.work.impl.WorkerWrapper) o0).mWorker;
                        o0 = ((api.androidx.work.ListenableWorker) o0).startWork();
                        ((api.androidx.work.impl.utils.futures.SettableFuture) o1).setFuture(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = ((api.androidx.work.impl.WorkerWrapper$1) self).this$0;
                    o1 = ((api.androidx.work.impl.WorkerWrapper) o1).mWorkerResultFuture;
                    ((api.androidx.work.impl.utils.futures.SettableFuture) o1).setException(o0);
                case 5:
                    return;
            }
        }
    }
}
