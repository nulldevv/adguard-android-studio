package lowered.androidx.work.impl.utils;

/** WorkForegroundRunnable.java (androidx.work.impl.utils.WorkForegroundRunnable$1) */
public final class WorkForegroundRunnable$1 {
    /** Landroidx/work/impl/utils/WorkForegroundRunnable; */
    public Object this$0;
    /** Landroidx/work/impl/utils/futures/SettableFuture; */
    public Object val$foregroundFuture;

    /** <init>(Landroidx/work/impl/utils/WorkForegroundRunnable;Landroidx/work/impl/utils/futures/SettableFuture;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.utils.WorkForegroundRunnable$1) self).this$0 = arg1;
        ((api.androidx.work.impl.utils.WorkForegroundRunnable$1) self).val$foregroundFuture = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.WorkForegroundRunnable$1) self).this$0;
                    o0 = ((api.androidx.work.impl.utils.WorkForegroundRunnable) o0).mFuture;
                    i0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).isCancelled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = ((api.androidx.work.impl.utils.WorkForegroundRunnable$1) self).val$foregroundFuture;
                        o0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).get();
                        o0 = bridge.Runtime.cast(o0, api.androidx.work.ForegroundInfo.class);
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.utils.WorkForegroundRunnable.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Updating notification for ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.androidx.work.impl.utils.WorkForegroundRunnable$1) self).this$0;
                        o4 = ((api.androidx.work.impl.utils.WorkForegroundRunnable) o4).mWorkSpec;
                        o4 = ((api.androidx.work.impl.model.WorkSpec) o4).workerClassName;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        o1 = ((api.androidx.work.impl.utils.WorkForegroundRunnable$1) self).this$0;
                        o2 = ((api.androidx.work.impl.utils.WorkForegroundRunnable) o1).mFuture;
                        o3 = ((api.androidx.work.impl.utils.WorkForegroundRunnable) o1).mForegroundUpdater;
                        o4 = ((api.androidx.work.impl.utils.WorkForegroundRunnable) o1).mContext;
                        o1 = ((api.androidx.work.impl.utils.WorkForegroundRunnable) o1).mWorker;
                        o1 = ((api.androidx.work.ListenableWorker) o1).getId();
                        o0 = ((api.androidx.work.ForegroundUpdater) o3).setForegroundAsync(o4, o1, o0);
                        ((api.androidx.work.impl.utils.futures.SettableFuture) o2).setFuture(o0);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Worker was marked important (";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.androidx.work.impl.utils.WorkForegroundRunnable$1) self).this$0;
                        o1 = ((api.androidx.work.impl.utils.WorkForegroundRunnable) o1).mWorkSpec;
                        o1 = ((api.androidx.work.impl.model.WorkSpec) o1).workerClassName;
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ") but did not provide ForegroundInfo";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        o1 = api.java.lang.IllegalStateException.$allocate();
                        ((api.java.lang.IllegalStateException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    o1 = ((api.androidx.work.impl.utils.WorkForegroundRunnable$1) self).this$0;
                    o1 = ((api.androidx.work.impl.utils.WorkForegroundRunnable) o1).mFuture;
                    ((api.androidx.work.impl.utils.futures.SettableFuture) o1).setException(o0);
                case 7:
                    return;
            }
        }
    }
}
