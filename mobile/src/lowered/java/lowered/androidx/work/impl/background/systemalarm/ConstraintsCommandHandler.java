package lowered.androidx.work.impl.background.systemalarm;

/** ConstraintsCommandHandler.java (androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) */
public final class ConstraintsCommandHandler {
    public static String TAG;
    /** Landroidx/work/Clock; */
    public Object mClock;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroidx/work/impl/background/systemalarm/SystemAlarmDispatcher; */
    public Object mDispatcher;
    public int mStartId;
    /** Landroidx/work/impl/constraints/WorkConstraintsTracker; */
    public Object mWorkConstraintsTracker;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "ConstraintsCmdHandler";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler.TAG = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/Clock;ILandroidx/work/impl/background/systemalarm/SystemAlarmDispatcher;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mContext = arg1;
        ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mClock = arg2;
        ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mStartId = arg3;
        ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mDispatcher = arg4;
        arg1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg4).getWorkManager();
        arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getTrackers();
        arg2 = api.androidx.work.impl.constraints.WorkConstraintsTracker.$allocate();
        ((api.androidx.work.impl.constraints.WorkConstraintsTracker) arg2).$init(arg1);
        ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mWorkConstraintsTracker = arg2;
        return;
    }

    /** handleConstraintsChanged()V */
    public static void handleConstraintsChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        long l2 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mDispatcher;
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o0).getWorkManager();
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkDatabase();
                    o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
                    o0 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getScheduledWork();
                    o1 = ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mContext;
                    api.androidx.work.impl.background.systemalarm.ConstraintProxy.updateAll(o1, o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mClock;
                    l2 = ((api.androidx.work.Clock) o2).currentTimeMillis();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.work.impl.model.WorkSpec.class);
                    l5 = ((api.androidx.work.impl.model.WorkSpec) o4).calculateNextRunTime();
                    i5 = Long.compare(l2, l5);
                    if (i5 < 0) { block = 1; continue; }
                case 3:
                    i5 = ((api.androidx.work.impl.model.WorkSpec) o4).hasConstraints();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mWorkConstraintsTracker;
                    i5 = ((api.androidx.work.impl.constraints.WorkConstraintsTracker) o5).areAllConstraintsMet(o4);
                    if (i5 == 0) { block = 1; continue; }
                case 5:
                    ((api.java.util.List) o1).add(o4);
                    block = 1; continue;
                case 6:
                    o0 = ((api.java.util.List) o1).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.model.WorkSpec.class);
                    o2 = ((api.androidx.work.impl.model.WorkSpec) o1).id;
                    o3 = ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mContext;
                    o1 = api.androidx.work.impl.model.WorkSpecKt.generationalId(o1);
                    o1 = api.androidx.work.impl.background.systemalarm.CommandHandler.createDelayMetIntent(o3, o1);
                    o3 = api.androidx.work.Logger.get();
                    o4 = api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler.TAG;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Creating a delay_met command for workSpec with id (";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.androidx.work.Logger) o3).debug(o4, o2);
                    o2 = ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mDispatcher;
                    o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o2).getTaskExecutor();
                    o2 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o2).getMainThreadExecutor();
                    o3 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable.$allocate();
                    o4 = ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mDispatcher;
                    i5 = ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) self).mStartId;
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable) o3).$init(o4, o1, i5);
                    ((api.java.util.concurrent.Executor) o2).execute(o3);
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }
}
