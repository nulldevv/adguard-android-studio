package lowered.androidx.work.impl.utils;

/** PruneWorkRunnable.java (androidx.work.impl.utils.PruneWorkRunnable) */
public final class PruneWorkRunnable {
    /** Landroidx/work/impl/OperationImpl; */
    public Object mOperation;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object mWorkManagerImpl;

    /** <init>(Landroidx/work/impl/WorkManagerImpl;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.utils.PruneWorkRunnable) self).mWorkManagerImpl = arg1;
        arg1 = api.androidx.work.impl.OperationImpl.$allocate();
        ((api.androidx.work.impl.OperationImpl) arg1).$init();
        ((api.androidx.work.impl.utils.PruneWorkRunnable) self).mOperation = arg1;
        return;
    }

    /** getOperation()Landroidx/work/Operation; */
    public static Object getOperation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.utils.PruneWorkRunnable) self).mOperation;
        return o0;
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
                        o0 = ((api.androidx.work.impl.utils.PruneWorkRunnable) self).mWorkManagerImpl;
                        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkDatabase();
                        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
                        ((api.androidx.work.impl.model.WorkSpecDao) o0).pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast();
                        o0 = ((api.androidx.work.impl.utils.PruneWorkRunnable) self).mOperation;
                        o1 = api.androidx.work.Operation.SUCCESS;
                        ((api.androidx.work.impl.OperationImpl) o0).markState(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.androidx.work.impl.utils.PruneWorkRunnable) self).mOperation;
                    o2 = api.androidx.work.Operation$State$FAILURE.$allocate();
                    ((api.androidx.work.Operation$State$FAILURE) o2).$init(o0);
                    ((api.androidx.work.impl.OperationImpl) o1).markState(o2);
                case 3:
                    return;
            }
        }
    }
}
