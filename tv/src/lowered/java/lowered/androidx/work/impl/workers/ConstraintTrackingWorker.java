package lowered.androidx.work.impl.workers;

/** ConstraintTrackingWorker.kt (androidx.work.impl.workers.ConstraintTrackingWorker) */
public final class ConstraintTrackingWorker {
    public volatile boolean areConstraintsUnmet;
    /** Landroidx/work/ListenableWorker; */
    public Object delegate;
    /** Landroidx/work/impl/utils/futures/SettableFuture; */
    public Object future;
    /** Ljava/lang/Object; */
    public Object lock;
    /** Landroidx/work/WorkerParameters; */
    public Object workerParameters;

    /** <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V */
    public static void initialize(Object self, Object appContext, Object workerParameters) throws Throwable {
        Object o0 = null;
        o0 = "appContext";
        api.kotlin.jvm.internal.Intrinsics.f(appContext, o0);
        o0 = "workerParameters";
        api.kotlin.jvm.internal.Intrinsics.f(workerParameters, o0);
        ((api.androidx.work.ListenableWorker) self).$init(appContext, workerParameters);
        ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).workerParameters = workerParameters;
        appContext = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) appContext).$init();
        ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).lock = appContext;
        appContext = api.androidx.work.impl.utils.futures.SettableFuture.create();
        ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).future = appContext;
        return;
    }

    /** a(LX7/n0;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.work.impl.workers.ConstraintTrackingWorker.setupAndRunConstraintTrackingWork$lambda$1(arg1);
        return;
    }

    /** b(Landroidx/work/impl/workers/ConstraintTrackingWorker;)V */
    public static void b(Object arg1) throws Throwable {
        api.androidx.work.impl.workers.ConstraintTrackingWorker.startWork$lambda$0(arg1);
        return;
    }

    /** c(Landroidx/work/impl/workers/ConstraintTrackingWorker;LW4/a;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        api.androidx.work.impl.workers.ConstraintTrackingWorker.setupAndRunConstraintTrackingWork$lambda$3(arg1, arg2);
        return;
    }

    /** setupAndRunConstraintTrackingWork()V */
    public static void setupAndRunConstraintTrackingWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).future;
                    i0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).isCancelled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.work.ListenableWorker) self).getInputData();
                    o1 = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME";
                    o0 = ((api.androidx.work.Data) o0).getString(o1);
                    o1 = api.androidx.work.Logger.get();
                    o2 = "get()";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    if (o0 == null) { block = 22; continue; }
                case 3:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 22; continue;
                case 5:
                    o2 = ((api.androidx.work.ListenableWorker) self).getWorkerFactory();
                    o3 = ((api.androidx.work.ListenableWorker) self).getApplicationContext();
                    o4 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).workerParameters;
                    o2 = ((api.androidx.work.WorkerFactory) o2).createWorkerWithDefaultFallback(o3, o0, o4);
                    ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).delegate = o2;
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$getTAG$p();
                    o2 = "No worker to delegate to.";
                    ((api.androidx.work.Logger) o1).debug(o0, o2);
                    o0 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).future;
                    o1 = "future";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$setFailed(o0);
                    return;
                case 7:
                    o2 = ((api.androidx.work.ListenableWorker) self).getApplicationContext();
                    o2 = api.androidx.work.impl.WorkManagerImpl.getInstance(o2);
                    o3 = "getInstance(applicationContext)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = ((api.androidx.work.impl.WorkManagerImpl) o2).getWorkDatabase();
                    o3 = ((api.androidx.work.impl.WorkDatabase) o3).workSpecDao();
                    o4 = ((api.androidx.work.ListenableWorker) self).getId();
                    o4 = ((api.java.util.UUID) o4).$toString();
                    o5 = "id.toString()";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o3 = ((api.androidx.work.impl.model.WorkSpecDao) o3).getWorkSpec(o4);
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).future;
                    o1 = "future";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$setFailed(o0);
                    return;
                case 9:
                    o4 = api.androidx.work.impl.constraints.WorkConstraintsTracker.$allocate();
                    o5 = ((api.androidx.work.impl.WorkManagerImpl) o2).getTrackers();
                    o6 = "workManagerImpl.trackers";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    ((api.androidx.work.impl.constraints.WorkConstraintsTracker) o4).$init(o5);
                    o2 = ((api.androidx.work.impl.WorkManagerImpl) o2).getWorkTaskExecutor();
                    o2 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o2).getTaskCoroutineDispatcher();
                    o5 = "workManagerImpl.workTask\u2026r.taskCoroutineDispatcher";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o5);
                    o2 = api.androidx.work.impl.constraints.WorkConstraintsTrackerKt.listen(o4, o3, o2, self);
                    o5 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).future;
                    o6 = api.d.b.$allocate();
                    ((api.d.b) o6).$init(o2);
                    o2 = api.androidx.work.impl.utils.SynchronousExecutor.$allocate();
                    ((api.androidx.work.impl.utils.SynchronousExecutor) o2).$init();
                    ((api.androidx.work.impl.utils.futures.AbstractFuture) o5).addListener(o6, o2);
                    i2 = ((api.androidx.work.impl.constraints.WorkConstraintsTracker) o4).areAllConstraintsMet(o3);
                    if (i2 == 0) { block = 20; continue; }
                case 10:
                    o2 = api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$getTAG$p();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Constraints met for delegate ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o3);
                case 11:
                    try {
                        o2 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).delegate;
                        api.kotlin.jvm.internal.Intrinsics.c(o2);
                        o2 = ((api.androidx.work.ListenableWorker) o2).startWork();
                        o3 = "delegate!!.startWork()";
                        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                        o3 = api.d.c.$allocate();
                        ((api.d.c) o3).$init(self, o2);
                        o4 = ((api.androidx.work.ListenableWorker) self).getBackgroundExecutor();
                        ((api.W4.ListenableFuture) o2).addListener(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 21; continue;
                case 13:
                    o2 = caughtError;
                    o3 = api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$getTAG$p();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Delegated worker ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = " threw exception in startWork.";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o1).debug(o3, o0, o2);
                    o0 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).lock;
                    bridge.Runtime.lock(o0);
                case 14:
                    try {
                        i2 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).areConstraintsUnmet;
                        if (i2 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    try {
                        o2 = api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$getTAG$p();
                        o3 = "Constraints were unmet, Retrying.";
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        o1 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).future;
                        o2 = "future";
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                        api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$setRetry(o1);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o1 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 17:
                    try {
                        o1 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).future;
                        o2 = "future";
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                        api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$setFailed(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 18:
                    bridge.Runtime.unlock(o0);
                    block = 21; continue;
                case 19:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
                case 20:
                    o2 = api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$getTAG$p();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Constraints not met for delegate ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ". Requesting retry.";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o0);
                    o0 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).future;
                    o1 = "future";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$setRetry(o0);
                case 21:
                    return;
                case 22:
                    o0 = api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$getTAG$p();
                    o2 = "No worker to delegate to.";
                    ((api.androidx.work.Logger) o1).error(o0, o2);
                    o0 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).future;
                    o1 = "future";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$setFailed(o0);
                    return;
            }
        }
    }

    /** setupAndRunConstraintTrackingWork$lambda$1(LX7/n0;)V */
    public static void setupAndRunConstraintTrackingWork$lambda$1(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "$job";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.X7.Job$n0) arg1).i(o0);
        return;
    }

    /** setupAndRunConstraintTrackingWork$lambda$3(Landroidx/work/impl/workers/ConstraintTrackingWorker;LW4/a;)V */
    public static void setupAndRunConstraintTrackingWork$lambda$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$innerFuture";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) arg1).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) arg1).areConstraintsUnmet;
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) arg1).future;
                        arg2 = "future";
                        api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                        api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$setRetry(arg1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) arg1).future;
                        ((api.androidx.work.impl.utils.futures.SettableFuture) arg1).setFuture(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** startWork$lambda$0(Landroidx/work/impl/workers/ConstraintTrackingWorker;)V */
    public static void startWork$lambda$0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.work.impl.workers.ConstraintTrackingWorker) arg1).setupAndRunConstraintTrackingWork();
        return;
    }

    /** getDelegate()Landroidx/work/ListenableWorker; */
    public static Object getDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).delegate;
        return o0;
    }

    /** onConstraintsStateChanged(Landroidx/work/impl/model/WorkSpec;Landroidx/work/impl/constraints/ConstraintsState;)V */
    public static void onConstraintsStateChanged(Object self, Object workSpec, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "workSpec";
                    api.kotlin.jvm.internal.Intrinsics.f(workSpec, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.workers.ConstraintTrackingWorkerKt.access$getTAG$p();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Constraints changed for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(workSpec);
                    workSpec = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, workSpec);
                    iA1 = (state instanceof api.androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 1:
                    workSpec = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).lock;
                    bridge.Runtime.lock(workSpec);
                    iA2 = 1;
                case 2:
                    try {
                        ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).areConstraintsUnmet = iA2;
                        state = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(workSpec);
                    block = 5; continue;
                case 4:
                    state = caughtError;
                    bridge.Runtime.unlock(workSpec);
                    throw (Throwable) state;
                case 5:
                    return;
            }
        }
    }

    /** onStopped()V */
    public static void onStopped(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.work.ListenableWorker) self).$parent$onStopped();
                    o0 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).delegate;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.androidx.work.ListenableWorker) o0).isStopped();
                    if (i1 != 0) { block = 6; continue; }
                case 2:
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 31;
                    if (i1 < i2) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.work.ListenableWorker) self).getStopReason();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.androidx.work.ListenableWorker) o0).stop(i1);
                case 6:
                    return;
            }
        }
    }

    /** startWork()LW4/a; */
    public static Object startWork(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.ListenableWorker) self).getBackgroundExecutor();
        o1 = api.d.a.$allocate();
        ((api.d.a) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.work.impl.workers.ConstraintTrackingWorker) self).future;
        o1 = "future";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }
}
