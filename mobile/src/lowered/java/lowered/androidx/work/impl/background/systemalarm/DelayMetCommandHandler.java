package lowered.androidx.work.impl.background.systemalarm;

/** DelayMetCommandHandler.java (androidx.work.impl.background.systemalarm.DelayMetCommandHandler) */
public final class DelayMetCommandHandler {
    public static final int STATE_INITIAL = 0;
    public static final int STATE_START_REQUESTED = 1;
    public static final int STATE_STOP_REQUESTED = 2;
    public static String TAG;
    /** Landroid/content/Context; */
    public Object mContext;
    /** LP8/D; */
    public Object mCoroutineDispatcher;
    public int mCurrentState;
    /** Landroidx/work/impl/background/systemalarm/SystemAlarmDispatcher; */
    public Object mDispatcher;
    public boolean mHasConstraints;
    /** LP8/n0; */
    public volatile Object mJob;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Ljava/util/concurrent/Executor; */
    public Object mMainThreadExecutor;
    /** Ljava/util/concurrent/Executor; */
    public Object mSerialExecutor;
    public int mStartId;
    /** Landroidx/work/impl/StartStopToken; */
    public Object mToken;
    /** Landroid/os/PowerManager$WakeLock; */
    public Object mWakeLock;
    /** Landroidx/work/impl/constraints/WorkConstraintsTracker; */
    public Object mWorkConstraintsTracker;
    /** Landroidx/work/impl/model/WorkGenerationalId; */
    public Object mWorkGenerationalId;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "DelayMetCommandHandler";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.TAG = o0;
        return;
    }

    /** <init>(Landroid/content/Context;ILandroidx/work/impl/background/systemalarm/SystemAlarmDispatcher;Landroidx/work/impl/StartStopToken;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mContext = arg1;
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mStartId = arg2;
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mDispatcher = arg3;
        arg1 = ((api.androidx.work.impl.StartStopToken) arg4).getId();
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId = arg1;
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mToken = arg4;
        arg1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg3).getWorkManager();
        arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getTrackers();
        oA2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg3).getTaskExecutor();
        oA2 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) oA2).getSerialTaskExecutor();
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mSerialExecutor = oA2;
        oA2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg3).getTaskExecutor();
        oA2 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) oA2).getMainThreadExecutor();
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mMainThreadExecutor = oA2;
        oA2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg3).getTaskExecutor();
        oA2 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) oA2).getTaskCoroutineDispatcher();
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mCoroutineDispatcher = oA2;
        oA2 = api.androidx.work.impl.constraints.WorkConstraintsTracker.$allocate();
        ((api.androidx.work.impl.constraints.WorkConstraintsTracker) oA2).$init(arg1);
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkConstraintsTracker = oA2;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mHasConstraints = iA1;
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mCurrentState = iA1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mLock = arg1;
        return;
    }

    /** a(Landroidx/work/impl/background/systemalarm/DelayMetCommandHandler;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) arg1).stopWork();
        return;
    }

    /** b(Landroidx/work/impl/background/systemalarm/DelayMetCommandHandler;)V */
    public static void b(Object arg1) throws Throwable {
        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) arg1).startWork();
        return;
    }

    /** cleanUp()V */
    public static void cleanUp(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mJob;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mJob;
                        i2 = 0;
                        o2 = null;
                        ((api.P8.Job$n0) o1).i(o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mDispatcher;
                        o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o1).getWorkTimer();
                        o2 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                        ((api.androidx.work.impl.utils.WorkTimer) o1).stopTimer(o2);
                        o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWakeLock;
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i1 = ((api.android.os.PowerManager$WakeLock) o1).isHeld();
                        if (i1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Releasing wakelock ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWakeLock;
                        ((api.java.lang.StringBuilder) o3).append$2(o4);
                        o4 = "for WorkSpec ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                        ((api.java.lang.StringBuilder) o3).append$2(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWakeLock;
                        ((api.android.os.PowerManager$WakeLock) o1).release();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    throw (Throwable) o1;
            }
        }
    }

    /** startWork()V */
    public static void startWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mCurrentState;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mCurrentState = i0;
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "onAllConstraintsMet for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mDispatcher;
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o0).getProcessor();
                    o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mToken;
                    i0 = ((api.androidx.work.impl.Processor) o0).startWork(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mDispatcher;
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o0).getWorkTimer();
                    o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                    l2 = 600000L;
                    ((api.androidx.work.impl.utils.WorkTimer) o0).startTimer(o1, l2, self);
                    block = 5; continue;
                case 3:
                    ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).cleanUp();
                    block = 5; continue;
                case 4:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Already started work for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                case 5:
                    return;
            }
        }
    }

    /** stopWork()V */
    public static void stopWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                    o0 = ((api.androidx.work.impl.model.WorkGenerationalId) o0).getWorkSpecId();
                    i1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mCurrentState;
                    i2 = 2;
                    if (i1 >= i2) { block = 4; continue; }
                case 1:
                    ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mCurrentState = i2;
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Stopping work for WorkSpec ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o3);
                    o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mContext;
                    o3 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                    o1 = api.androidx.work.impl.background.systemalarm.CommandHandler.createStopWorkIntent(o1, o3);
                    o3 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mMainThreadExecutor;
                    o4 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable.$allocate();
                    o5 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mDispatcher;
                    i6 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mStartId;
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable) o4).$init(o5, o1, i6);
                    ((api.java.util.concurrent.Executor) o3).execute(o4);
                    o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mDispatcher;
                    o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o1).getProcessor();
                    o3 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                    o3 = ((api.androidx.work.impl.model.WorkGenerationalId) o3).getWorkSpecId();
                    i1 = ((api.androidx.work.impl.Processor) o1).isEnqueued(o3);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.work.Logger.get();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "WorkSpec ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = " needs to be rescheduled";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o0);
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mContext;
                    o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                    o0 = api.androidx.work.impl.background.systemalarm.CommandHandler.createScheduleWorkIntent(o0, o1);
                    o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mMainThreadExecutor;
                    o2 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable.$allocate();
                    o3 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mDispatcher;
                    i4 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mStartId;
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable) o2).$init(o3, o0, i4);
                    ((api.java.util.concurrent.Executor) o1).execute(o2);
                    block = 5; continue;
                case 3:
                    o1 = api.androidx.work.Logger.get();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Processor does not have WorkSpec ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ". No need to reschedule";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o0);
                    block = 5; continue;
                case 4:
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Already stopped work for ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o0);
                case 5:
                    return;
            }
        }
    }

    /** handleProcessWork()V */
    public static void handleProcessWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                    o0 = ((api.androidx.work.impl.model.WorkGenerationalId) o0).getWorkSpecId();
                    o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mContext;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " (";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i3 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mStartId;
                    ((api.java.lang.StringBuilder) o2).append(i3);
                    o3 = ")";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o1 = api.androidx.work.impl.utils.WakeLocks.newWakeLock(o1, o2);
                    ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWakeLock = o1;
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Acquiring wakelock ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWakeLock;
                    ((api.java.lang.StringBuilder) o3).append$2(o4);
                    o4 = "for WorkSpec ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o3);
                    o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWakeLock;
                    ((api.android.os.PowerManager$WakeLock) o1).acquire();
                    o1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mDispatcher;
                    o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o1).getWorkManager();
                    o1 = ((api.androidx.work.impl.WorkManagerImpl) o1).getWorkDatabase();
                    o1 = ((api.androidx.work.impl.WorkDatabase) o1).workSpecDao();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao) o1).getWorkSpec(o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mSerialExecutor;
                    o1 = api.androidx.work.impl.background.systemalarm.a.$allocate();
                    ((api.androidx.work.impl.background.systemalarm.a) o1).$init(self);
                    ((api.java.util.concurrent.Executor) o0).execute(o1);
                    return;
                case 2:
                    i3 = ((api.androidx.work.impl.model.WorkSpec) o1).hasConstraints();
                    ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mHasConstraints = i3;
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    o1 = api.androidx.work.Logger.get();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "No constraints for ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o0);
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mSerialExecutor;
                    o1 = api.androidx.work.impl.background.systemalarm.b.$allocate();
                    ((api.androidx.work.impl.background.systemalarm.b) o1).$init(self);
                    ((api.java.util.concurrent.Executor) o0).execute(o1);
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkConstraintsTracker;
                    o2 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mCoroutineDispatcher;
                    o0 = api.androidx.work.impl.constraints.WorkConstraintsTrackerKt.listen(o0, o1, o2, self);
                    ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mJob = o0;
                case 5:
                    return;
            }
        }
    }

    /** onConstraintsStateChanged(Landroidx/work/impl/model/WorkSpec;Landroidx/work/impl/constraints/ConstraintsState;)V */
    public static void onConstraintsStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = (arg2 instanceof api.androidx.work.impl.constraints.ConstraintsState$ConstraintsMet ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mSerialExecutor;
                    arg2 = api.androidx.work.impl.background.systemalarm.b.$allocate();
                    ((api.androidx.work.impl.background.systemalarm.b) arg2).$init(self);
                    ((api.java.util.concurrent.Executor) arg1).execute(arg2);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mSerialExecutor;
                    arg2 = api.androidx.work.impl.background.systemalarm.a.$allocate();
                    ((api.androidx.work.impl.background.systemalarm.a) arg2).$init(self);
                    ((api.java.util.concurrent.Executor) arg1).execute(arg2);
                case 3:
                    return;
            }
        }
    }

    /** onExecuted(Z)V */
    public static void onExecuted(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "onExecuted ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o3 = ", ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).cleanUp();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mContext;
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mWorkGenerationalId;
                    oA1 = api.androidx.work.impl.background.systemalarm.CommandHandler.createScheduleWorkIntent(oA1, o0);
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mMainThreadExecutor;
                    o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable.$allocate();
                    o2 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mDispatcher;
                    i3 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mStartId;
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable) o1).$init(o2, oA1, i3);
                    ((api.java.util.concurrent.Executor) o0).execute(o1);
                case 2:
                    arg1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mHasConstraints;
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mContext;
                    oA1 = api.androidx.work.impl.background.systemalarm.CommandHandler.createConstraintsChangedIntent(oA1);
                    o0 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mMainThreadExecutor;
                    o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable.$allocate();
                    o2 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mDispatcher;
                    i3 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mStartId;
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable) o1).$init(o2, oA1, i3);
                    ((api.java.util.concurrent.Executor) o0).execute(o1);
                case 4:
                    return;
            }
        }
    }

    /** onTimeLimitExceeded(Landroidx/work/impl/model/WorkGenerationalId;)V */
    public static void onTimeLimitExceeded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.work.Logger.get();
        o1 = api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.TAG;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Exceeded time limits on execution for ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.androidx.work.Logger) o0).debug(o1, arg1);
        arg1 = ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) self).mSerialExecutor;
        o0 = api.androidx.work.impl.background.systemalarm.a.$allocate();
        ((api.androidx.work.impl.background.systemalarm.a) o0).$init(self);
        ((api.java.util.concurrent.Executor) arg1).execute(o0);
        return;
    }
}
