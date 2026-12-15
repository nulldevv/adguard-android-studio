package lowered.androidx.work.impl.background.greedy;

/** GreedyScheduler.java (androidx.work.impl.background.greedy.GreedyScheduler) */
public final class GreedyScheduler {
    public static final int NON_THROTTLE_RUN_ATTEMPT_COUNT = 5;
    public static String TAG;
    /** Landroidx/work/Configuration; */
    public Object mConfiguration;
    /** Ljava/util/Map; */
    public Object mConstrainedWorkSpecs;
    /** Landroidx/work/impl/constraints/WorkConstraintsTracker; */
    public Object mConstraintsTracker;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroidx/work/impl/background/greedy/DelayedWorkTracker; */
    public Object mDelayedWorkTracker;
    /** Ljava/util/Map; */
    public Object mFirstRunAttempts;
    /** Ljava/lang/Boolean; */
    public Object mInDefaultProcess;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Landroidx/work/impl/Processor; */
    public Object mProcessor;
    public boolean mRegisteredExecutionListener;
    /** Landroidx/work/impl/StartStopTokens; */
    public Object mStartStopTokens;
    /** Landroidx/work/impl/utils/taskexecutor/TaskExecutor; */
    public Object mTaskExecutor;
    /** Landroidx/work/impl/background/greedy/TimeLimiter; */
    public Object mTimeLimiter;
    /** Landroidx/work/impl/WorkLauncher; */
    public Object mWorkLauncher;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "GreedyScheduler";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.greedy.GreedyScheduler.TAG = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;Landroidx/work/impl/WorkLauncher;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mConstrainedWorkSpecs = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mLock = o0;
        o0 = api.androidx.work.impl.StartStopTokens.$allocate();
        ((api.androidx.work.impl.StartStopTokens) o0).$init();
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mStartStopTokens = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mFirstRunAttempts = o0;
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mContext = arg1;
        arg1 = ((api.androidx.work.Configuration) arg2).getRunnableScheduler();
        o0 = api.androidx.work.impl.background.greedy.DelayedWorkTracker.$allocate();
        o1 = ((api.androidx.work.Configuration) arg2).getClock();
        ((api.androidx.work.impl.background.greedy.DelayedWorkTracker) o0).$init(self, arg1, o1);
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mDelayedWorkTracker = o0;
        o0 = api.androidx.work.impl.background.greedy.TimeLimiter.$allocate();
        ((api.androidx.work.impl.background.greedy.TimeLimiter) o0).$init(arg1, arg5);
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mTimeLimiter = o0;
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mTaskExecutor = arg6;
        arg1 = api.androidx.work.impl.constraints.WorkConstraintsTracker.$allocate();
        ((api.androidx.work.impl.constraints.WorkConstraintsTracker) arg1).$init(arg3);
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mConstraintsTracker = arg1;
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mConfiguration = arg2;
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mProcessor = arg4;
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mWorkLauncher = arg5;
        return;
    }

    /** checkDefaultProcess()V */
    public static void checkDefaultProcess(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mContext;
        o1 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mConfiguration;
        i0 = api.androidx.work.impl.utils.ProcessUtils.isDefaultProcess(o0, o1);
        o0 = api.java.lang.Boolean.valueOf(i0);
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mInDefaultProcess = o0;
        return;
    }

    /** registerExecutionListenerIfNeeded()V */
    public static void registerExecutionListenerIfNeeded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mRegisteredExecutionListener;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mProcessor;
                    ((api.androidx.work.impl.Processor) o0).addExecutionListener(self);
                    i0 = 1;
                    ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mRegisteredExecutionListener = i0;
                case 2:
                    return;
            }
        }
    }

    /** removeConstraintTrackingFor(Landroidx/work/impl/model/WorkGenerationalId;)V */
    public static void removeConstraintTrackingFor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mConstrainedWorkSpecs;
                        o1 = ((api.java.util.Map) o1).remove(arg1);
                        o1 = bridge.Runtime.cast(o1, api.X7.Job$n0.class);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.background.greedy.GreedyScheduler.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Stopping tracking for ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o0).debug(o2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    ((api.X7.Job$n0) o1).i(arg1);
                case 4:
                    return;
                case 5:
                    arg1 = caughtError;
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** throttleIfNeeded(Landroidx/work/impl/model/WorkSpec;)J */
    public static long throttleIfNeeded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i3 = 0, i6 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.work.impl.model.WorkSpecKt.generationalId(arg1);
                        o2 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mFirstRunAttempts;
                        o2 = ((api.java.util.Map) o2).get(o1);
                        o2 = bridge.Runtime.cast(o2, api.androidx.work.impl.background.greedy.GreedyScheduler$AttemptData.class);
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.androidx.work.impl.background.greedy.GreedyScheduler$AttemptData.$allocate();
                        i3 = ((api.androidx.work.impl.model.WorkSpec) arg1).runAttemptCount;
                        o4 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mConfiguration;
                        o4 = ((api.androidx.work.Configuration) o4).getClock();
                        l4 = ((api.androidx.work.Clock) o4).currentTimeMillis();
                        i6 = 0;
                        o6 = null;
                        ((api.androidx.work.impl.background.greedy.GreedyScheduler$AttemptData) o2).$init(i3, l4, o6);
                        o3 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mFirstRunAttempts;
                        ((api.java.util.Map) o3).put(o1, o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        l3 = ((api.androidx.work.impl.background.greedy.GreedyScheduler$AttemptData) o2).mTimeStamp;
                        iA1 = ((api.androidx.work.impl.model.WorkSpec) arg1).runAttemptCount;
                        i1 = ((api.androidx.work.impl.background.greedy.GreedyScheduler$AttemptData) o2).mRunAttemptCount;
                        iA1 = iA1 - i1;
                        iA1 = iA1 + -5;
                        i1 = 0;
                        o1 = null;
                        iA1 = api.java.lang.Math.max(iA1, i1);
                        l1 = (long) iA1;
                        l5 = 30000L;
                        l1 = l1 * l5;
                        l3 = l3 + l1;
                        bridge.Runtime.unlock(o0);
                        return l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** cancel(Ljava/lang/String;)V */
    public static void cancel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mInDefaultProcess;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).checkDefaultProcess();
                case 2:
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mInDefaultProcess;
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.background.greedy.GreedyScheduler.TAG;
                    o1 = "Ignoring schedule request in non-main process";
                    ((api.androidx.work.Logger) arg1).info(o0, o1);
                    return;
                case 4:
                    ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).registerExecutionListenerIfNeeded();
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.greedy.GreedyScheduler.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cancelling work ID ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mDelayedWorkTracker;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.work.impl.background.greedy.DelayedWorkTracker) o0).unschedule(arg1);
                case 6:
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mStartStopTokens;
                    arg1 = ((api.androidx.work.impl.StartStopTokens) o0).remove2(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.impl.StartStopToken.class);
                    o1 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mTimeLimiter;
                    ((api.androidx.work.impl.background.greedy.TimeLimiter) o1).cancel(o0);
                    o1 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mWorkLauncher;
                    ((api.androidx.work.impl.WorkLauncher) o1).stopWork(o0);
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** hasLimitedSchedulingSlots()Z */
    public static int hasLimitedSchedulingSlots(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** onConstraintsStateChanged(Landroidx/work/impl/model/WorkSpec;Landroidx/work/impl/constraints/ConstraintsState;)V */
    public static void onConstraintsStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.work.impl.model.WorkSpecKt.generationalId(arg1);
                    i0 = (arg2 instanceof api.androidx.work.impl.constraints.ConstraintsState$ConstraintsMet ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg2 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mStartStopTokens;
                    iA2 = ((api.androidx.work.impl.StartStopTokens) arg2).contains(arg1);
                    if (iA2 != 0) { block = 5; continue; }
                case 2:
                    arg2 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.background.greedy.GreedyScheduler.TAG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Constraints met: Scheduling work ID ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.work.Logger) arg2).debug(o0, o1);
                    arg2 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mStartStopTokens;
                    arg1 = ((api.androidx.work.impl.StartStopTokens) arg2).tokenFor(arg1);
                    arg2 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mTimeLimiter;
                    ((api.androidx.work.impl.background.greedy.TimeLimiter) arg2).track(arg1);
                    arg2 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mWorkLauncher;
                    ((api.androidx.work.impl.WorkLauncher) arg2).startWork(arg1);
                    block = 5; continue;
                case 3:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.greedy.GreedyScheduler.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Constraints not met: Cancelling work ID ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mStartStopTokens;
                    arg1 = ((api.androidx.work.impl.StartStopTokens) o0).remove(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mTimeLimiter;
                    ((api.androidx.work.impl.background.greedy.TimeLimiter) o0).cancel(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet.class);
                    iA2 = ((api.androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet) arg2).getReason();
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mWorkLauncher;
                    ((api.androidx.work.impl.WorkLauncher) o0).stopWorkWithReason(arg1, iA2);
                case 5:
                    return;
            }
        }
    }

    /** onExecuted(Landroidx/work/impl/model/WorkGenerationalId;Z)V */
    public static void onExecuted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mStartStopTokens;
                    o0 = ((api.androidx.work.impl.StartStopTokens) o0).remove(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mTimeLimiter;
                    ((api.androidx.work.impl.background.greedy.TimeLimiter) o1).cancel(o0);
                case 2:
                    ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).removeConstraintTrackingFor(arg1);
                    if (arg2 != 0) { block = 7; continue; }
                case 3:
                    oA2 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mLock;
                    bridge.Runtime.lock(oA2);
                case 4:
                    try {
                        o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mFirstRunAttempts;
                        ((api.java.util.Map) o0).remove(arg1);
                        bridge.Runtime.unlock(oA2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
                case 7:
                    return;
            }
        }
    }

    /** schedule([Landroidx/work/impl/model/WorkSpec;)V */
    public static void schedule(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        long l5 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mInDefaultProcess;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).checkDefaultProcess();
                case 2:
                    o0 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mInDefaultProcess;
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.background.greedy.GreedyScheduler.TAG;
                    o1 = "Ignoring schedule request in a secondary process";
                    ((api.androidx.work.Logger) arg1).info(o0, o1);
                    return;
                case 4:
                    ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).registerExecutionListenerIfNeeded();
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (i3 >= i2) { block = 21; continue; }
                case 6:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = api.androidx.work.impl.model.WorkSpecKt.generationalId(o4);
                    o6 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mStartStopTokens;
                    i5 = ((api.androidx.work.impl.StartStopTokens) o6).contains(o5);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    block = 20; continue;
                case 8:
                    l5 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).throttleIfNeeded(o4);
                    l7 = ((api.androidx.work.impl.model.WorkSpec) o4).calculateNextRunTime();
                    l5 = api.java.lang.Math.max(l7, l5);
                    o7 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mConfiguration;
                    o7 = ((api.androidx.work.Configuration) o7).getClock();
                    l7 = ((api.androidx.work.Clock) o7).currentTimeMillis();
                    o9 = ((api.androidx.work.impl.model.WorkSpec) o4).state;
                    o10 = api.androidx.work.WorkInfo$State.ENQUEUED;
                    if (o9 != o10) { block = 20; continue; }
                case 9:
                    i7 = Long.compare(l7, l5);
                    if (i7 >= 0) { block = 12; continue; }
                case 10:
                    o7 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mDelayedWorkTracker;
                    if (o7 == null) { block = 20; continue; }
                case 11:
                    ((api.androidx.work.impl.background.greedy.DelayedWorkTracker) o7).schedule(o4, l5);
                    block = 20; continue;
                case 12:
                    i5 = ((api.androidx.work.impl.model.WorkSpec) o4).hasConstraints();
                    if (i5 == 0) { block = 18; continue; }
                case 13:
                    o5 = ((api.androidx.work.impl.model.WorkSpec) o4).constraints;
                    i5 = ((api.androidx.work.Constraints) o5).requiresDeviceIdle();
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    o5 = api.androidx.work.Logger.get();
                    o6 = api.androidx.work.impl.background.greedy.GreedyScheduler.TAG;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Ignoring ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o4);
                    o4 = ". Requires device idle.";
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.androidx.work.Logger) o5).debug(o6, o4);
                    block = 20; continue;
                case 15:
                    o5 = ((api.androidx.work.impl.model.WorkSpec) o4).constraints;
                    i5 = ((api.androidx.work.Constraints) o5).hasContentUriTriggers();
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    o5 = api.androidx.work.Logger.get();
                    o6 = api.androidx.work.impl.background.greedy.GreedyScheduler.TAG;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Ignoring ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o4);
                    o4 = ". Requires ContentUri triggers.";
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.androidx.work.Logger) o5).debug(o6, o4);
                    block = 20; continue;
                case 17:
                    ((api.java.util.Set) o0).add(o4);
                    o4 = ((api.androidx.work.impl.model.WorkSpec) o4).id;
                    ((api.java.util.Set) o1).add(o4);
                    block = 20; continue;
                case 18:
                    o5 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mStartStopTokens;
                    o6 = api.androidx.work.impl.model.WorkSpecKt.generationalId(o4);
                    i5 = ((api.androidx.work.impl.StartStopTokens) o5).contains(o6);
                    if (i5 != 0) { block = 20; continue; }
                case 19:
                    o5 = api.androidx.work.Logger.get();
                    o6 = api.androidx.work.impl.background.greedy.GreedyScheduler.TAG;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Starting work for ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    o8 = ((api.androidx.work.impl.model.WorkSpec) o4).id;
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.androidx.work.Logger) o5).debug(o6, o7);
                    o5 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mStartStopTokens;
                    o4 = ((api.androidx.work.impl.StartStopTokens) o5).tokenFor2(o4);
                    o5 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mTimeLimiter;
                    ((api.androidx.work.impl.background.greedy.TimeLimiter) o5).track(o4);
                    o5 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mWorkLauncher;
                    ((api.androidx.work.impl.WorkLauncher) o5).startWork(o4);
                case 20:
                    i3 = i3 + 1;
                    block = 5; continue;
                case 21:
                    arg1 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mLock;
                    bridge.Runtime.lock(arg1);
                case 22:
                    try {
                        i2 = ((api.java.util.Set) o0).isEmpty();
                        if (i2 != 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 23:
                    try {
                        o2 = ",";
                        o1 = api.android.text.TextUtils.join(o2, o1);
                        o2 = api.androidx.work.Logger.get();
                        o3 = api.androidx.work.impl.background.greedy.GreedyScheduler.TAG;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Starting tracking for ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.androidx.work.Logger) o2).debug(o3, o1);
                        o0 = ((api.java.util.Set) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 24:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 25:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.model.WorkSpec.class);
                        o2 = api.androidx.work.impl.model.WorkSpecKt.generationalId(o1);
                        o3 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mConstrainedWorkSpecs;
                        i3 = ((api.java.util.Map) o3).containsKey(o2);
                        if (i3 != 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 26:
                    try {
                        o3 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mConstraintsTracker;
                        o4 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mTaskExecutor;
                        o4 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o4).getTaskCoroutineDispatcher();
                        o1 = api.androidx.work.impl.constraints.WorkConstraintsTrackerKt.listen(o3, o1, o4, self);
                        o3 = ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mConstrainedWorkSpecs;
                        ((api.java.util.Map) o3).put(o2, o1);
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 27:
                    try {
                        o0 = caughtError;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 28:
                    try {
                        bridge.Runtime.unlock(arg1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 29:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 30:
                    throw (Throwable) o0;
            }
        }
    }

    /** setDelayedWorkTracker(Landroidx/work/impl/background/greedy/DelayedWorkTracker;)V */
    public static void setDelayedWorkTracker(Object self, Object arg1) throws Throwable {
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) self).mDelayedWorkTracker = arg1;
        return;
    }
}
