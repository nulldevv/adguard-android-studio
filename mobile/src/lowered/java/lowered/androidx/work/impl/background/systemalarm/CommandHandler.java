package lowered.androidx.work.impl.background.systemalarm;

/** CommandHandler.java (androidx.work.impl.background.systemalarm.CommandHandler) */
public final class CommandHandler {
    public static final String ACTION_CONSTRAINTS_CHANGED = "ACTION_CONSTRAINTS_CHANGED";
    public static final String ACTION_DELAY_MET = "ACTION_DELAY_MET";
    public static final String ACTION_EXECUTION_COMPLETED = "ACTION_EXECUTION_COMPLETED";
    public static final String ACTION_RESCHEDULE = "ACTION_RESCHEDULE";
    public static final String ACTION_SCHEDULE_WORK = "ACTION_SCHEDULE_WORK";
    public static final String ACTION_STOP_WORK = "ACTION_STOP_WORK";
    public static final String KEY_NEEDS_RESCHEDULE = "KEY_NEEDS_RESCHEDULE";
    public static final String KEY_WORKSPEC_GENERATION = "KEY_WORKSPEC_GENERATION";
    public static final String KEY_WORKSPEC_ID = "KEY_WORKSPEC_ID";
    public static String TAG;
    public static final long WORK_PROCESSING_TIME_IN_MS = 600000L;
    /** Landroidx/work/Clock; */
    public Object mClock;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Ljava/util/Map; */
    public Object mPendingDelayMet;
    /** Landroidx/work/impl/StartStopTokens; */
    public Object mStartStopTokens;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "CommandHandler";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.systemalarm.CommandHandler.TAG = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/Clock;Landroidx/work/impl/StartStopTokens;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mContext = arg1;
        ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mClock = arg2;
        ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mStartStopTokens = arg3;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mPendingDelayMet = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mLock = arg1;
        return;
    }

    /** createConstraintsChangedIntent(Landroid/content/Context;)Landroid/content/Intent; */
    public static Object createConstraintsChangedIntent(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_CONSTRAINTS_CHANGED";
        ((api.android.content.Intent) o0).setAction(arg1);
        return o0;
    }

    /** createDelayMetIntent(Landroid/content/Context;Landroidx/work/impl/model/WorkGenerationalId;)Landroid/content/Intent; */
    public static Object createDelayMetIntent(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_DELAY_MET";
        ((api.android.content.Intent) o0).setAction(arg1);
        arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.writeWorkGenerationalId(o0, arg2);
        return arg1;
    }

    /** createExecutionCompletedIntent(Landroid/content/Context;Landroidx/work/impl/model/WorkGenerationalId;Z)Landroid/content/Intent; */
    public static Object createExecutionCompletedIntent(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_EXECUTION_COMPLETED";
        ((api.android.content.Intent) o0).setAction(arg1);
        arg1 = "KEY_NEEDS_RESCHEDULE";
        ((api.android.content.Intent) o0).putExtra$2(arg1, arg3);
        arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.writeWorkGenerationalId(o0, arg2);
        return arg1;
    }

    /** createRescheduleIntent(Landroid/content/Context;)Landroid/content/Intent; */
    public static Object createRescheduleIntent(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_RESCHEDULE";
        ((api.android.content.Intent) o0).setAction(arg1);
        return o0;
    }

    /** createScheduleWorkIntent(Landroid/content/Context;Landroidx/work/impl/model/WorkGenerationalId;)Landroid/content/Intent; */
    public static Object createScheduleWorkIntent(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_SCHEDULE_WORK";
        ((api.android.content.Intent) o0).setAction(arg1);
        arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.writeWorkGenerationalId(o0, arg2);
        return arg1;
    }

    /** createStopWorkIntent(Landroid/content/Context;Landroidx/work/impl/model/WorkGenerationalId;)Landroid/content/Intent; */
    public static Object createStopWorkIntent(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_STOP_WORK";
        ((api.android.content.Intent) o0).setAction(arg1);
        arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.writeWorkGenerationalId(o0, arg2);
        return arg1;
    }

    /** createStopWorkIntent(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object createStopWorkIntent$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_STOP_WORK";
        ((api.android.content.Intent) o0).setAction(arg1);
        arg1 = "KEY_WORKSPEC_ID";
        ((api.android.content.Intent) o0).putExtra$2(arg1, arg2);
        return o0;
    }

    /** handleConstraintsChanged(Landroid/content/Intent;ILandroidx/work/impl/background/systemalarm/SystemAlarmDispatcher;)V */
    public static void handleConstraintsChanged(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.work.Logger.get();
        o1 = api.androidx.work.impl.background.systemalarm.CommandHandler.TAG;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Handling constraints changed ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.androidx.work.Logger) o0).debug(o1, arg1);
        arg1 = api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler.$allocate();
        o0 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mContext;
        o1 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mClock;
        ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) arg1).$init(o0, o1, arg2, arg3);
        ((api.androidx.work.impl.background.systemalarm.ConstraintsCommandHandler) arg1).handleConstraintsChanged();
        return;
    }

    /** handleDelayMet(Landroid/content/Intent;ILandroidx/work/impl/background/systemalarm/SystemAlarmDispatcher;)V */
    public static void handleDelayMet(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.readWorkGenerationalId(arg1);
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.background.systemalarm.CommandHandler.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Handing delay met for ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        o1 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mPendingDelayMet;
                        i1 = ((api.java.util.Map) o1).containsKey(arg1);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.$allocate();
                        o2 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mContext;
                        o3 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mStartStopTokens;
                        o3 = ((api.androidx.work.impl.StartStopTokens) o3).tokenFor(arg1);
                        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) o1).$init(o2, arg2, arg3, o3);
                        oA2 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mPendingDelayMet;
                        ((api.java.util.Map) oA2).put(arg1, o1);
                        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) o1).handleProcessWork();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        oA2 = api.androidx.work.Logger.get();
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        o1 = "WorkSpec ";
                        ((api.java.lang.StringBuilder) arg3).append(o1);
                        ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                        arg1 = " is is already being handled for ACTION_DELAY_MET";
                        ((api.java.lang.StringBuilder) arg3).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.androidx.work.Logger) oA2).debug(o2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleExecutionCompleted(Landroid/content/Intent;I)V */
    public static void handleExecutionCompleted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        o0 = api.androidx.work.impl.background.systemalarm.CommandHandler.readWorkGenerationalId(arg1);
        o1 = ((api.android.content.Intent) arg1).getExtras();
        o2 = "KEY_NEEDS_RESCHEDULE";
        i1 = ((api.android.os.BaseBundle) o1).getBoolean(o2);
        o2 = api.androidx.work.Logger.get();
        o3 = api.androidx.work.impl.background.systemalarm.CommandHandler.TAG;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "Handling onExecutionCompleted ";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(arg1);
        arg1 = ", ";
        ((api.java.lang.StringBuilder) o4).append(arg1);
        ((api.java.lang.StringBuilder) o4).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o4).$toString();
        ((api.androidx.work.Logger) o2).debug(o3, arg1);
        ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).onExecuted(o0, i1);
        return;
    }

    /** handleReschedule(Landroid/content/Intent;ILandroidx/work/impl/background/systemalarm/SystemAlarmDispatcher;)V */
    public static void handleReschedule(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.work.Logger.get();
        o1 = api.androidx.work.impl.background.systemalarm.CommandHandler.TAG;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Handling reschedule ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        arg1 = ", ";
        ((api.java.lang.StringBuilder) o2).append(arg1);
        ((api.java.lang.StringBuilder) o2).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.androidx.work.Logger) o0).debug(o1, arg1);
        arg1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg3).getWorkManager();
        ((api.androidx.work.impl.WorkManagerImpl) arg1).rescheduleEligibleWork();
        return;
    }

    /** handleScheduleWorkIntent(Landroid/content/Intent;ILandroidx/work/impl/background/systemalarm/SystemAlarmDispatcher;)V */
    public static void handleScheduleWorkIntent(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA2 = null;
        int i2 = 0, i4 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.readWorkGenerationalId(arg1);
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemalarm.CommandHandler.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Handling schedule work for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg3).getWorkManager();
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkDatabase();
                    ((api.androidx.room.RoomDatabase) o0).beginTransaction();
                case 1:
                    try {
                        o2 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
                        o3 = ((api.androidx.work.impl.model.WorkGenerationalId) arg1).getWorkSpecId();
                        o2 = ((api.androidx.work.impl.model.WorkSpecDao) o2).getWorkSpec(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    o3 = "Skipping scheduling ";
                    if (o2 != null) { block = 6; continue; }
                case 3:
                    try {
                        oA2 = api.androidx.work.Logger.get();
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        ((api.java.lang.StringBuilder) arg3).append(o3);
                        ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                        arg1 = " because it\'s no longer in the DB";
                        ((api.java.lang.StringBuilder) arg3).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.androidx.work.Logger) oA2).warning(o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    return;
                case 5:
                    arg1 = caughtError;
                    block = 15; continue;
                case 6:
                    try {
                        o4 = ((api.androidx.work.impl.model.WorkSpec) o2).state;
                        i4 = ((api.androidx.work.WorkInfo$State) o4).isFinished();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        oA2 = api.androidx.work.Logger.get();
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        ((api.java.lang.StringBuilder) arg3).append(o3);
                        ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                        arg1 = "because it is finished.";
                        ((api.java.lang.StringBuilder) arg3).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.androidx.work.Logger) oA2).warning(o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    return;
                case 9:
                    try {
                        l3 = ((api.androidx.work.impl.model.WorkSpec) o2).calculateNextRunTime();
                        i2 = ((api.androidx.work.impl.model.WorkSpec) o2).hasConstraints();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    o5 = "at ";
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    try {
                        oA2 = api.androidx.work.Logger.get();
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        o2 = "Setting up Alarms for ";
                        ((api.java.lang.StringBuilder) arg3).append(o2);
                        ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                        ((api.java.lang.StringBuilder) arg3).append(o5);
                        ((api.java.lang.StringBuilder) arg3).append(l3);
                        arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.androidx.work.Logger) oA2).debug(o1, arg3);
                        oA2 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mContext;
                        api.androidx.work.impl.background.systemalarm.Alarms.setAlarm(oA2, o0, arg1, l3);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        o2 = api.androidx.work.Logger.get();
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        o7 = "Opportunistically setting an alarm for ";
                        ((api.java.lang.StringBuilder) o6).append(o7);
                        ((api.java.lang.StringBuilder) o6).append$2(arg1);
                        ((api.java.lang.StringBuilder) o6).append(o5);
                        ((api.java.lang.StringBuilder) o6).append(l3);
                        o5 = ((api.java.lang.StringBuilder) o6).$toString();
                        ((api.androidx.work.Logger) o2).debug(o1, o5);
                        o1 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mContext;
                        api.androidx.work.impl.background.systemalarm.Alarms.setAlarm(o1, o0, arg1, l3);
                        arg1 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mContext;
                        arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.createConstraintsChangedIntent(arg1);
                        o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg3).getTaskExecutor();
                        o1 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).getMainThreadExecutor();
                        o2 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable.$allocate();
                        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable) o2).$init(arg3, arg1, arg2);
                        ((api.java.util.concurrent.Executor) o1).execute(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        ((api.androidx.room.RoomDatabase) o0).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    return;
                case 15:
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleStopWork(Landroid/content/Intent;Landroidx/work/impl/background/systemalarm/SystemAlarmDispatcher;)V */
    public static void handleStopWork(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Intent) arg1).getExtras();
                    o0 = "KEY_WORKSPEC_ID";
                    o0 = ((api.android.os.BaseBundle) arg1).getString(o0);
                    o1 = "KEY_WORKSPEC_GENERATION";
                    i2 = ((api.android.os.BaseBundle) arg1).containsKey(o1);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.os.BaseBundle) arg1).getInt(o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 1;
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mStartStopTokens;
                    o3 = api.androidx.work.impl.model.WorkGenerationalId.$allocate();
                    ((api.androidx.work.impl.model.WorkGenerationalId) o3).$init(o0, iA1);
                    arg1 = ((api.androidx.work.impl.StartStopTokens) o2).remove(o3);
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    ((api.java.util.List) o1).add(arg1);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mStartStopTokens;
                    o1 = ((api.androidx.work.impl.StartStopTokens) arg1).remove2(o0);
                case 4:
                    arg1 = ((api.java.util.List) o1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.StartStopToken.class);
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.background.systemalarm.CommandHandler.TAG;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Handing stopWork work for ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o2).debug(o3, o4);
                    o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg2).getWorkerLauncher();
                    ((api.androidx.work.impl.WorkLauncher) o2).stopWork(o1);
                    o2 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mContext;
                    o3 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg2).getWorkManager();
                    o3 = ((api.androidx.work.impl.WorkManagerImpl) o3).getWorkDatabase();
                    o4 = ((api.androidx.work.impl.StartStopToken) o1).getId();
                    api.androidx.work.impl.background.systemalarm.Alarms.cancelAlarm(o2, o3, o4);
                    o1 = ((api.androidx.work.impl.StartStopToken) o1).getId();
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) arg2).onExecuted(o1, i2);
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** hasKeys(Landroid/os/Bundle;[Ljava/lang/String;)Z */
    public static int hasKeys(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i1 = ((api.android.os.BaseBundle) arg1).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i2 = i0;
                case 4:
                    if (i2 >= i1) { block = 8; continue; }
                case 5:
                    o3 = ((Object[]) arg2)[i2];
                    o3 = ((api.android.os.BaseBundle) arg1).get(o3);
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 8:
                    iA0 = 1;
                    return iA0;
                case 9:
                    return i0;
            }
        }
    }

    /** readWorkGenerationalId(Landroid/content/Intent;)Landroidx/work/impl/model/WorkGenerationalId; */
    public static Object readWorkGenerationalId(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, iA0 = 0;
        o0 = api.androidx.work.impl.model.WorkGenerationalId.$allocate();
        o1 = "KEY_WORKSPEC_ID";
        o1 = ((api.android.content.Intent) arg1).getStringExtra(o1);
        o2 = "KEY_WORKSPEC_GENERATION";
        i3 = 0;
        o3 = null;
        iA0 = ((api.android.content.Intent) arg1).getIntExtra(o2, i3);
        ((api.androidx.work.impl.model.WorkGenerationalId) o0).$init(o1, iA0);
        return o0;
    }

    /** writeWorkGenerationalId(Landroid/content/Intent;Landroidx/work/impl/model/WorkGenerationalId;)Landroid/content/Intent; */
    public static Object writeWorkGenerationalId(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.androidx.work.impl.model.WorkGenerationalId) arg2).getWorkSpecId();
        o1 = "KEY_WORKSPEC_ID";
        ((api.android.content.Intent) arg1).putExtra$2(o1, o0);
        o0 = "KEY_WORKSPEC_GENERATION";
        iA1 = ((api.androidx.work.impl.model.WorkGenerationalId) arg2).getGeneration();
        ((api.android.content.Intent) arg1).putExtra(o0, iA1);
        return arg1;
    }

    /** hasPendingCommands()Z */
    public static int hasPendingCommands(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mPendingDelayMet;
                        i1 = ((api.java.util.Map) o1).isEmpty();
                        i1 = i1 ^ 1;
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** onExecuted(Landroidx/work/impl/model/WorkGenerationalId;Z)V */
    public static void onExecuted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mPendingDelayMet;
                        o1 = ((api.java.util.Map) o1).remove(arg1);
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler.class);
                        o2 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).mStartStopTokens;
                        ((api.androidx.work.impl.StartStopTokens) o2).remove(arg1);
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.work.impl.background.systemalarm.DelayMetCommandHandler) o1).onExecuted(arg2);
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
                        bridge.Runtime.unlock(o0);
                        return;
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

    /** onHandleIntent(Landroid/content/Intent;ILandroidx/work/impl/background/systemalarm/SystemAlarmDispatcher;)V */
    public static void onHandleIntent(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Intent) arg1).getAction();
                    o1 = "ACTION_CONSTRAINTS_CHANGED";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).handleConstraintsChanged(arg1, arg2, arg3);
                    block = 15; continue;
                case 2:
                    o1 = "ACTION_RESCHEDULE";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).handleReschedule(arg1, arg2, arg3);
                    block = 15; continue;
                case 4:
                    o1 = ((api.android.content.Intent) arg1).getExtras();
                    o2 = "KEY_WORKSPEC_ID";
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o2};
                    i1 = api.androidx.work.impl.background.systemalarm.CommandHandler.hasKeys(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.work.Logger.get();
                    oA2 = api.androidx.work.impl.background.systemalarm.CommandHandler.TAG;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o1 = "Invalid request for ";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    o0 = " , requires ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(o2);
                    o0 = " .";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.androidx.work.Logger) arg1).error(oA2, arg3);
                    block = 15; continue;
                case 6:
                    o1 = "ACTION_SCHEDULE_WORK";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).handleScheduleWorkIntent(arg1, arg2, arg3);
                    block = 15; continue;
                case 8:
                    o1 = "ACTION_DELAY_MET";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).handleDelayMet(arg1, arg2, arg3);
                    block = 15; continue;
                case 10:
                    o1 = "ACTION_STOP_WORK";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).handleStopWork(arg1, arg3);
                    block = 15; continue;
                case 12:
                    arg3 = "ACTION_EXECUTION_COMPLETED";
                    iA3 = ((api.java.lang.String) arg3).$equals(o0);
                    if (iA3 == 0) { block = 14; continue; }
                case 13:
                    ((api.androidx.work.impl.background.systemalarm.CommandHandler) self).handleExecutionCompleted(arg1, arg2);
                    block = 15; continue;
                case 14:
                    oA2 = api.androidx.work.Logger.get();
                    arg3 = api.androidx.work.impl.background.systemalarm.CommandHandler.TAG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Ignoring intent ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.work.Logger) oA2).warning(arg3, arg1);
                case 15:
                    return;
            }
        }
    }
}
