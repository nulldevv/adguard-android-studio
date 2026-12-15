package lowered.androidx.work.impl.background.systemalarm;

/** SystemAlarmDispatcher.java (androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) */
public final class SystemAlarmDispatcher {
    public static final int DEFAULT_START_ID = 0;
    public static final String KEY_START_ID = "KEY_START_ID";
    public static final String PROCESS_COMMAND_TAG = "ProcessCommand";
    public static String TAG;
    /** Landroidx/work/impl/background/systemalarm/CommandHandler; */
    public Object mCommandHandler;
    /** Landroidx/work/impl/background/systemalarm/SystemAlarmDispatcher$CommandsCompletedListener; */
    public Object mCompletedListener;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/content/Intent; */
    public Object mCurrentIntent;
    /** Ljava/util/List; */
    public Object mIntents;
    /** Landroidx/work/impl/Processor; */
    public Object mProcessor;
    /** Landroidx/work/impl/StartStopTokens; */
    public Object mStartStopTokens;
    /** Landroidx/work/impl/utils/taskexecutor/TaskExecutor; */
    public Object mTaskExecutor;
    /** Landroidx/work/impl/WorkLauncher; */
    public Object mWorkLauncher;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object mWorkManager;
    /** Landroidx/work/impl/utils/WorkTimer; */
    public Object mWorkTimer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "SystemAlarmDispatcher";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.TAG = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).$init(arg1, o0, o0, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/impl/Processor;Landroidx/work/impl/WorkManagerImpl;Landroidx/work/impl/WorkLauncher;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mContext = o0;
                    o1 = api.androidx.work.impl.StartStopTokens.$allocate();
                    ((api.androidx.work.impl.StartStopTokens) o1).$init();
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mStartStopTokens = o1;
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = api.androidx.work.impl.WorkManagerImpl.getInstance(arg1);
                case 3:
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mWorkManager = arg3;
                    arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.$allocate();
                    o1 = ((api.androidx.work.impl.WorkManagerImpl) arg3).getConfiguration();
                    o1 = ((api.androidx.work.Configuration) o1).getClock();
                    o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mStartStopTokens;
                    ((api.androidx.work.impl.background.systemalarm.CommandHandler) arg1).$init(o0, o1, o2);
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCommandHandler = arg1;
                    arg1 = api.androidx.work.impl.utils.WorkTimer.$allocate();
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) arg3).getConfiguration();
                    o0 = ((api.androidx.work.Configuration) o0).getRunnableScheduler();
                    ((api.androidx.work.impl.utils.WorkTimer) arg1).$init(o0);
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mWorkTimer = arg1;
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = ((api.androidx.work.impl.WorkManagerImpl) arg3).getProcessor();
                case 6:
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mProcessor = arg2;
                    arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg3).getWorkTaskExecutor();
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mTaskExecutor = arg1;
                    if (arg4 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg4 = api.androidx.work.impl.WorkLauncherImpl.$allocate();
                    ((api.androidx.work.impl.WorkLauncherImpl) arg4).$init(arg2, arg1);
                case 9:
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mWorkLauncher = arg4;
                    ((api.androidx.work.impl.Processor) arg2).addExecutionListener(self);
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mIntents = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCurrentIntent = arg1;
                    return;
            }
        }
    }

    /** assertMainThread()V */
    public static void assertMainThread(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Looper.getMainLooper();
                    o0 = ((api.android.os.Looper) o0).getThread();
                    o1 = api.java.lang.Thread.currentThread();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Needs to be invoked on the main thread.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hasIntentWithAction(Ljava/lang/String;)Z */
    public static int hasIntentWithAction(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).assertMainThread();
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mIntents;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mIntents;
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.android.content.Intent.class);
                        o2 = ((api.android.content.Intent) o2).getAction();
                        i2 = ((api.java.lang.String) arg1).$equals(o2);
                        if (i2 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA1 = 0;
                        arg1 = null;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** processCommand()V */
    public static void processCommand(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).assertMainThread();
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mContext;
                    o1 = "ProcessCommand";
                    o0 = api.androidx.work.impl.utils.WakeLocks.newWakeLock(o0, o1);
                case 1:
                    try {
                        ((api.android.os.PowerManager$WakeLock) o0).acquire();
                        o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mWorkManager;
                        o1 = ((api.androidx.work.impl.WorkManagerImpl) o1).getWorkTaskExecutor();
                        o2 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1.$allocate();
                        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) o2).$init(self);
                        ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).executeOnTaskThread(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.os.PowerManager$WakeLock) o0).release();
                    return;
                case 3:
                    o1 = caughtError;
                    ((api.android.os.PowerManager$WakeLock) o0).release();
                    throw (Throwable) o1;
            }
        }
    }

    /** add(Landroid/content/Intent;I)Z */
    public static int add(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Adding command ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    o3 = " (";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    o3 = ")";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).assertMainThread();
                    o0 = ((api.android.content.Intent) arg1).getAction();
                    i2 = api.android.text.TextUtils.isEmpty(o0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.work.Logger.get();
                    oA2 = "Unknown command. Ignoring";
                    ((api.androidx.work.Logger) arg1).warning(o1, oA2);
                    return i3;
                case 2:
                    o1 = "ACTION_CONSTRAINTS_CHANGED";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = "ACTION_CONSTRAINTS_CHANGED";
                    i0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).hasIntentWithAction(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return i3;
                case 5:
                    o0 = "KEY_START_ID";
                    ((api.android.content.Intent) arg1).putExtra$2(o0, arg2);
                    oA2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mIntents;
                    bridge.Runtime.lock(oA2);
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mIntents;
                        i0 = ((api.java.util.List) o0).isEmpty();
                        i1 = 1;
                        i0 = i0 ^ i1;
                        o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mIntents;
                        ((api.java.util.List) o2).add(arg1);
                        if (i0 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).processCommand();
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(oA2);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** dequeueAndCheckForCompletion()V */
    public static void dequeueAndCheckForCompletion(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.TAG;
                    o2 = "Checking if commands are complete.";
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).assertMainThread();
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mIntents;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCurrentIntent;
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = api.androidx.work.Logger.get();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Removing command ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCurrentIntent;
                        ((api.java.lang.StringBuilder) o3).append$2(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o2).debug(o1, o3);
                        o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mIntents;
                        i3 = 0;
                        o3 = null;
                        o2 = ((api.java.util.List) o2).remove(i3);
                        o2 = bridge.Runtime.cast(o2, api.android.content.Intent.class);
                        o3 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCurrentIntent;
                        i2 = ((api.java.lang.Object) o2).$equals(o3);
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        i2 = 0;
                        o2 = null;
                        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCurrentIntent = o2;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.java.lang.IllegalStateException.$allocate();
                        o2 = "Dequeue-d command is not the first.";
                        ((api.java.lang.IllegalStateException) o1).$init(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mTaskExecutor;
                        o2 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o2).getSerialTaskExecutor();
                        o3 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCommandHandler;
                        i3 = ((api.androidx.work.impl.background.systemalarm.CommandHandler) o3).hasPendingCommands();
                        if (i3 != 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mIntents;
                        i3 = ((api.java.util.List) o3).isEmpty();
                        if (i3 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        i2 = ((api.androidx.work.impl.utils.taskexecutor.SerialExecutor) o2).hasPendingTasks();
                        if (i2 != 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o2 = api.androidx.work.Logger.get();
                        o3 = "No more commands & intents.";
                        ((api.androidx.work.Logger) o2).debug(o1, o3);
                        o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCompletedListener;
                        if (o1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$CommandsCompletedListener) o1).onAllCommandsCompleted();
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mIntents;
                        i1 = ((api.java.util.List) o1).isEmpty();
                        if (i1 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).processCommand();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    throw (Throwable) o1;
            }
        }
    }

    /** getProcessor()Landroidx/work/impl/Processor; */
    public static Object getProcessor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mProcessor;
        return o0;
    }

    /** getTaskExecutor()Landroidx/work/impl/utils/taskexecutor/TaskExecutor; */
    public static Object getTaskExecutor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mTaskExecutor;
        return o0;
    }

    /** getWorkManager()Landroidx/work/impl/WorkManagerImpl; */
    public static Object getWorkManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mWorkManager;
        return o0;
    }

    /** getWorkTimer()Landroidx/work/impl/utils/WorkTimer; */
    public static Object getWorkTimer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mWorkTimer;
        return o0;
    }

    /** getWorkerLauncher()Landroidx/work/impl/WorkLauncher; */
    public static Object getWorkerLauncher(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mWorkLauncher;
        return o0;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.androidx.work.Logger.get();
        o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.TAG;
        o2 = "Destroying SystemAlarmDispatcher";
        ((api.androidx.work.Logger) o0).debug(o1, o2);
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mProcessor;
        ((api.androidx.work.impl.Processor) o0).removeExecutionListener(self);
        i0 = 0;
        o0 = null;
        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCompletedListener = o0;
        return;
    }

    /** onExecuted(Landroidx/work/impl/model/WorkGenerationalId;Z)V */
    public static void onExecuted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mTaskExecutor;
        o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getMainThreadExecutor();
        o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable.$allocate();
        o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mContext;
        arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.createExecutionCompletedIntent(o2, arg1, arg2);
        arg2 = 0;
        oA2 = null;
        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$AddRunnable) o1).$init(self, arg1, arg2);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        return;
    }

    /** setCompletedListener(Landroidx/work/impl/background/systemalarm/SystemAlarmDispatcher$CommandsCompletedListener;)V */
    public static void setCompletedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCompletedListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.TAG;
                    o1 = "A completion listener for SystemAlarmDispatcher already exists.";
                    ((api.androidx.work.Logger) arg1).error(o0, o1);
                    return;
                case 2:
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) self).mCompletedListener = arg1;
                    return;
            }
        }
    }
}
