package lowered.androidx.work.impl;

/** WorkManagerImpl.java (androidx.work.impl.WorkManagerImpl) */
public final class WorkManagerImpl {
    public static final int CONTENT_URI_TRIGGER_API_LEVEL = 24;
    public static final int MAX_PRE_JOB_SCHEDULER_API_LEVEL = 22;
    public static final int MIN_JOB_SCHEDULER_API_LEVEL = 23;
    public static final String REMOTE_WORK_MANAGER_CLIENT = "androidx.work.multiprocess.RemoteWorkManagerClient";
    public static String TAG;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public static Object sDefaultInstance;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public static Object sDelegatedInstance;
    /** Ljava/lang/Object; */
    public static Object sLock;
    /** Landroidx/work/Configuration; */
    public Object mConfiguration;
    /** Landroid/content/Context; */
    public Object mContext;
    public boolean mForceStopRunnableCompleted;
    /** Landroidx/work/impl/utils/PreferenceUtils; */
    public Object mPreferenceUtils;
    /** Landroidx/work/impl/Processor; */
    public Object mProcessor;
    /** Landroidx/work/multiprocess/RemoteWorkManager; */
    public volatile Object mRemoteWorkManager;
    /** Landroid/content/BroadcastReceiver$PendingResult; */
    public Object mRescheduleReceiverResult;
    /** Ljava/util/List; */
    public Object mSchedulers;
    /** Landroidx/work/impl/constraints/trackers/Trackers; */
    public Object mTrackers;
    /** Landroidx/work/impl/WorkDatabase; */
    public Object mWorkDatabase;
    /** Landroidx/work/impl/utils/taskexecutor/TaskExecutor; */
    public Object mWorkTaskExecutor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "WorkManagerImpl";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.WorkManagerImpl.TAG = o0;
        i0 = 0;
        o0 = null;
        api.androidx.work.impl.WorkManagerImpl.sDelegatedInstance = o0;
        api.androidx.work.impl.WorkManagerImpl.sDefaultInstance = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.work.impl.WorkManagerImpl.sLock = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Ljava/util/List;Landroidx/work/impl/Processor;Landroidx/work/impl/constraints/trackers/Trackers;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.work.WorkManager) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.work.impl.WorkManagerImpl) self).mForceStopRunnableCompleted = i0;
                    arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    i0 = api.androidx.work.impl.WorkManagerImpl$Api24Impl.isDeviceProtectedStorage(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.Logger$LogcatLogger.$allocate();
                    i1 = ((api.androidx.work.Configuration) arg2).getMinimumLoggingLevel();
                    ((api.androidx.work.Logger$LogcatLogger) o0).$init(i1);
                    api.androidx.work.Logger.setLogger(o0);
                    ((api.androidx.work.impl.WorkManagerImpl) self).mContext = arg1;
                    ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor = arg3;
                    ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase = arg4;
                    ((api.androidx.work.impl.WorkManagerImpl) self).mProcessor = arg6;
                    ((api.androidx.work.impl.WorkManagerImpl) self).mTrackers = arg7;
                    ((api.androidx.work.impl.WorkManagerImpl) self).mConfiguration = arg2;
                    ((api.androidx.work.impl.WorkManagerImpl) self).mSchedulers = arg5;
                    arg6 = api.androidx.work.impl.utils.PreferenceUtils.$allocate();
                    ((api.androidx.work.impl.utils.PreferenceUtils) arg6).$init(arg4);
                    ((api.androidx.work.impl.WorkManagerImpl) self).mPreferenceUtils = arg6;
                    arg4 = ((api.androidx.work.impl.WorkManagerImpl) self).mProcessor;
                    arg3 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) arg3).getSerialTaskExecutor();
                    arg6 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase;
                    api.androidx.work.impl.Schedulers.registerRescheduling(arg5, arg4, arg3, arg6, arg2);
                    arg2 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
                    arg3 = api.androidx.work.impl.utils.ForceStopRunnable.$allocate();
                    ((api.androidx.work.impl.utils.ForceStopRunnable) arg3).$init(arg1, self);
                    ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) arg2).executeOnTaskThread(arg3);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Cannot initialize WorkManager in direct boot mode";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getInstance()Landroidx/work/impl/WorkManagerImpl; */
    public static Object getInstance() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.impl.WorkManagerImpl.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.work.impl.WorkManagerImpl.sDelegatedInstance;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.work.impl.WorkManagerImpl.sDefaultInstance;
                        bridge.Runtime.unlock(o0);
                        return o1;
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
                    throw (Throwable) o1;
            }
        }
    }

    /** getInstance(Landroid/content/Context;)Landroidx/work/impl/WorkManagerImpl; */
    public static Object getInstance$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.impl.WorkManagerImpl.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.work.impl.WorkManagerImpl.getInstance();
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                        i1 = (arg1 instanceof api.androidx.work.Configuration$Provider ? 1 : 0);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = arg1;
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.Configuration$Provider.class);
                        o1 = ((api.androidx.work.Configuration$Provider) o1).getWorkManagerConfiguration();
                        api.androidx.work.impl.WorkManagerImpl.initialize(arg1, o1);
                        o1 = api.androidx.work.impl.WorkManagerImpl.getInstance(arg1);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        o1 = "WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.";
                        ((api.java.lang.IllegalStateException) arg1).$init(o1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** initialize(Landroid/content/Context;Landroidx/work/Configuration;)V */
    public static void initialize$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.impl.WorkManagerImpl.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.work.impl.WorkManagerImpl.sDelegatedInstance;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o2 = api.androidx.work.impl.WorkManagerImpl.sDefaultInstance;
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        arg2 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.";
                        ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        if (o1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                        o1 = api.androidx.work.impl.WorkManagerImpl.sDefaultInstance;
                        if (o1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg1 = api.androidx.work.impl.WorkManagerImplExtKt.WorkManagerImpl(arg1, arg2);
                        api.androidx.work.impl.WorkManagerImpl.sDefaultInstance = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        arg1 = api.androidx.work.impl.WorkManagerImpl.sDefaultInstance;
                        api.androidx.work.impl.WorkManagerImpl.sDelegatedInstance = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.impl.WorkManagerImpl.getInstance();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** setDelegate(Landroidx/work/impl/WorkManagerImpl;)V */
    public static void setDelegate(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.impl.WorkManagerImpl.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        api.androidx.work.impl.WorkManagerImpl.sDelegatedInstance = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** tryInitializeMultiProcessSupport()V */
    public static void tryInitializeMultiProcessSupport(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "androidx.work.multiprocess.RemoteWorkManagerClient";
                        o0 = api.java.lang.Class.forName(o0);
                        o1 = api.android.content.Context.class;
                        o2 = api.androidx.work.impl.WorkManagerImpl.class;
                        o1 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getConstructor(o1);
                        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mContext;
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) self};
                        o0 = ((api.java.lang.reflect.Constructor) o0).newInstance(o1);
                        o0 = bridge.Runtime.cast(o0, api.androidx.work.multiprocess.RemoteWorkManager.class);
                        ((api.androidx.work.impl.WorkManagerImpl) self).mRemoteWorkManager = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.WorkManagerImpl.TAG;
                    o3 = "Unable to initialize multi-process support";
                    ((api.androidx.work.Logger) o1).debug(o2, o3, o0);
                case 3:
                    return;
            }
        }
    }

    /** beginUniqueWork(Ljava/lang/String;Landroidx/work/ExistingWorkPolicy;Ljava/util/List;)Landroidx/work/WorkContinuation; */
    public static Object beginUniqueWork(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg3).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.impl.WorkContinuationImpl.$allocate();
                    ((api.androidx.work.impl.WorkContinuationImpl) o0).$init(self, arg1, arg2, arg3);
                    return o0;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "beginUniqueWork needs at least one OneTimeWorkRequest.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** beginWith(Ljava/util/List;)Landroidx/work/WorkContinuation; */
    public static Object beginWith(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.impl.WorkContinuationImpl.$allocate();
                    ((api.androidx.work.impl.WorkContinuationImpl) o0).$init(self, arg1);
                    return o0;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "beginWith needs at least one OneTimeWorkRequest.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** cancelAllWork()Landroidx/work/Operation; */
    public static Object cancelAllWork(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.work.impl.utils.CancelWorkRunnable.forAll(self);
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).executeOnTaskThread(o0);
        o0 = ((api.androidx.work.impl.utils.CancelWorkRunnable) o0).getOperation();
        return o0;
    }

    /** cancelAllWorkByTag(Ljava/lang/String;)Landroidx/work/Operation; */
    public static Object cancelAllWorkByTag(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.androidx.work.impl.utils.CancelWorkRunnable.forTag(arg1, self);
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).executeOnTaskThread(arg1);
        arg1 = ((api.androidx.work.impl.utils.CancelWorkRunnable) arg1).getOperation();
        return arg1;
    }

    /** cancelUniqueWork(Ljava/lang/String;)Landroidx/work/Operation; */
    public static Object cancelUniqueWork(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        arg1 = api.androidx.work.impl.utils.CancelWorkRunnable.forName(arg1, self, i0);
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).executeOnTaskThread(arg1);
        arg1 = ((api.androidx.work.impl.utils.CancelWorkRunnable) arg1).getOperation();
        return arg1;
    }

    /** cancelWorkById(Ljava/util/UUID;)Landroidx/work/Operation; */
    public static Object cancelWorkById(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.androidx.work.impl.utils.CancelWorkRunnable.forId(arg1, self);
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).executeOnTaskThread(arg1);
        arg1 = ((api.androidx.work.impl.utils.CancelWorkRunnable) arg1).getOperation();
        return arg1;
    }

    /** createCancelPendingIntent(Ljava/util/UUID;)Landroid/app/PendingIntent; */
    public static Object createCancelPendingIntent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mContext;
                    arg1 = ((api.java.util.UUID) arg1).$toString();
                    arg1 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.createCancelWorkIntent(o0, arg1);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 0xa000000;
                    block = 3; continue;
                case 2:
                    i0 = 0x8000000;
                case 3:
                    o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mContext;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.android.app.PendingIntent.getService(o1, i2, arg1, i0);
                    return arg1;
            }
        }
    }

    /** createWorkContinuationForUniquePeriodicWork(Ljava/lang/String;Landroidx/work/ExistingPeriodicWorkPolicy;Landroidx/work/PeriodicWorkRequest;)Landroidx/work/impl/WorkContinuationImpl; */
    public static Object createWorkContinuationForUniquePeriodicWork(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.ExistingPeriodicWorkPolicy.KEEP;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.work.ExistingWorkPolicy.KEEP;
                    block = 3; continue;
                case 2:
                    arg2 = api.androidx.work.ExistingWorkPolicy.REPLACE;
                case 3:
                    o0 = api.androidx.work.impl.WorkContinuationImpl.$allocate();
                    arg3 = api.java.util.Collections.singletonList(arg3);
                    ((api.androidx.work.impl.WorkContinuationImpl) o0).$init(self, arg1, arg2, arg3);
                    return o0;
            }
        }
    }

    /** enqueue(Ljava/util/List;)Landroidx/work/Operation; */
    public static Object enqueue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.impl.WorkContinuationImpl.$allocate();
                    ((api.androidx.work.impl.WorkContinuationImpl) o0).$init(self, arg1);
                    arg1 = ((api.androidx.work.impl.WorkContinuationImpl) o0).enqueue();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "enqueue needs at least one WorkRequest.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** enqueueUniquePeriodicWork(Ljava/lang/String;Landroidx/work/ExistingPeriodicWorkPolicy;Landroidx/work/PeriodicWorkRequest;)Landroidx/work/Operation; */
    public static Object enqueueUniquePeriodicWork(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.ExistingPeriodicWorkPolicy.UPDATE;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.work.impl.WorkerUpdater.enqueueUniquelyNamedPeriodic(self, arg1, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.work.impl.WorkManagerImpl) self).createWorkContinuationForUniquePeriodicWork(arg1, arg2, arg3);
                    arg1 = ((api.androidx.work.impl.WorkContinuationImpl) arg1).enqueue();
                    return arg1;
            }
        }
    }

    /** enqueueUniqueWork(Ljava/lang/String;Landroidx/work/ExistingWorkPolicy;Ljava/util/List;)Landroidx/work/Operation; */
    public static Object enqueueUniqueWork(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.WorkContinuationImpl.$allocate();
        ((api.androidx.work.impl.WorkContinuationImpl) o0).$init(self, arg1, arg2, arg3);
        arg1 = ((api.androidx.work.impl.WorkContinuationImpl) o0).enqueue();
        return arg1;
    }

    /** getApplicationContext()Landroid/content/Context; */
    public static Object getApplicationContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mContext;
        return o0;
    }

    /** getConfiguration()Landroidx/work/Configuration; */
    public static Object getConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mConfiguration;
        return o0;
    }

    /** getLastCancelAllTimeMillis()La6/a; */
    public static Object getLastCancelAllTimeMillis(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.work.impl.utils.futures.SettableFuture.create();
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mPreferenceUtils;
        o2 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        o3 = api.androidx.work.impl.WorkManagerImpl$1.$allocate();
        ((api.androidx.work.impl.WorkManagerImpl$1) o3).$init(self, o0, o1);
        ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o2).executeOnTaskThread(o3);
        return o0;
    }

    /** getLastCancelAllTimeMillisLiveData()Landroidx/lifecycle/LiveData; */
    public static Object getLastCancelAllTimeMillisLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mPreferenceUtils;
        o0 = ((api.androidx.work.impl.utils.PreferenceUtils) o0).getLastCancelAllTimeMillisLiveData();
        return o0;
    }

    /** getPreferenceUtils()Landroidx/work/impl/utils/PreferenceUtils; */
    public static Object getPreferenceUtils(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mPreferenceUtils;
        return o0;
    }

    /** getProcessor()Landroidx/work/impl/Processor; */
    public static Object getProcessor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mProcessor;
        return o0;
    }

    /** getRemoteWorkManager()Landroidx/work/multiprocess/RemoteWorkManager; */
    public static Object getRemoteWorkManager(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mRemoteWorkManager;
                    if (o0 != null) { block = 11; continue; }
                case 1:
                    o0 = api.androidx.work.impl.WorkManagerImpl.sLock;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mRemoteWorkManager;
                        if (o1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        ((api.androidx.work.impl.WorkManagerImpl) self).tryInitializeMultiProcessSupport();
                        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mRemoteWorkManager;
                        if (o1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mConfiguration;
                        o1 = ((api.androidx.work.Configuration) o1).getDefaultProcessName();
                        i1 = api.android.text.TextUtils.isEmpty(o1);
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o1 = "Invalid multiprocess configuration. Define an `implementation` dependency on :work:work-multiprocess library";
                        o2 = api.java.lang.IllegalStateException.$allocate();
                        ((api.java.lang.IllegalStateException) o2).$init(o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    throw (Throwable) o1;
                case 11:
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mRemoteWorkManager;
                    return o0;
            }
        }
    }

    /** getSchedulers()Ljava/util/List; */
    public static Object getSchedulers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mSchedulers;
        return o0;
    }

    /** getTrackers()Landroidx/work/impl/constraints/trackers/Trackers; */
    public static Object getTrackers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mTrackers;
        return o0;
    }

    /** getWorkDatabase()Landroidx/work/impl/WorkDatabase; */
    public static Object getWorkDatabase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase;
        return o0;
    }

    /** getWorkInfoById(Ljava/util/UUID;)La6/a; */
    public static Object getWorkInfoById(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.androidx.work.impl.utils.StatusRunnable.forUUID(self, arg1);
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getSerialTaskExecutor();
        ((api.java.util.concurrent.Executor) o0).execute(arg1);
        arg1 = ((api.androidx.work.impl.utils.StatusRunnable) arg1).getFuture();
        return arg1;
    }

    /** getWorkInfoByIdFlow(Ljava/util/UUID;)LS8/e; */
    public static Object getWorkInfoByIdFlow(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).getWorkDatabase();
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
        arg1 = api.androidx.work.impl.model.WorkSpecDaoKt.getWorkStatusPojoFlowDataForIds(o0, arg1);
        return arg1;
    }

    /** getWorkInfoByIdLiveData(Ljava/util/UUID;)Landroidx/lifecycle/LiveData; */
    public static Object getWorkInfoByIdLiveData(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
        arg1 = ((api.java.util.UUID) arg1).$toString();
        arg1 = api.java.util.Collections.singletonList(arg1);
        arg1 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getWorkStatusPojoLiveDataForIds(arg1);
        o0 = api.androidx.work.impl.WorkManagerImpl$2.$allocate();
        ((api.androidx.work.impl.WorkManagerImpl$2) o0).$init(self);
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        arg1 = api.androidx.work.impl.utils.LiveDataUtils.dedupedMappedLiveDataFor(arg1, o0, o1);
        return arg1;
    }

    /** getWorkInfos(Landroidx/work/WorkQuery;)La6/a; */
    public static Object getWorkInfos(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.androidx.work.impl.utils.StatusRunnable.forWorkQuerySpec(self, arg1);
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getSerialTaskExecutor();
        ((api.java.util.concurrent.Executor) o0).execute(arg1);
        arg1 = ((api.androidx.work.impl.utils.StatusRunnable) arg1).getFuture();
        return arg1;
    }

    /** getWorkInfosById(Ljava/util/List;)Landroidx/lifecycle/LiveData; */
    public static Object getWorkInfosById(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
        arg1 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getWorkStatusPojoLiveDataForIds(arg1);
        o0 = api.androidx.work.impl.model.WorkSpec.WORK_INFO_MAPPER;
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        arg1 = api.androidx.work.impl.utils.LiveDataUtils.dedupedMappedLiveDataFor(arg1, o0, o1);
        return arg1;
    }

    /** getWorkInfosByTag(Ljava/lang/String;)La6/a; */
    public static Object getWorkInfosByTag(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.androidx.work.impl.utils.StatusRunnable.forTag(self, arg1);
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getSerialTaskExecutor();
        ((api.java.util.concurrent.Executor) o0).execute(arg1);
        arg1 = ((api.androidx.work.impl.utils.StatusRunnable) arg1).getFuture();
        return arg1;
    }

    /** getWorkInfosByTagFlow(Ljava/lang/String;)LS8/e; */
    public static Object getWorkInfosByTagFlow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        o1 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).getTaskCoroutineDispatcher();
        arg1 = api.androidx.work.impl.model.WorkSpecDaoKt.getWorkStatusPojoFlowForTag(o0, o1, arg1);
        return arg1;
    }

    /** getWorkInfosByTagLiveData(Ljava/lang/String;)Landroidx/lifecycle/LiveData; */
    public static Object getWorkInfosByTagLiveData(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
        arg1 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getWorkStatusPojoLiveDataForTag(arg1);
        o0 = api.androidx.work.impl.model.WorkSpec.WORK_INFO_MAPPER;
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        arg1 = api.androidx.work.impl.utils.LiveDataUtils.dedupedMappedLiveDataFor(arg1, o0, o1);
        return arg1;
    }

    /** getWorkInfosFlow(Landroidx/work/WorkQuery;)LS8/e; */
    public static Object getWorkInfosFlow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).rawWorkInfoDao();
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        o1 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).getTaskCoroutineDispatcher();
        arg1 = api.androidx.work.impl.utils.RawQueries.toRawQuery(arg1);
        arg1 = api.androidx.work.impl.model.RawWorkInfoDaoKt.getWorkInfoPojosFlow(o0, o1, arg1);
        return arg1;
    }

    /** getWorkInfosForUniqueWork(Ljava/lang/String;)La6/a; */
    public static Object getWorkInfosForUniqueWork(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.androidx.work.impl.utils.StatusRunnable.forUniqueWork(self, arg1);
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getSerialTaskExecutor();
        ((api.java.util.concurrent.Executor) o0).execute(arg1);
        arg1 = ((api.androidx.work.impl.utils.StatusRunnable) arg1).getFuture();
        return arg1;
    }

    /** getWorkInfosForUniqueWorkFlow(Ljava/lang/String;)LS8/e; */
    public static Object getWorkInfosForUniqueWorkFlow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        o1 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).getTaskCoroutineDispatcher();
        arg1 = api.androidx.work.impl.model.WorkSpecDaoKt.getWorkStatusPojoFlowForName(o0, o1, arg1);
        return arg1;
    }

    /** getWorkInfosForUniqueWorkLiveData(Ljava/lang/String;)Landroidx/lifecycle/LiveData; */
    public static Object getWorkInfosForUniqueWorkLiveData(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
        arg1 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getWorkStatusPojoLiveDataForName(arg1);
        o0 = api.androidx.work.impl.model.WorkSpec.WORK_INFO_MAPPER;
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        arg1 = api.androidx.work.impl.utils.LiveDataUtils.dedupedMappedLiveDataFor(arg1, o0, o1);
        return arg1;
    }

    /** getWorkInfosLiveData(Landroidx/work/WorkQuery;)Landroidx/lifecycle/LiveData; */
    public static Object getWorkInfosLiveData(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).rawWorkInfoDao();
        arg1 = api.androidx.work.impl.utils.RawQueries.toRawQuery(arg1);
        arg1 = ((api.androidx.work.impl.model.RawWorkInfoDao) o0).getWorkInfoPojosLiveData(arg1);
        o0 = api.androidx.work.impl.model.WorkSpec.WORK_INFO_MAPPER;
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        arg1 = api.androidx.work.impl.utils.LiveDataUtils.dedupedMappedLiveDataFor(arg1, o0, o1);
        return arg1;
    }

    /** getWorkTaskExecutor()Landroidx/work/impl/utils/taskexecutor/TaskExecutor; */
    public static Object getWorkTaskExecutor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        return o0;
    }

    /** onForceStopRunnableCompleted()V */
    public static void onForceStopRunnableCompleted(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.impl.WorkManagerImpl.sLock;
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                case 1:
                    try {
                        ((api.androidx.work.impl.WorkManagerImpl) self).mForceStopRunnableCompleted = i1;
                        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mRescheduleReceiverResult;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.android.content.BroadcastReceiver$PendingResult) o1).finish();
                        i1 = 0;
                        o1 = null;
                        ((api.androidx.work.impl.WorkManagerImpl) self).mRescheduleReceiverResult = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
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
                    throw (Throwable) o1;
            }
        }
    }

    /** pruneWork()Landroidx/work/Operation; */
    public static Object pruneWork(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.work.impl.utils.PruneWorkRunnable.$allocate();
        ((api.androidx.work.impl.utils.PruneWorkRunnable) o0).$init(self);
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).executeOnTaskThread(o0);
        o0 = ((api.androidx.work.impl.utils.PruneWorkRunnable) o0).getOperation();
        return o0;
    }

    /** rescheduleEligibleWork()V */
    public static void rescheduleEligibleWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).getApplicationContext();
        api.androidx.work.impl.background.systemjob.SystemJobScheduler.cancelAll(o0);
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).getWorkDatabase();
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workSpecDao();
        ((api.androidx.work.impl.model.WorkSpecDao) o0).resetScheduledState();
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).getConfiguration();
        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).getWorkDatabase();
        o2 = ((api.androidx.work.impl.WorkManagerImpl) self).getSchedulers();
        api.androidx.work.impl.Schedulers.schedule(o0, o1, o2);
        return;
    }

    /** setReschedulePendingResult(Landroid/content/BroadcastReceiver$PendingResult;)V */
    public static void setReschedulePendingResult(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.impl.WorkManagerImpl.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.WorkManagerImpl) self).mRescheduleReceiverResult;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.android.content.BroadcastReceiver$PendingResult) o1).finish();
                        block = 4; continue;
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
                        ((api.androidx.work.impl.WorkManagerImpl) self).mRescheduleReceiverResult = arg1;
                        i1 = ((api.androidx.work.impl.WorkManagerImpl) self).mForceStopRunnableCompleted;
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.BroadcastReceiver$PendingResult) arg1).finish();
                        iA1 = 0;
                        arg1 = null;
                        ((api.androidx.work.impl.WorkManagerImpl) self).mRescheduleReceiverResult = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** stopForegroundWork(Landroidx/work/impl/model/WorkGenerationalId;)V */
    public static void stopForegroundWork(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) self).mWorkTaskExecutor;
        o1 = api.androidx.work.impl.utils.StopWorkRunnable.$allocate();
        o2 = ((api.androidx.work.impl.WorkManagerImpl) self).mProcessor;
        o3 = api.androidx.work.impl.StartStopToken.$allocate();
        ((api.androidx.work.impl.StartStopToken) o3).$init(arg1);
        iA1 = 1;
        ((api.androidx.work.impl.utils.StopWorkRunnable) o1).$init(o2, o3, iA1);
        ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).executeOnTaskThread(o1);
        return;
    }

    /** updateWork(Landroidx/work/WorkRequest;)La6/a; */
    public static Object updateWork(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.work.impl.WorkerUpdater.updateWorkImpl(self, arg1);
        return arg1;
    }
}
