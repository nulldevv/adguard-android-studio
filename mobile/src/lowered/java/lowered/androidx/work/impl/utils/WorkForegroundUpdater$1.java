package lowered.androidx.work.impl.utils;

/** WorkForegroundUpdater.java (androidx.work.impl.utils.WorkForegroundUpdater$1) */
public final class WorkForegroundUpdater$1 {
    /** Landroidx/work/impl/utils/WorkForegroundUpdater; */
    public Object this$0;
    /** Landroid/content/Context; */
    public Object val$context;
    /** Landroidx/work/ForegroundInfo; */
    public Object val$foregroundInfo;
    /** Landroidx/work/impl/utils/futures/SettableFuture; */
    public Object val$future;
    /** Ljava/util/UUID; */
    public Object val$id;

    /** <init>(Landroidx/work/impl/utils/WorkForegroundUpdater;Landroidx/work/impl/utils/futures/SettableFuture;Ljava/util/UUID;Landroidx/work/ForegroundInfo;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).this$0 = arg1;
        ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$future = arg2;
        ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$id = arg3;
        ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$foregroundInfo = arg4;
        ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$context = arg5;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$future;
                        i0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).isCancelled();
                        if (i0 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$id;
                        o0 = ((api.java.util.UUID) o0).$toString();
                        o1 = ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).this$0;
                        o1 = ((api.androidx.work.impl.utils.WorkForegroundUpdater) o1).mWorkSpecDao;
                        o1 = ((api.androidx.work.impl.model.WorkSpecDao) o1).getWorkSpec(o0);
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.androidx.work.impl.model.WorkSpec) o1).state;
                        i2 = ((api.androidx.work.WorkInfo$State) o2).isFinished();
                        if (i2 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).this$0;
                        o2 = ((api.androidx.work.impl.utils.WorkForegroundUpdater) o2).mForegroundProcessor;
                        o3 = ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$foregroundInfo;
                        ((api.androidx.work.impl.foreground.ForegroundProcessor) o2).startForeground(o0, o3);
                        o0 = ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$context;
                        o1 = api.androidx.work.impl.model.WorkSpecKt.generationalId(o1);
                        o2 = ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$foregroundInfo;
                        o0 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.createNotifyIntent(o0, o1, o2);
                        o1 = ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$context;
                        ((api.android.content.Context) o1).startService(o0);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = "Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.";
                        o1 = api.java.lang.IllegalStateException.$allocate();
                        ((api.java.lang.IllegalStateException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$future;
                        i1 = 0;
                        o1 = null;
                        ((api.androidx.work.impl.utils.futures.SettableFuture) o0).set(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = ((api.androidx.work.impl.utils.WorkForegroundUpdater$1) self).val$future;
                    ((api.androidx.work.impl.utils.futures.SettableFuture) o1).setException(o0);
                case 9:
                    return;
            }
        }
    }
}
