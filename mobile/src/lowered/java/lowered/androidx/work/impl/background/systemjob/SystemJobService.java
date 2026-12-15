package lowered.androidx.work.impl.background.systemjob;

/** SystemJobService.java (androidx.work.impl.background.systemjob.SystemJobService) */
public final class SystemJobService {
    public static String TAG;
    /** Ljava/util/Map; */
    public Object mJobParameters;
    /** Landroidx/work/impl/StartStopTokens; */
    public Object mStartStopTokens;
    /** Landroidx/work/impl/WorkLauncher; */
    public Object mWorkLauncher;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object mWorkManagerImpl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "SystemJobService";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.systemjob.SystemJobService.TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.job.JobService) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mJobParameters = o0;
        o0 = api.androidx.work.impl.StartStopTokens.$allocate();
        ((api.androidx.work.impl.StartStopTokens) o0).$init();
        ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mStartStopTokens = o0;
        return;
    }

    /** stopReason(I)I */
    public static int stopReason(int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 0: block = 2; continue;
                        case 1: block = 2; continue;
                        case 2: block = 2; continue;
                        case 3: block = 2; continue;
                        case 4: block = 2; continue;
                        case 5: block = 2; continue;
                        case 6: block = 2; continue;
                        case 7: block = 2; continue;
                        case 8: block = 2; continue;
                        case 9: block = 2; continue;
                        case 10: block = 2; continue;
                        case 11: block = 2; continue;
                        case 12: block = 2; continue;
                        case 13: block = 2; continue;
                        case 14: block = 2; continue;
                        case 15: block = 2; continue;
                    }
                case 1:
                    arg1 = -512;
                case 2:
                    return arg1;
            }
        }
    }

    /** workGenerationalIdFromJobParameters(Landroid/app/job/JobParameters;)Landroidx/work/impl/model/WorkGenerationalId; */
    public static Object workGenerationalIdFromJobParameters(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "EXTRA_WORK_SPEC_ID";
                case 1:
                    try {
                        arg1 = ((api.android.app.job.JobParameters) arg1).getExtras();
                        if (arg1 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.work.impl.model.WorkGenerationalId.$allocate();
                        o0 = ((api.android.os.BaseBundle) arg1).getString(o0);
                        o2 = "EXTRA_WORK_SPEC_GENERATION";
                        iA0 = ((api.android.os.BaseBundle) arg1).getInt(o2);
                        ((api.androidx.work.impl.model.WorkGenerationalId) o1).$init(o0, iA0);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return o1;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Service) self).$parent$onCreate();
                case 1:
                    try {
                        o0 = ((api.android.content.Context) self).getApplicationContext();
                        o0 = api.androidx.work.impl.WorkManagerImpl.getInstance(o0);
                        ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mWorkManagerImpl = o0;
                        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getProcessor();
                        o1 = api.androidx.work.impl.WorkLauncherImpl.$allocate();
                        o2 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mWorkManagerImpl;
                        o2 = ((api.androidx.work.impl.WorkManagerImpl) o2).getWorkTaskExecutor();
                        ((api.androidx.work.impl.WorkLauncherImpl) o1).$init(o0, o2);
                        ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mWorkLauncher = o1;
                        ((api.androidx.work.impl.Processor) o0).addExecutionListener(self);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.android.app.Service) self).getApplication();
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o2 = api.android.app.Application.class;
                    i1 = ((api.java.lang.Object) o2).$equals(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemjob.SystemJobService.TAG;
                    o2 = "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.";
                    ((api.androidx.work.Logger) o0).warning(o1, o2);
                case 5:
                    return;
                case 6:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = "WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().";
                    ((api.java.lang.IllegalStateException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Service) self).$parent$onDestroy();
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mWorkManagerImpl;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getProcessor();
                    ((api.androidx.work.impl.Processor) o0).removeExecutionListener(self);
                case 2:
                    return;
            }
        }
    }

    /** onExecuted(Landroidx/work/impl/model/WorkGenerationalId;Z)V */
    public static void onExecuted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemjob.SystemJobService.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = ((api.androidx.work.impl.model.WorkGenerationalId) arg1).getWorkSpecId();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = " executed on JobScheduler";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mJobParameters;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mJobParameters;
                        o1 = ((api.java.util.Map) o1).remove(arg1);
                        o1 = bridge.Runtime.cast(o1, api.android.app.job.JobParameters.class);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mStartStopTokens;
                    ((api.androidx.work.impl.StartStopTokens) o0).remove(arg1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.app.job.JobService) self).jobFinished(o1, arg2);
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

    /** onStartJob(Landroid/app/job/JobParameters;)Z */
    public static int onStartJob(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mWorkManagerImpl;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.background.systemjob.SystemJobService.TAG;
                    o4 = "WorkManager is not initialized; requesting retry.";
                    ((api.androidx.work.Logger) o0).debug(o3, o4);
                    ((api.android.app.job.JobService) self).jobFinished(arg1, i1);
                    return i2;
                case 2:
                    o0 = api.androidx.work.impl.background.systemjob.SystemJobService.workGenerationalIdFromJobParameters(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.background.systemjob.SystemJobService.TAG;
                    o1 = "WorkSpec id not found!";
                    ((api.androidx.work.Logger) arg1).error(o0, o1);
                    return i2;
                case 4:
                    o3 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mJobParameters;
                    bridge.Runtime.lock(o3);
                case 5:
                    try {
                        o4 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mJobParameters;
                        i4 = ((api.java.util.Map) o4).containsKey(o0);
                        if (i4 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg1 = api.androidx.work.Logger.get();
                        o1 = api.androidx.work.impl.background.systemjob.SystemJobService.TAG;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Job is already being executed by SystemJobService: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$2(o0);
                        o0 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.androidx.work.Logger) arg1).debug(o1, o0);
                        bridge.Runtime.unlock(o3);
                        return i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o2 = api.androidx.work.Logger.get();
                        o4 = api.androidx.work.impl.background.systemjob.SystemJobService.TAG;
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "onStartJob for ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append$2(o0);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.androidx.work.Logger) o2).debug(o4, o5);
                        o2 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mJobParameters;
                        ((api.java.util.Map) o2).put(o0, arg1);
                        bridge.Runtime.unlock(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    o2 = api.androidx.work.WorkerParameters$RuntimeExtras.$allocate();
                    ((api.androidx.work.WorkerParameters$RuntimeExtras) o2).$init();
                    o3 = api.androidx.work.impl.background.systemjob.SystemJobService$Api24Impl.getTriggeredContentUris(arg1);
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    o3 = api.androidx.work.impl.background.systemjob.SystemJobService$Api24Impl.getTriggeredContentUris(arg1);
                    o3 = api.java.util.Arrays.asList(o3);
                    ((api.androidx.work.WorkerParameters$RuntimeExtras) o2).triggeredContentUris = o3;
                case 11:
                    o3 = api.androidx.work.impl.background.systemjob.SystemJobService$Api24Impl.getTriggeredContentAuthorities(arg1);
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    o3 = api.androidx.work.impl.background.systemjob.SystemJobService$Api24Impl.getTriggeredContentAuthorities(arg1);
                    o3 = api.java.util.Arrays.asList(o3);
                    ((api.androidx.work.WorkerParameters$RuntimeExtras) o2).triggeredContentAuthorities = o3;
                case 13:
                    arg1 = api.androidx.work.impl.background.systemjob.SystemJobService$Api28Impl.getNetwork(arg1);
                    ((api.androidx.work.WorkerParameters$RuntimeExtras) o2).network = arg1;
                    arg1 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mWorkLauncher;
                    o3 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mStartStopTokens;
                    o0 = ((api.androidx.work.impl.StartStopTokens) o3).tokenFor(o0);
                    ((api.androidx.work.impl.WorkLauncher) arg1).startWork(o0, o2);
                    return i1;
                case 14:
                    try {
                        bridge.Runtime.unlock(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    throw (Throwable) arg1;
            }
        }
    }

    /** onStopJob(Landroid/app/job/JobParameters;)Z */
    public static int onStopJob(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mWorkManagerImpl;
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.background.systemjob.SystemJobService.TAG;
                    o2 = "WorkManager is not initialized; requesting retry.";
                    ((api.androidx.work.Logger) arg1).debug(o0, o2);
                    return i1;
                case 2:
                    o0 = api.androidx.work.impl.background.systemjob.SystemJobService.workGenerationalIdFromJobParameters(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.background.systemjob.SystemJobService.TAG;
                    o1 = "WorkSpec id not found!";
                    ((api.androidx.work.Logger) arg1).error(o0, o1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.background.systemjob.SystemJobService.TAG;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "onStopJob for ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o2).debug(o3, o4);
                    o2 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mJobParameters;
                    bridge.Runtime.lock(o2);
                case 5:
                    try {
                        o3 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mJobParameters;
                        ((api.java.util.Map) o3).remove(o0);
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    o2 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mStartStopTokens;
                    o2 = ((api.androidx.work.impl.StartStopTokens) o2).remove(o0);
                    if (o2 == null) { block = 11; continue; }
                case 7:
                    i3 = api.android.os.Build$VERSION.SDK_INT;
                    i4 = 31;
                    if (i3 < i4) { block = 9; continue; }
                case 8:
                    iA1 = api.androidx.work.impl.background.systemjob.SystemJobService$Api31Impl.getStopReason(arg1);
                    block = 10; continue;
                case 9:
                    iA1 = -512;
                case 10:
                    o3 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mWorkLauncher;
                    ((api.androidx.work.impl.WorkLauncher) o3).stopWorkWithReason(o2, iA1);
                case 11:
                    arg1 = ((api.androidx.work.impl.background.systemjob.SystemJobService) self).mWorkManagerImpl;
                    arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getProcessor();
                    o0 = ((api.androidx.work.impl.model.WorkGenerationalId) o0).getWorkSpecId();
                    iA1 = ((api.androidx.work.impl.Processor) arg1).isCancelled(o0);
                    iA1 = iA1 ^ i1;
                    return iA1;
                case 12:
                    arg1 = caughtError;
                case 13:
                    try {
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    throw (Throwable) arg1;
            }
        }
    }
}
