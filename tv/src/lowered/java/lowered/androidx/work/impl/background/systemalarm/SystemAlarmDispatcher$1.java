package lowered.androidx.work.impl.background.systemalarm;

/** SystemAlarmDispatcher.java (androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) */
public final class SystemAlarmDispatcher$1 {
    /** Landroidx/work/impl/background/systemalarm/SystemAlarmDispatcher; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/background/systemalarm/SystemAlarmDispatcher;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o0).mIntents;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                        o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o1).mIntents;
                        i3 = 0;
                        o3 = null;
                        o2 = ((api.java.util.List) o2).get(i3);
                        o2 = bridge.Runtime.cast(o2, api.android.content.Intent.class);
                        ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o1).mCurrentIntent = o2;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o0).mCurrentIntent;
                    if (o0 == null) { block = 11; continue; }
                case 3:
                    o0 = ((api.android.content.Intent) o0).getAction();
                    o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    o1 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o1).mCurrentIntent;
                    o2 = "KEY_START_ID";
                    i1 = ((api.android.content.Intent) o1).getIntExtra(o2, i3);
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.TAG;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Processing command ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    o5 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o5).mCurrentIntent;
                    ((api.java.lang.StringBuilder) o4).append$2(o5);
                    o5 = ", ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o2).debug(o3, o4);
                    o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o2).mContext;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " (";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o5 = ")";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o2 = api.androidx.work.impl.utils.WakeLocks.newWakeLock(o2, o4);
                case 4:
                    try {
                        o4 = api.androidx.work.Logger.get();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Acquiring operation wake lock (";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        o6 = ") ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append$2(o2);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.androidx.work.Logger) o4).debug(o3, o5);
                        ((api.android.os.PowerManager$WakeLock) o2).acquire();
                        o4 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                        o5 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o4).mCommandHandler;
                        o6 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o4).mCurrentIntent;
                        ((api.androidx.work.impl.background.systemalarm.CommandHandler) o5).onHandleIntent(o6, i1, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    o1 = api.androidx.work.Logger.get();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Releasing operation wake lock (";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ") ";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o1).debug(o3, o0);
                    ((api.android.os.PowerManager$WakeLock) o2).release();
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o0).mTaskExecutor;
                    o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getMainThreadExecutor();
                    o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$DequeueAndCheckForCompletion.$allocate();
                    o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$DequeueAndCheckForCompletion) o1).$init(o2);
                case 6:
                    ((api.java.util.concurrent.Executor) o0).execute(o1);
                    block = 11; continue;
                case 7:
                    o1 = caughtError;
                case 8:
                    try {
                        o3 = api.androidx.work.Logger.get();
                        o4 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.TAG;
                        o5 = "Unexpected error in onHandleIntent";
                        ((api.androidx.work.Logger) o3).error(o4, o5, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    o1 = api.androidx.work.Logger.get();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "Releasing operation wake lock (";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ") ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o4, o0);
                    ((api.android.os.PowerManager$WakeLock) o2).release();
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o0).mTaskExecutor;
                    o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getMainThreadExecutor();
                    o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$DequeueAndCheckForCompletion.$allocate();
                    o2 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$DequeueAndCheckForCompletion) o1).$init(o2);
                    block = 6; continue;
                case 10:
                    o1 = caughtError;
                    o3 = api.androidx.work.Logger.get();
                    o4 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.TAG;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Releasing operation wake lock (";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ") ";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.androidx.work.Logger) o3).debug(o4, o0);
                    ((api.android.os.PowerManager$WakeLock) o2).release();
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher) o0).mTaskExecutor;
                    o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getMainThreadExecutor();
                    o2 = api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$DequeueAndCheckForCompletion.$allocate();
                    o3 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1) self).this$0;
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$DequeueAndCheckForCompletion) o2).$init(o3);
                    ((api.java.util.concurrent.Executor) o0).execute(o2);
                    throw (Throwable) o1;
                case 11:
                    return;
                case 12:
                    o1 = caughtError;
                case 13:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    throw (Throwable) o1;
            }
        }
    }
}
