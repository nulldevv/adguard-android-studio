package lowered.androidx.work.impl;

/** WorkerWrapper.java (androidx.work.impl.WorkerWrapper) */
public final class WorkerWrapper {
    public static String TAG;
    /** Landroid/content/Context; */
    public Object mAppContext;
    /** Landroidx/work/Clock; */
    public Object mClock;
    /** Landroidx/work/Configuration; */
    public Object mConfiguration;
    /** Landroidx/work/impl/model/DependencyDao; */
    public Object mDependencyDao;
    /** Landroidx/work/impl/foreground/ForegroundProcessor; */
    public Object mForegroundProcessor;
    /** Landroidx/work/impl/utils/futures/SettableFuture; */
    public Object mFuture;
    public volatile int mInterrupted;
    /** Landroidx/work/ListenableWorker$Result; */
    public Object mResult;
    /** Landroidx/work/WorkerParameters$RuntimeExtras; */
    public Object mRuntimeExtras;
    /** Ljava/util/List; */
    public Object mTags;
    /** Landroidx/work/impl/WorkDatabase; */
    public Object mWorkDatabase;
    public String mWorkDescription;
    /** Landroidx/work/impl/model/WorkSpec; */
    public Object mWorkSpec;
    /** Landroidx/work/impl/model/WorkSpecDao; */
    public Object mWorkSpecDao;
    public String mWorkSpecId;
    /** Landroidx/work/impl/utils/taskexecutor/TaskExecutor; */
    public Object mWorkTaskExecutor;
    /** Landroidx/work/ListenableWorker; */
    public Object mWorker;
    /** Landroidx/work/impl/utils/futures/SettableFuture; */
    public Object mWorkerResultFuture;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "WorkerWrapper";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.WorkerWrapper.TAG = o0;
        return;
    }

    /** <init>(Landroidx/work/impl/WorkerWrapper$Builder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.work.ListenableWorker$Result.failure();
        ((api.androidx.work.impl.WorkerWrapper) self).mResult = o0;
        o0 = api.androidx.work.impl.utils.futures.SettableFuture.create();
        ((api.androidx.work.impl.WorkerWrapper) self).mFuture = o0;
        o0 = api.androidx.work.impl.utils.futures.SettableFuture.create();
        ((api.androidx.work.impl.WorkerWrapper) self).mWorkerResultFuture = o0;
        i0 = -256;
        ((api.androidx.work.impl.WorkerWrapper) self).mInterrupted = i0;
        o0 = ((api.androidx.work.impl.WorkerWrapper$Builder) arg1).mAppContext;
        ((api.androidx.work.impl.WorkerWrapper) self).mAppContext = o0;
        o0 = ((api.androidx.work.impl.WorkerWrapper$Builder) arg1).mWorkTaskExecutor;
        ((api.androidx.work.impl.WorkerWrapper) self).mWorkTaskExecutor = o0;
        o0 = ((api.androidx.work.impl.WorkerWrapper$Builder) arg1).mForegroundProcessor;
        ((api.androidx.work.impl.WorkerWrapper) self).mForegroundProcessor = o0;
        o0 = ((api.androidx.work.impl.WorkerWrapper$Builder) arg1).mWorkSpec;
        ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec = o0;
        o0 = ((api.androidx.work.impl.model.WorkSpec) o0).id;
        ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId = o0;
        o0 = ((api.androidx.work.impl.WorkerWrapper$Builder) arg1).mRuntimeExtras;
        ((api.androidx.work.impl.WorkerWrapper) self).mRuntimeExtras = o0;
        o0 = ((api.androidx.work.impl.WorkerWrapper$Builder) arg1).mWorker;
        ((api.androidx.work.impl.WorkerWrapper) self).mWorker = o0;
        o0 = ((api.androidx.work.impl.WorkerWrapper$Builder) arg1).mConfiguration;
        ((api.androidx.work.impl.WorkerWrapper) self).mConfiguration = o0;
        o0 = ((api.androidx.work.Configuration) o0).getClock();
        ((api.androidx.work.impl.WorkerWrapper) self).mClock = o0;
        o0 = ((api.androidx.work.impl.WorkerWrapper$Builder) arg1).mWorkDatabase;
        ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase = o0;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
        ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao = o0;
        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).dependencyDao();
        ((api.androidx.work.impl.WorkerWrapper) self).mDependencyDao = o0;
        arg1 = api.androidx.work.impl.WorkerWrapper$Builder.access$000(arg1);
        ((api.androidx.work.impl.WorkerWrapper) self).mTags = arg1;
        return;
    }

    /** a(Landroidx/work/impl/WorkerWrapper;La6/a;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.WorkerWrapper) arg1).lambda$runWorker$0(arg2);
        return;
    }

    /** createWorkDescription(Ljava/util/List;)Ljava/lang/String; */
    public static Object createWorkDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "Work [ id=";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ", tags={ ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                    i1 = 1;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    o3 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 6:
                    arg1 = " } ]";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** handleResult(Landroidx/work/ListenableWorker$Result;)V */
    public static void handleResult(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.work.ListenableWorker$Result$Success ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.WorkerWrapper.TAG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Worker result SUCCESS for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDescription;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.work.Logger) arg1).info(o0, o1);
                    arg1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    iA1 = ((api.androidx.work.impl.model.WorkSpec) arg1).isPeriodic();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.work.impl.WorkerWrapper) self).resetPeriodicAndResolve();
                    block = 9; continue;
                case 3:
                    ((api.androidx.work.impl.WorkerWrapper) self).setSucceededAndResolve();
                    block = 9; continue;
                case 4:
                    iA1 = (arg1 instanceof api.androidx.work.ListenableWorker$Result$Retry ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.WorkerWrapper.TAG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Worker result RETRY for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDescription;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.work.Logger) arg1).info(o0, o1);
                    ((api.androidx.work.impl.WorkerWrapper) self).rescheduleAndResolve();
                    block = 9; continue;
                case 6:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.WorkerWrapper.TAG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Worker result FAILURE for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDescription;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.work.Logger) arg1).info(o0, o1);
                    arg1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    iA1 = ((api.androidx.work.impl.model.WorkSpec) arg1).isPeriodic();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.work.impl.WorkerWrapper) self).resetPeriodicAndResolve();
                    block = 9; continue;
                case 8:
                    ((api.androidx.work.impl.WorkerWrapper) self).setFailedAndResolve();
                case 9:
                    return;
            }
        }
    }

    /** iterativelyFailWorkAndDependents(Ljava/lang/String;)V */
    public static void iterativelyFailWorkAndDependents(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    ((api.java.util.LinkedList) o0).add(arg1);
                case 1:
                    iA1 = ((api.java.util.AbstractCollection) o0).isEmpty();
                    if (iA1 != 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.java.util.LinkedList) o0).remove();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao) o1).getState(arg1);
                    o2 = api.androidx.work.WorkInfo$State.CANCELLED;
                    if (o1 == o2) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                    o2 = api.androidx.work.WorkInfo$State.FAILED;
                    ((api.androidx.work.impl.model.WorkSpecDao) o1).setState(o2, arg1);
                case 4:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mDependencyDao;
                    arg1 = ((api.androidx.work.impl.model.DependencyDao) o1).getDependentWorkIds(arg1);
                    ((api.java.util.LinkedList) o0).addAll(arg1);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** lambda$runWorker$0(La6/a;)V */
    public static void lambda$runWorker$0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkerResultFuture;
                    i0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).isCancelled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.java.util.concurrent.Future) arg1).cancel(i0);
                case 2:
                    return;
            }
        }
    }

    /** rescheduleAndResolve()V */
    public static void rescheduleAndResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                    i0 = 1;
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = api.androidx.work.WorkInfo$State.ENQUEUED;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).setState(o2, o3);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mClock;
                        l3 = ((api.androidx.work.Clock) o3).currentTimeMillis();
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).setLastEnqueueTime(o2, l3);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                        i3 = ((api.androidx.work.impl.model.WorkSpec) o3).getNextScheduleTimeOverrideGeneration();
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).resetWorkSpecNextScheduleTimeOverride(o2, i3);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        l3 = -1L;
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).markWorkSpecScheduled(o2, l3);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                    return;
                case 3:
                    o1 = caughtError;
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                    throw (Throwable) o1;
            }
        }
    }

    /** resetPeriodicAndResolve()V */
    public static void resetPeriodicAndResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mClock;
                        l3 = ((api.androidx.work.Clock) o3).currentTimeMillis();
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).setLastEnqueueTime(o2, l3);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = api.androidx.work.WorkInfo$State.ENQUEUED;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).setState(o2, o3);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).resetWorkSpecRunAttemptCount(o2);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                        i3 = ((api.androidx.work.impl.model.WorkSpec) o3).getNextScheduleTimeOverrideGeneration();
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).resetWorkSpecNextScheduleTimeOverride(o2, i3);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).incrementPeriodCount(o2);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        l3 = -1L;
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).markWorkSpecScheduled(o2, l3);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                    return;
                case 3:
                    o1 = caughtError;
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                    throw (Throwable) o1;
            }
        }
    }

    /** resolve(Z)V */
    public static void resolve(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 1:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
                        i0 = ((api.androidx.work.impl.model.WorkSpecDao) o0).hasUnfinishedWork();
                        if (i0 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mAppContext;
                        o1 = api.androidx.work.impl.background.systemalarm.RescheduleReceiver.class;
                        i2 = 0;
                        o2 = null;
                        api.androidx.work.impl.utils.PackageManagerHelper.setComponentEnabled(o0, o1, i2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        if (arg1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o1 = api.androidx.work.WorkInfo$State.ENQUEUED;
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkSpecDao) o0).setState(o1, o2);
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        i2 = ((api.androidx.work.impl.WorkerWrapper) self).mInterrupted;
                        ((api.androidx.work.impl.model.WorkSpecDao) o0).setStopReason(o1, i2);
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        l2 = -1L;
                        ((api.androidx.work.impl.model.WorkSpecDao) o0).markWorkSpecScheduled(o1, l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mFuture;
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    ((api.androidx.work.impl.utils.futures.SettableFuture) o0).set(oA1);
                    return;
                case 8:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    throw (Throwable) oA1;
            }
        }
    }

    /** resolveIncorrectStatus()V */
    public static void resolveIncorrectStatus(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getState(o1);
                    o1 = api.androidx.work.WorkInfo$State.RUNNING;
                    o2 = "Status for ";
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.WorkerWrapper.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = " is RUNNING; not doing any work and rescheduling for later execution";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    i0 = 1;
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                    block = 3; continue;
                case 2:
                    o1 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.WorkerWrapper.TAG;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = " is ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    o0 = " ; not doing any work";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o1).debug(o3, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                case 3:
                    return;
            }
        }
    }

    /** runWorker()V */
    public static void runWorker(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.work.impl.WorkerWrapper) self).tryCheckForInterruptionAndResolve();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                        o1 = ((api.androidx.work.impl.model.WorkSpec) o0).state;
                        o2 = api.androidx.work.WorkInfo$State.ENQUEUED;
                        if (o1 == o2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.work.impl.WorkerWrapper) self).resolveIncorrectStatus();
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                        o0 = api.androidx.work.Logger.get();
                        o1 = api.androidx.work.impl.WorkerWrapper.TAG;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                        o3 = ((api.androidx.work.impl.model.WorkSpec) o3).workerClassName;
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = " is not in ENQUEUED state. Nothing more to do";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.androidx.work.Logger) o0).debug(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    return;
                case 6:
                    o0 = caughtError;
                    block = 31; continue;
                case 7:
                    try {
                        i0 = ((api.androidx.work.impl.model.WorkSpec) o0).isPeriodic();
                        if (i0 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                        i0 = ((api.androidx.work.impl.model.WorkSpec) o0).isBackedOff();
                        if (i0 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mClock;
                        l0 = ((api.androidx.work.Clock) o0).currentTimeMillis();
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                        l2 = ((api.androidx.work.impl.model.WorkSpec) o2).calculateNextRunTime();
                        i0 = Long.compare(l0, l2);
                        if (i0 >= 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o0 = api.androidx.work.Logger.get();
                        o1 = api.androidx.work.impl.WorkerWrapper.TAG;
                        o2 = "Delaying execution for %s because it is being executed before schedule.";
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                        o3 = ((api.androidx.work.impl.model.WorkSpec) o3).workerClassName;
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        o2 = api.java.lang.String.format(o2, o3);
                        ((api.androidx.work.Logger) o0).debug(o1, o2);
                        i0 = 1;
                        ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    return;
                case 12:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    i0 = ((api.androidx.work.impl.model.WorkSpec) o0).isPeriodic();
                    if (i0 == 0) { block = 16; continue; }
                case 14:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    o0 = ((api.androidx.work.impl.model.WorkSpec) o0).input;
                case 15:
                    o3 = o0;
                    block = 19; continue;
                case 16:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mConfiguration;
                    o0 = ((api.androidx.work.Configuration) o0).getInputMergerFactory();
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    o1 = ((api.androidx.work.impl.model.WorkSpec) o1).inputMergerClassName;
                    o0 = ((api.androidx.work.InputMergerFactory) o0).createInputMergerWithDefaultFallback(o1);
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.WorkerWrapper.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Could not create Input Merger ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) o3).inputMergerClassName;
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).error(o1, o2);
                    ((api.androidx.work.impl.WorkerWrapper) self).setFailedAndResolve();
                    return;
                case 18:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    o2 = ((api.androidx.work.impl.model.WorkSpec) o2).input;
                    ((api.java.util.List) o1).add(o2);
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                    o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao) o2).getInputsFromPrerequisites(o3);
                    ((api.java.util.List) o1).addAll(o2);
                    o0 = ((api.androidx.work.InputMerger) o0).merge(o1);
                    block = 15; continue;
                case 19:
                    o0 = api.androidx.work.WorkerParameters.$allocate();
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                    o2 = api.java.util.UUID.fromString(o1);
                    o4 = ((api.androidx.work.impl.WorkerWrapper) self).mTags;
                    o5 = ((api.androidx.work.impl.WorkerWrapper) self).mRuntimeExtras;
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    i6 = ((api.androidx.work.impl.model.WorkSpec) o1).runAttemptCount;
                    i7 = ((api.androidx.work.impl.model.WorkSpec) o1).getGeneration();
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mConfiguration;
                    o8 = ((api.androidx.work.Configuration) o1).getExecutor();
                    o9 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkTaskExecutor;
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mConfiguration;
                    o10 = ((api.androidx.work.Configuration) o1).getWorkerFactory();
                    o11 = api.androidx.work.impl.utils.WorkProgressUpdater.$allocate();
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    o12 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkTaskExecutor;
                    ((api.androidx.work.impl.utils.WorkProgressUpdater) o11).$init(o1, o12);
                    o12 = api.androidx.work.impl.utils.WorkForegroundUpdater.$allocate();
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    o13 = ((api.androidx.work.impl.WorkerWrapper) self).mForegroundProcessor;
                    o14 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkTaskExecutor;
                    ((api.androidx.work.impl.utils.WorkForegroundUpdater) o12).$init(o1, o13, o14);
                    o1 = o0;
                    ((api.androidx.work.WorkerParameters) o1).$init(o2, o3, o4, o5, i6, i7, o8, o9, o10, o11, o12);
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorker;
                    if (o1 != null) { block = 21; continue; }
                case 20:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mConfiguration;
                    o1 = ((api.androidx.work.Configuration) o1).getWorkerFactory();
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mAppContext;
                    o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) o3).workerClassName;
                    o1 = ((api.androidx.work.WorkerFactory) o1).createWorkerWithDefaultFallback(o2, o3, o0);
                    ((api.androidx.work.impl.WorkerWrapper) self).mWorker = o1;
                case 21:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorker;
                    if (o1 != null) { block = 23; continue; }
                case 22:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.WorkerWrapper.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Could not create Worker ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) o3).workerClassName;
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).error(o1, o2);
                    ((api.androidx.work.impl.WorkerWrapper) self).setFailedAndResolve();
                    return;
                case 23:
                    i1 = ((api.androidx.work.ListenableWorker) o1).isUsed();
                    if (i1 == 0) { block = 25; continue; }
                case 24:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.WorkerWrapper.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Received an already-used Worker ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) o3).workerClassName;
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "; Worker Factory should return new instances";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).error(o1, o2);
                    ((api.androidx.work.impl.WorkerWrapper) self).setFailedAndResolve();
                    return;
                case 25:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorker;
                    ((api.androidx.work.ListenableWorker) o1).setUsed();
                    i1 = ((api.androidx.work.impl.WorkerWrapper) self).trySetRunning();
                    if (i1 == 0) { block = 29; continue; }
                case 26:
                    i1 = ((api.androidx.work.impl.WorkerWrapper) self).tryCheckForInterruptionAndResolve();
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    return;
                case 28:
                    o1 = api.androidx.work.impl.utils.WorkForegroundRunnable.$allocate();
                    o3 = ((api.androidx.work.impl.WorkerWrapper) self).mAppContext;
                    o4 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    o5 = ((api.androidx.work.impl.WorkerWrapper) self).mWorker;
                    o6 = ((api.androidx.work.WorkerParameters) o0).getForegroundUpdater();
                    o7 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkTaskExecutor;
                    o2 = o1;
                    ((api.androidx.work.impl.utils.WorkForegroundRunnable) o2).$init(o3, o4, o5, o6, o7);
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkTaskExecutor;
                    o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getMainThreadExecutor();
                    ((api.java.util.concurrent.Executor) o0).execute(o1);
                    o0 = ((api.androidx.work.impl.utils.WorkForegroundRunnable) o1).getFuture();
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkerResultFuture;
                    o2 = api.androidx.work.impl.j.$allocate();
                    ((api.androidx.work.impl.j) o2).$init(self, o0);
                    o3 = api.androidx.work.impl.utils.SynchronousExecutor.$allocate();
                    ((api.androidx.work.impl.utils.SynchronousExecutor) o3).$init();
                    ((api.androidx.work.impl.utils.futures.AbstractFuture) o1).addListener(o2, o3);
                    o1 = api.androidx.work.impl.WorkerWrapper$1.$allocate();
                    ((api.androidx.work.impl.WorkerWrapper$1) o1).$init(self, o0);
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkTaskExecutor;
                    o2 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o2).getMainThreadExecutor();
                    ((api.a6.ListenableFuture) o0).addListener(o1, o2);
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDescription;
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkerResultFuture;
                    o2 = api.androidx.work.impl.WorkerWrapper$2.$allocate();
                    ((api.androidx.work.impl.WorkerWrapper$2) o2).$init(self, o0);
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkTaskExecutor;
                    o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getSerialTaskExecutor();
                    ((api.androidx.work.impl.utils.futures.AbstractFuture) o1).addListener(o2, o0);
                    block = 30; continue;
                case 29:
                    ((api.androidx.work.impl.WorkerWrapper) self).resolveIncorrectStatus();
                case 30:
                    return;
                case 31:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    throw (Throwable) o0;
            }
        }
    }

    /** setSucceededAndResolve()V */
    public static void setSucceededAndResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i4 = 0, i5 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o2 = api.androidx.work.WorkInfo$State.SUCCEEDED;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkSpecDao) o1).setState(o2, o3);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mResult;
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.ListenableWorker$Result$Success.class);
                        o1 = ((api.androidx.work.ListenableWorker$Result$Success) o1).getOutputData();
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkSpecDao) o2).setOutput(o3, o1);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mClock;
                        l1 = ((api.androidx.work.Clock) o1).currentTimeMillis();
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mDependencyDao;
                        o4 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        o3 = ((api.androidx.work.impl.model.DependencyDao) o3).getDependentWorkIds(o4);
                        o3 = ((api.java.util.List) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        o5 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o5 = ((api.androidx.work.impl.model.WorkSpecDao) o5).getState(o4);
                        o6 = api.androidx.work.WorkInfo$State.BLOCKED;
                        if (o5 != o6) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o5 = ((api.androidx.work.impl.WorkerWrapper) self).mDependencyDao;
                        i5 = ((api.androidx.work.impl.model.DependencyDao) o5).hasCompletedAllPrerequisites(o4);
                        if (i5 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o5 = api.androidx.work.Logger.get();
                        o6 = api.androidx.work.impl.WorkerWrapper.TAG;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Setting status to enqueued for ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(o4);
                        o7 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.androidx.work.Logger) o5).info(o6, o7);
                        o5 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o6 = api.androidx.work.WorkInfo$State.ENQUEUED;
                        ((api.androidx.work.impl.model.WorkSpecDao) o5).setState(o6, o4);
                        o5 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        ((api.androidx.work.impl.model.WorkSpecDao) o5).setLastEnqueueTime(o4, l1);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                    return;
                case 9:
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                    throw (Throwable) o1;
            }
        }
    }

    /** tryCheckForInterruptionAndResolve()Z */
    public static int tryCheckForInterruptionAndResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.work.impl.WorkerWrapper) self).mInterrupted;
                    i1 = -256;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.WorkerWrapper.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Work interrupted for ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDescription;
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, o3);
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getState(o1);
                    i1 = 1;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i2);
                    block = 4; continue;
                case 3:
                    i0 = ((api.androidx.work.WorkInfo$State) o0).isFinished();
                    i0 = i0 ^ i1;
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                case 4:
                    return i1;
                case 5:
                    return i2;
            }
        }
    }

    /** trySetRunning()Z */
    public static int trySetRunning(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 1:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getState(o1);
                        o1 = api.androidx.work.WorkInfo$State.ENQUEUED;
                        if (o0 != o1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o1 = api.androidx.work.WorkInfo$State.RUNNING;
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkSpecDao) o0).setState(o1, o2);
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkSpecDao) o0).incrementWorkSpecRunAttemptCount(o1);
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        i2 = -256;
                        ((api.androidx.work.impl.model.WorkSpecDao) o0).setStopReason(o1, i2);
                        i0 = 1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = 0;
                        o0 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    return i0;
                case 7:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    throw (Throwable) o0;
            }
        }
    }

    /** getFuture()La6/a; */
    public static Object getFuture(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mFuture;
        return o0;
    }

    /** getWorkGenerationalId()Landroidx/work/impl/model/WorkGenerationalId; */
    public static Object getWorkGenerationalId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
        o0 = api.androidx.work.impl.model.WorkSpecKt.generationalId(o0);
        return o0;
    }

    /** getWorkSpec()Landroidx/work/impl/model/WorkSpec; */
    public static Object getWorkSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
        return o0;
    }

    /** interrupt(I)V */
    public static void interrupt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.work.impl.WorkerWrapper) self).mInterrupted = arg1;
                    ((api.androidx.work.impl.WorkerWrapper) self).tryCheckForInterruptionAndResolve();
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkerResultFuture;
                    i1 = 1;
                    ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).cancel(i1);
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorker;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkerResultFuture;
                    i0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).isCancelled();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorker;
                    ((api.androidx.work.ListenableWorker) o0).stop(arg1);
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "WorkSpec ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                    ((api.java.lang.StringBuilder) oA1).append$2(o0);
                    o0 = " is already done. Not interrupting.";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.WorkerWrapper.TAG;
                    ((api.androidx.work.Logger) o0).debug(o1, oA1);
                case 4:
                    return;
            }
        }
    }

    /** onWorkFinished()V */
    public static void onWorkFinished(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.work.impl.WorkerWrapper) self).tryCheckForInterruptionAndResolve();
                    if (i0 != 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 2:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        o0 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getState(o1);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        o1 = ((api.androidx.work.impl.WorkDatabase) o1).workProgressDao();
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkProgressDao) o1).delete(o2);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        i0 = 0;
                        o0 = null;
                        ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.androidx.work.WorkInfo$State.RUNNING;
                        if (o0 != o1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mResult;
                        ((api.androidx.work.impl.WorkerWrapper) self).handleResult(o0);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        i0 = ((api.androidx.work.WorkInfo$State) o0).isFinished();
                        if (i0 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        i0 = -512;
                        ((api.androidx.work.impl.WorkerWrapper) self).mInterrupted = i0;
                        ((api.androidx.work.impl.WorkerWrapper) self).rescheduleAndResolve();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    block = 12; continue;
                case 11:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    throw (Throwable) o0;
                case 12:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkerWrapper) self).mTags;
        o0 = ((api.androidx.work.impl.WorkerWrapper) self).createWorkDescription(o0);
        ((api.androidx.work.impl.WorkerWrapper) self).mWorkDescription = o0;
        ((api.androidx.work.impl.WorkerWrapper) self).runWorker();
        return;
    }

    /** setFailedAndResolve()V */
    public static void setFailedAndResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.WorkerWrapper) self).iterativelyFailWorkAndDependents(o1);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mResult;
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.ListenableWorker$Result$Failure.class);
                        o1 = ((api.androidx.work.ListenableWorker$Result$Failure) o1).getOutputData();
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        o4 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpec;
                        i4 = ((api.androidx.work.impl.model.WorkSpec) o4).getNextScheduleTimeOverrideGeneration();
                        ((api.androidx.work.impl.model.WorkSpecDao) o2).resetWorkSpecNextScheduleTimeOverride(o3, i4);
                        o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecDao;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkSpecId;
                        ((api.androidx.work.impl.model.WorkSpecDao) o2).setOutput(o3, o1);
                        o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o1 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                    return;
                case 3:
                    o1 = caughtError;
                    o2 = ((api.androidx.work.impl.WorkerWrapper) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o2).endTransaction();
                    ((api.androidx.work.impl.WorkerWrapper) self).resolve(i0);
                    throw (Throwable) o1;
            }
        }
    }
}
