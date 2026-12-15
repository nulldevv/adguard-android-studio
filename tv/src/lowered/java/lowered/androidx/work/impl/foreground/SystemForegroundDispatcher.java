package lowered.androidx.work.impl.foreground;

/** SystemForegroundDispatcher.java (androidx.work.impl.foreground.SystemForegroundDispatcher) */
public final class SystemForegroundDispatcher {
    public static final String ACTION_CANCEL_WORK = "ACTION_CANCEL_WORK";
    public static final String ACTION_NOTIFY = "ACTION_NOTIFY";
    public static final String ACTION_START_FOREGROUND = "ACTION_START_FOREGROUND";
    public static final String ACTION_STOP_FOREGROUND = "ACTION_STOP_FOREGROUND";
    public static final String KEY_FOREGROUND_SERVICE_TYPE = "KEY_FOREGROUND_SERVICE_TYPE";
    public static final String KEY_GENERATION = "KEY_GENERATION";
    public static final String KEY_NOTIFICATION = "KEY_NOTIFICATION";
    public static final String KEY_NOTIFICATION_ID = "KEY_NOTIFICATION_ID";
    public static final String KEY_WORKSPEC_ID = "KEY_WORKSPEC_ID";
    public static String TAG;
    /** Landroidx/work/impl/foreground/SystemForegroundDispatcher$Callback; */
    public Object mCallback;
    /** Landroidx/work/impl/constraints/WorkConstraintsTracker; */
    public Object mConstraintsTracker;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroidx/work/impl/model/WorkGenerationalId; */
    public Object mCurrentForegroundId;
    /** Ljava/util/Map; */
    public Object mForegroundInfoById;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Landroidx/work/impl/utils/taskexecutor/TaskExecutor; */
    public Object mTaskExecutor;
    /** Ljava/util/Map; */
    public Object mTrackedWorkSpecs;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object mWorkManagerImpl;
    /** Ljava/util/Map; */
    public Object mWorkSpecById;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "SystemFgDispatcher";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.foreground.SystemForegroundDispatcher.TAG = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mContext = arg1;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mLock = o0;
        arg1 = api.androidx.work.impl.WorkManagerImpl.getInstance(arg1);
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkManagerImpl = arg1;
        arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getWorkTaskExecutor();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mTaskExecutor = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCurrentForegroundId = arg1;
        arg1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg1).$init();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mForegroundInfoById = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mTrackedWorkSpecs = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkSpecById = arg1;
        arg1 = api.androidx.work.impl.constraints.WorkConstraintsTracker.$allocate();
        o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkManagerImpl;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getTrackers();
        ((api.androidx.work.impl.constraints.WorkConstraintsTracker) arg1).$init(o0);
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mConstraintsTracker = arg1;
        arg1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkManagerImpl;
        arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getProcessor();
        ((api.androidx.work.impl.Processor) arg1).addExecutionListener(self);
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/impl/WorkManagerImpl;Landroidx/work/impl/constraints/WorkConstraintsTracker;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mContext = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mLock = arg1;
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkManagerImpl = arg2;
        arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg2).getWorkTaskExecutor();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mTaskExecutor = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCurrentForegroundId = arg1;
        arg1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg1).$init();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mForegroundInfoById = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mTrackedWorkSpecs = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkSpecById = arg1;
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mConstraintsTracker = arg3;
        arg1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkManagerImpl;
        arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getProcessor();
        ((api.androidx.work.impl.Processor) arg1).addExecutionListener(self);
        return;
    }

    /** access$000(Landroidx/work/impl/foreground/SystemForegroundDispatcher;)Landroidx/work/impl/WorkManagerImpl; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) arg1).mWorkManagerImpl;
        return arg1;
    }

    /** access$100(Landroidx/work/impl/foreground/SystemForegroundDispatcher;)Landroidx/work/impl/utils/taskexecutor/TaskExecutor; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) arg1).mTaskExecutor;
        return arg1;
    }

    /** createCancelWorkIntent(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object createCancelWorkIntent(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.foreground.SystemForegroundService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_CANCEL_WORK";
        ((api.android.content.Intent) o0).setAction(arg1);
        arg1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg1).$init();
        o1 = "workspec://";
        ((api.java.lang.StringBuilder) arg1).append(o1);
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        arg1 = api.android.net.Uri.parse(arg1);
        ((api.android.content.Intent) o0).setData(arg1);
        arg1 = "KEY_WORKSPEC_ID";
        ((api.android.content.Intent) o0).putExtra(arg1, arg2);
        return o0;
    }

    /** createNotifyIntent(Landroid/content/Context;Landroidx/work/impl/model/WorkGenerationalId;Landroidx/work/ForegroundInfo;)Landroid/content/Intent; */
    public static Object createNotifyIntent(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0, iA1 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.foreground.SystemForegroundService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_NOTIFY";
        ((api.android.content.Intent) o0).setAction(arg1);
        iA0 = ((api.androidx.work.ForegroundInfo) arg3).getNotificationId();
        o1 = "KEY_NOTIFICATION_ID";
        ((api.android.content.Intent) o0).putExtra$2(o1, iA0);
        arg1 = "KEY_FOREGROUND_SERVICE_TYPE";
        i1 = ((api.androidx.work.ForegroundInfo) arg3).getForegroundServiceType();
        ((api.android.content.Intent) o0).putExtra$2(arg1, i1);
        arg1 = "KEY_NOTIFICATION";
        arg3 = ((api.androidx.work.ForegroundInfo) arg3).getNotification();
        ((api.android.content.Intent) o0).putExtra$5(arg1, arg3);
        arg1 = ((api.androidx.work.impl.model.WorkGenerationalId) arg2).getWorkSpecId();
        arg3 = "KEY_WORKSPEC_ID";
        ((api.android.content.Intent) o0).putExtra(arg3, arg1);
        arg1 = "KEY_GENERATION";
        iA1 = ((api.androidx.work.impl.model.WorkGenerationalId) arg2).getGeneration();
        ((api.android.content.Intent) o0).putExtra$2(arg1, iA1);
        return o0;
    }

    /** createStartForegroundIntent(Landroid/content/Context;Landroidx/work/impl/model/WorkGenerationalId;Landroidx/work/ForegroundInfo;)Landroid/content/Intent; */
    public static Object createStartForegroundIntent(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0, iA1 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.foreground.SystemForegroundService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_START_FOREGROUND";
        ((api.android.content.Intent) o0).setAction(arg1);
        arg1 = ((api.androidx.work.impl.model.WorkGenerationalId) arg2).getWorkSpecId();
        o1 = "KEY_WORKSPEC_ID";
        ((api.android.content.Intent) o0).putExtra(o1, arg1);
        arg1 = "KEY_GENERATION";
        iA1 = ((api.androidx.work.impl.model.WorkGenerationalId) arg2).getGeneration();
        ((api.android.content.Intent) o0).putExtra$2(arg1, iA1);
        iA0 = ((api.androidx.work.ForegroundInfo) arg3).getNotificationId();
        arg2 = "KEY_NOTIFICATION_ID";
        ((api.android.content.Intent) o0).putExtra$2(arg2, iA0);
        arg1 = "KEY_FOREGROUND_SERVICE_TYPE";
        iA1 = ((api.androidx.work.ForegroundInfo) arg3).getForegroundServiceType();
        ((api.android.content.Intent) o0).putExtra$2(arg1, iA1);
        arg1 = "KEY_NOTIFICATION";
        arg2 = ((api.androidx.work.ForegroundInfo) arg3).getNotification();
        ((api.android.content.Intent) o0).putExtra$5(arg1, arg2);
        return o0;
    }

    /** createStopForegroundIntent(Landroid/content/Context;)Landroid/content/Intent; */
    public static Object createStopForegroundIntent(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.androidx.work.impl.foreground.SystemForegroundService.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg1 = "ACTION_STOP_FOREGROUND";
        ((api.android.content.Intent) o0).setAction(arg1);
        return o0;
    }

    /** handleCancelWork(Landroid/content/Intent;)V */
    public static void handleCancelWork(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Stopping foreground work for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).info(o1, o2);
                    o0 = "KEY_WORKSPEC_ID";
                    arg1 = ((api.android.content.Intent) arg1).getStringExtra(o0);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkManagerImpl;
                    arg1 = api.java.util.UUID.fromString(arg1);
                    ((api.androidx.work.impl.WorkManagerImpl) o0).cancelWorkById(arg1);
                case 3:
                    return;
            }
        }
    }

    /** handleNotify(Landroid/content/Intent;)V */
    public static void handleNotify(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "KEY_NOTIFICATION_ID";
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.android.content.Intent) arg1).getIntExtra(o0, i1);
                    o2 = "KEY_FOREGROUND_SERVICE_TYPE";
                    i2 = ((api.android.content.Intent) arg1).getIntExtra(o2, i1);
                    o3 = "KEY_WORKSPEC_ID";
                    o3 = ((api.android.content.Intent) arg1).getStringExtra(o3);
                    o4 = "KEY_GENERATION";
                    i4 = ((api.android.content.Intent) arg1).getIntExtra(o4, i1);
                    o5 = api.androidx.work.impl.model.WorkGenerationalId.$allocate();
                    ((api.androidx.work.impl.model.WorkGenerationalId) o5).$init(o3, i4);
                    o4 = "KEY_NOTIFICATION";
                    arg1 = ((api.android.content.Intent) arg1).getParcelableExtra(o4);
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Notification.class);
                    o4 = api.androidx.work.Logger.get();
                    o6 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.TAG;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Notifying with (id:";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i0);
                    o8 = ", workSpecId: ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    o3 = ", notificationType :";
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    ((api.java.lang.StringBuilder) o7).append(i2);
                    o3 = ")";
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.androidx.work.Logger) o4).debug(o6, o3);
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    o3 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback;
                    if (o3 == null) { block = 11; continue; }
                case 2:
                    o3 = api.androidx.work.ForegroundInfo.$allocate();
                    ((api.androidx.work.ForegroundInfo) o3).$init(i0, arg1, i2);
                    o4 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mForegroundInfoById;
                    ((api.java.util.Map) o4).put(o5, o3);
                    o3 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCurrentForegroundId;
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCurrentForegroundId = o5;
                    o1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback;
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$Callback) o1).startForeground(i0, i2, arg1);
                    block = 11; continue;
                case 4:
                    o3 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback;
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$Callback) o3).$notify(i0, arg1);
                    if (i2 == 0) { block = 11; continue; }
                case 5:
                    iA1 = api.android.os.Build$VERSION.SDK_INT;
                    i0 = 29;
                    if (iA1 < i0) { block = 11; continue; }
                case 6:
                    arg1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mForegroundInfoById;
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.ForegroundInfo.class);
                    i0 = ((api.androidx.work.ForegroundInfo) o0).getForegroundServiceType();
                    i1 = i1 | i0;
                    block = 7; continue;
                case 9:
                    arg1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mForegroundInfoById;
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCurrentForegroundId;
                    arg1 = ((api.java.util.Map) arg1).get(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.work.ForegroundInfo.class);
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback;
                    i2 = ((api.androidx.work.ForegroundInfo) arg1).getNotificationId();
                    arg1 = ((api.androidx.work.ForegroundInfo) arg1).getNotification();
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$Callback) o0).startForeground(i2, i1, arg1);
                case 11:
                    return;
            }
        }
    }

    /** handleStartForeground(Landroid/content/Intent;)V */
    public static void handleStartForeground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.work.Logger.get();
        o1 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.TAG;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Started foreground service ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        o2 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.androidx.work.Logger) o0).info(o1, o2);
        o0 = "KEY_WORKSPEC_ID";
        arg1 = ((api.android.content.Intent) arg1).getStringExtra(o0);
        o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mTaskExecutor;
        o1 = api.androidx.work.impl.foreground.SystemForegroundDispatcher$1.$allocate();
        ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$1) o1).$init(self, arg1);
        ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).executeOnTaskThread(o1);
        return;
    }

    /** handleStop(Landroid/content/Intent;)V */
    public static void handleStop(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.TAG;
                    o1 = "Stopping foreground service";
                    ((api.androidx.work.Logger) arg1).info(o0, o1);
                    arg1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$Callback) arg1).stop();
                case 2:
                    return;
            }
        }
    }

    /** onConstraintsStateChanged(Landroidx/work/impl/model/WorkSpec;Landroidx/work/impl/constraints/ConstraintsState;)V */
    public static void onConstraintsStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = (arg2 instanceof api.androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet ? 1 : 0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.work.impl.model.WorkSpec) arg1).id;
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Constraints unmet for WorkSpec ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, arg2);
                    arg2 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkManagerImpl;
                    arg1 = api.androidx.work.impl.model.WorkSpecKt.generationalId(arg1);
                    ((api.androidx.work.impl.WorkManagerImpl) arg2).stopForegroundWork(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback = o0;
                    o1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mLock;
                    bridge.Runtime.lock(o1);
                case 1:
                    try {
                        o2 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mTrackedWorkSpecs;
                        o2 = ((api.java.util.Map) o2).values();
                        o2 = ((api.java.util.Collection) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o2).hasNext();
                        if (i3 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o2).next();
                        o3 = bridge.Runtime.cast(o3, api.X7.Job$n0.class);
                        ((api.X7.Job$n0) o3).i(o0);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkManagerImpl;
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getProcessor();
                    ((api.androidx.work.impl.Processor) o0).removeExecutionListener(self);
                    return;
                case 7:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** onExecuted(Landroidx/work/impl/model/WorkGenerationalId;Z)V */
    public static void onExecuted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mLock;
                    bridge.Runtime.lock(oA2);
                case 1:
                    try {
                        o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mWorkSpecById;
                        o0 = ((api.java.util.Map) o0).remove(arg1);
                        o0 = bridge.Runtime.cast(o0, api.androidx.work.impl.model.WorkSpec.class);
                        i1 = 0;
                        o1 = null;
                        if (o0 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mTrackedWorkSpecs;
                        o0 = ((api.java.util.Map) o0).remove(arg1);
                        o0 = bridge.Runtime.cast(o0, api.X7.Job$n0.class);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.X7.Job$n0) o0).i(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    oA2 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mForegroundInfoById;
                    oA2 = ((api.java.util.Map) oA2).remove(arg1);
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.work.ForegroundInfo.class);
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCurrentForegroundId;
                    i0 = ((api.androidx.work.impl.model.WorkGenerationalId) arg1).$equals(o0);
                    if (i0 == 0) { block = 16; continue; }
                case 9:
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mForegroundInfoById;
                    i0 = ((api.java.util.Map) o0).size();
                    if (i0 <= 0) { block = 15; continue; }
                case 10:
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mForegroundInfoById;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                case 11:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    block = 11; continue;
                case 13:
                    o0 = ((api.java.util.Map$Entry) o1).getKey();
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.impl.model.WorkGenerationalId.class);
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCurrentForegroundId = o0;
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback;
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    o0 = ((api.java.util.Map$Entry) o1).getValue();
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.ForegroundInfo.class);
                    o1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback;
                    i2 = ((api.androidx.work.ForegroundInfo) o0).getNotificationId();
                    i3 = ((api.androidx.work.ForegroundInfo) o0).getForegroundServiceType();
                    o4 = ((api.androidx.work.ForegroundInfo) o0).getNotification();
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$Callback) o1).startForeground(i2, i3, o4);
                    o1 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback;
                    i0 = ((api.androidx.work.ForegroundInfo) o0).getNotificationId();
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$Callback) o1).cancelNotification(i0);
                    block = 16; continue;
                case 15:
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCurrentForegroundId = o1;
                case 16:
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback;
                    if (oA2 == null) { block = 19; continue; }
                case 17:
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Removing Notification (id: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i4 = ((api.androidx.work.ForegroundInfo) oA2).getNotificationId();
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o4 = ", workSpecId: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = ", notificationType: ";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    iA1 = ((api.androidx.work.ForegroundInfo) oA2).getForegroundServiceType();
                    ((api.java.lang.StringBuilder) o3).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, arg1);
                    iA1 = ((api.androidx.work.ForegroundInfo) oA2).getNotificationId();
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher$Callback) o0).cancelNotification(iA1);
                case 19:
                    return;
                case 20:
                    try {
                        bridge.Runtime.unlock(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 21:
                    throw (Throwable) arg1;
            }
        }
    }

    /** onStartCommand(Landroid/content/Intent;)V */
    public static void onStartCommand(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Intent) arg1).getAction();
                    o1 = "ACTION_START_FOREGROUND";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).handleStartForeground(arg1);
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).handleNotify(arg1);
                    block = 8; continue;
                case 2:
                    o1 = "ACTION_NOTIFY";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).handleNotify(arg1);
                    block = 8; continue;
                case 4:
                    o1 = "ACTION_CANCEL_WORK";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).handleCancelWork(arg1);
                    block = 8; continue;
                case 6:
                    o1 = "ACTION_STOP_FOREGROUND";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).handleStop(arg1);
                case 8:
                    return;
            }
        }
    }

    /** setCallback(Landroidx/work/impl/foreground/SystemForegroundDispatcher$Callback;)V */
    public static void setCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.TAG;
                    o1 = "A callback already exists.";
                    ((api.androidx.work.Logger) arg1).error(o0, o1);
                    return;
                case 2:
                    ((api.androidx.work.impl.foreground.SystemForegroundDispatcher) self).mCallback = arg1;
                    return;
            }
        }
    }
}
