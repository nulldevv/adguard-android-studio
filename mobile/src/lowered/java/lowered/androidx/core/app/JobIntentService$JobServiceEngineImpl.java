package lowered.androidx.core.app;

/** JobIntentService.java (androidx.core.app.JobIntentService$JobServiceEngineImpl) */
public final class JobIntentService$JobServiceEngineImpl {
    public static final boolean DEBUG = false;
    public static final String TAG = "JobServiceEngineImpl";
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Landroid/app/job/JobParameters; */
    public Object mParams;
    /** Landroidx/core/app/JobIntentService; */
    public Object mService;

    /** <init>(Landroidx/core/app/JobIntentService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.app.job.JobServiceEngine) self).$init(arg1);
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) self).mLock = o0;
        ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) self).mService = arg1;
        return;
    }

    /** compatGetBinder()Landroid/os/IBinder; */
    public static Object compatGetBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.app.job.JobServiceEngine) self).getBinder();
        return o0;
    }

    /** dequeueWork()Landroidx/core/app/JobIntentService$GenericWorkItem; */
    public static Object dequeueWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) self).mParams;
                        i2 = 0;
                        o2 = null;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o2;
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
                        o1 = ((api.android.app.job.JobParameters) o1).dequeueWork();
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.android.app.job.JobWorkItem) o1).getIntent();
                    o2 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) self).mService;
                    o2 = ((api.android.content.Context) o2).getClassLoader();
                    ((api.android.content.Intent) o0).setExtrasClassLoader(o2);
                    o0 = api.androidx.core.app.JobIntentService$JobServiceEngineImpl$WrapperWorkItem.$allocate();
                    ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl$WrapperWorkItem) o0).$init(self, o1);
                    return o0;
                case 7:
                    return o2;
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

    /** onStartJob(Landroid/app/job/JobParameters;)Z */
    public static int onStartJob(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) self).mParams = arg1;
        arg1 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) self).mService;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.JobIntentService) arg1).ensureProcessorRunningLocked(i0);
        iA1 = 1;
        return iA1;
    }

    /** onStopJob(Landroid/app/job/JobParameters;)Z */
    public static int onStopJob(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) self).mService;
                    iA1 = ((api.androidx.core.app.JobIntentService) arg1).doStopCurrentWork();
                    o0 = ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) self).mLock;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) self).mParams = o1;
                        bridge.Runtime.unlock(o0);
                        return iA1;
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
}
