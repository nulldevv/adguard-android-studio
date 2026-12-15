package lowered.androidx.work.impl.utils;

/** CancelWorkRunnable.java (androidx.work.impl.utils.CancelWorkRunnable) */
public abstract class CancelWorkRunnable {
    /** Landroidx/work/impl/OperationImpl; */
    public Object mOperation;

    /** runInternal()V */
    public abstract void runInternal();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.work.impl.OperationImpl.$allocate();
        ((api.androidx.work.impl.OperationImpl) o0).$init();
        ((api.androidx.work.impl.utils.CancelWorkRunnable) self).mOperation = o0;
        return;
    }

    /** forAll(Landroidx/work/impl/WorkManagerImpl;)Landroidx/work/impl/utils/CancelWorkRunnable; */
    public static Object forAll(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.utils.CancelWorkRunnable$4.$allocate();
        ((api.androidx.work.impl.utils.CancelWorkRunnable$4) o0).$init(arg1);
        return o0;
    }

    /** forId(Ljava/util/UUID;Landroidx/work/impl/WorkManagerImpl;)Landroidx/work/impl/utils/CancelWorkRunnable; */
    public static Object forId(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.utils.CancelWorkRunnable$1.$allocate();
        ((api.androidx.work.impl.utils.CancelWorkRunnable$1) o0).$init(arg2, arg1);
        return o0;
    }

    /** forName(Ljava/lang/String;Landroidx/work/impl/WorkManagerImpl;Z)Landroidx/work/impl/utils/CancelWorkRunnable; */
    public static Object forName(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.utils.CancelWorkRunnable$3.$allocate();
        ((api.androidx.work.impl.utils.CancelWorkRunnable$3) o0).$init(arg2, arg1, arg3);
        return o0;
    }

    /** forTag(Ljava/lang/String;Landroidx/work/impl/WorkManagerImpl;)Landroidx/work/impl/utils/CancelWorkRunnable; */
    public static Object forTag(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.utils.CancelWorkRunnable$2.$allocate();
        ((api.androidx.work.impl.utils.CancelWorkRunnable$2) o0).$init(arg2, arg1);
        return o0;
    }

    /** iterativelyCancelWorkAndDependents(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V */
    public static void iterativelyCancelWorkAndDependents(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase) arg1).workSpecDao();
                    arg1 = ((api.androidx.work.impl.WorkDatabase) arg1).dependencyDao();
                    o1 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o1).$init();
                    ((api.java.util.LinkedList) o1).add(arg2);
                case 1:
                    iA2 = ((api.java.util.AbstractCollection) o1).isEmpty();
                    if (iA2 != 0) { block = 6; continue; }
                case 2:
                    arg2 = ((api.java.util.LinkedList) o1).remove();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getState(arg2);
                    o3 = api.androidx.work.WorkInfo$State.SUCCEEDED;
                    if (o2 == o3) { block = 5; continue; }
                case 3:
                    o3 = api.androidx.work.WorkInfo$State.FAILED;
                    if (o2 == o3) { block = 5; continue; }
                case 4:
                    ((api.androidx.work.impl.model.WorkSpecDao) o0).setCancelledState(arg2);
                case 5:
                    arg2 = ((api.androidx.work.impl.model.DependencyDao) arg1).getDependentWorkIds(arg2);
                    ((api.java.util.LinkedList) o1).addAll(arg2);
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** cancel(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;)V */
    public static void cancel(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getWorkDatabase();
                    ((api.androidx.work.impl.utils.CancelWorkRunnable) self).iterativelyCancelWorkAndDependents(o0, arg2);
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getProcessor();
                    i1 = 1;
                    ((api.androidx.work.impl.Processor) o0).stopAndCancelWork(arg2, i1);
                    arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getSchedulers();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.impl.Scheduler.class);
                    ((api.androidx.work.impl.Scheduler) o0).cancel(arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getOperation()Landroidx/work/Operation; */
    public static Object getOperation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.utils.CancelWorkRunnable) self).mOperation;
        return o0;
    }

    /** reschedulePendingWorkers(Landroidx/work/impl/WorkManagerImpl;)V */
    public static void reschedulePendingWorkers(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getConfiguration();
        o1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getWorkDatabase();
        arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getSchedulers();
        api.androidx.work.impl.Schedulers.schedule(o0, o1, arg1);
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
                        ((api.androidx.work.impl.utils.CancelWorkRunnable) self).runInternal();
                        o0 = ((api.androidx.work.impl.utils.CancelWorkRunnable) self).mOperation;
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
                    o1 = ((api.androidx.work.impl.utils.CancelWorkRunnable) self).mOperation;
                    o2 = api.androidx.work.Operation$State$FAILURE.$allocate();
                    ((api.androidx.work.Operation$State$FAILURE) o2).$init(o0);
                    ((api.androidx.work.impl.OperationImpl) o1).markState(o2);
                case 3:
                    return;
            }
        }
    }
}
