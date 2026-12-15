package lowered.androidx.core.app;

/** JobIntentService.java (androidx.core.app.JobIntentService) */
public abstract class JobIntentService {
    public static final boolean DEBUG = false;
    public static final String TAG = "JobIntentService";
    /** Ljava/util/HashMap; */
    public static Object sClassWorkEnqueuer;
    /** Ljava/lang/Object; */
    public static Object sLock;
    /** Ljava/util/ArrayList; */
    public Object mCompatQueue;
    /** Landroidx/core/app/JobIntentService$WorkEnqueuer; */
    public Object mCompatWorkEnqueuer;
    /** Landroidx/core/app/JobIntentService$CommandProcessor; */
    public Object mCurProcessor;
    public boolean mDestroyed;
    public boolean mInterruptIfStopped;
    /** Landroidx/core/app/JobIntentService$CompatJobEngine; */
    public Object mJobImpl;
    public boolean mStopped;

    /** onHandleWork(Landroid/content/Intent;)V */
    public abstract void onHandleWork(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.app.JobIntentService.sLock = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.androidx.core.app.JobIntentService.sClassWorkEnqueuer = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.app.Service) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.JobIntentService) self).mInterruptIfStopped = i0;
        ((api.androidx.core.app.JobIntentService) self).mStopped = i0;
        ((api.androidx.core.app.JobIntentService) self).mDestroyed = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.JobIntentService) self).mCompatQueue = o0;
        return;
    }

    /** enqueueWork(Landroid/content/Context;Landroid/content/ComponentName;ILandroid/content/Intent;)V */
    public static void enqueueWork(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 5; continue; }
                case 1:
                    o0 = api.androidx.core.app.JobIntentService.sLock;
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                case 2:
                    try {
                        arg1 = api.androidx.core.app.JobIntentService.getWorkEnqueuer(arg1, arg2, i1, arg3);
                        ((api.androidx.core.app.JobIntentService$WorkEnqueuer) arg1).ensureJobId(arg3);
                        ((api.androidx.core.app.JobIntentService$WorkEnqueuer) arg1).enqueueWork(arg4);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "work must not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** enqueueWork(Landroid/content/Context;Ljava/lang/Class;ILandroid/content/Intent;)V */
    public static void enqueueWork$2(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.android.content.ComponentName.$allocate();
        ((api.android.content.ComponentName) o0).$init$2(arg1, arg2);
        api.androidx.core.app.JobIntentService.enqueueWork(arg1, o0, arg3, arg4);
        return;
    }

    /** getWorkEnqueuer(Landroid/content/Context;Landroid/content/ComponentName;ZI)Landroidx/core/app/JobIntentService$WorkEnqueuer; */
    public static Object getWorkEnqueuer(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.JobIntentService.sClassWorkEnqueuer;
                    o1 = ((api.java.util.HashMap) o0).get(arg2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.JobIntentService$WorkEnqueuer.class);
                    if (o1 != null) { block = 4; continue; }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.core.app.JobIntentService$JobWorkEnqueuer.$allocate();
                    ((api.androidx.core.app.JobIntentService$JobWorkEnqueuer) o1).$init(arg1, arg2, arg4);
                    ((api.java.util.HashMap) o0).put(arg2, o1);
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Can\'t be here without a job id";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    return o1;
            }
        }
    }

    /** dequeueWork()Landroidx/core/app/JobIntentService$GenericWorkItem; */
    public static Object dequeueWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.JobIntentService) self).mJobImpl;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.JobIntentService$CompatJobEngine) o0).dequeueWork();
                    return o0;
                case 2:
                    o0 = ((api.androidx.core.app.JobIntentService) self).mCompatQueue;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.androidx.core.app.JobIntentService) self).mCompatQueue;
                        i1 = ((api.java.util.ArrayList) o1).size();
                        if (i1 <= 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.androidx.core.app.JobIntentService) self).mCompatQueue;
                        i2 = 0;
                        o2 = null;
                        o1 = ((api.java.util.ArrayList) o1).remove(i2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.core.app.JobIntentService$GenericWorkItem.class);
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        i0 = 0;
                        o0 = null;
                        return o0;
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
                    throw (Throwable) o1;
            }
        }
    }

    /** doStopCurrentWork()Z */
    public static int doStopCurrentWork(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.JobIntentService) self).mCurProcessor;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.core.app.JobIntentService) self).mInterruptIfStopped;
                    ((api.android.os.AsyncTask) o0).cancel(i1);
                case 2:
                    i0 = 1;
                    ((api.androidx.core.app.JobIntentService) self).mStopped = i0;
                    i0 = ((api.androidx.core.app.JobIntentService) self).onStopCurrentWork();
                    return i0;
            }
        }
    }

    /** ensureProcessorRunningLocked(Z)V */
    public static void ensureProcessorRunningLocked(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.JobIntentService) self).mCurProcessor;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.androidx.core.app.JobIntentService$CommandProcessor.$allocate();
                    ((api.androidx.core.app.JobIntentService$CommandProcessor) o0).$init(self);
                    ((api.androidx.core.app.JobIntentService) self).mCurProcessor = o0;
                    o0 = ((api.androidx.core.app.JobIntentService) self).mCompatWorkEnqueuer;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.core.app.JobIntentService$WorkEnqueuer) o0).serviceProcessingStarted();
                case 4:
                    oA1 = ((api.androidx.core.app.JobIntentService) self).mCurProcessor;
                    o0 = api.android.os.AsyncTask.THREAD_POOL_EXECUTOR;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Void[i1];
                    ((api.android.os.AsyncTask) oA1).executeOnExecutor(o0, o1);
                case 5:
                    return;
            }
        }
    }

    /** isStopped()Z */
    public static int isStopped(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.JobIntentService) self).mStopped;
        return i0;
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.core.app.JobIntentService) self).mJobImpl;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.core.app.JobIntentService$CompatJobEngine) arg1).compatGetBinder();
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.app.Service) self).$parent$onCreate();
        o0 = api.androidx.core.app.JobIntentService$JobServiceEngineImpl.$allocate();
        ((api.androidx.core.app.JobIntentService$JobServiceEngineImpl) o0).$init(self);
        ((api.androidx.core.app.JobIntentService) self).mJobImpl = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.JobIntentService) self).mCompatWorkEnqueuer = o0;
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Service) self).$parent$onDestroy();
                    o0 = ((api.androidx.core.app.JobIntentService) self).mCompatQueue;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                case 2:
                    try {
                        ((api.androidx.core.app.JobIntentService) self).mDestroyed = i1;
                        o1 = ((api.androidx.core.app.JobIntentService) self).mCompatWorkEnqueuer;
                        ((api.androidx.core.app.JobIntentService$WorkEnqueuer) o1).serviceProcessingFinished();
                        bridge.Runtime.unlock(o0);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    throw (Throwable) o1;
                case 5:
                    return;
            }
        }
    }

    /** onStartCommand(Landroid/content/Intent;II)I */
    public static int onStartCommand(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.androidx.core.app.JobIntentService) self).mCompatQueue;
                    if (oA2 == null) { block = 8; continue; }
                case 1:
                    oA2 = ((api.androidx.core.app.JobIntentService) self).mCompatWorkEnqueuer;
                    ((api.androidx.core.app.JobIntentService$WorkEnqueuer) oA2).serviceStartReceived();
                    oA2 = ((api.androidx.core.app.JobIntentService) self).mCompatQueue;
                    bridge.Runtime.lock(oA2);
                case 2:
                    try {
                        o0 = ((api.androidx.core.app.JobIntentService) self).mCompatQueue;
                        o1 = api.androidx.core.app.JobIntentService$CompatWorkItem.$allocate();
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = api.android.content.Intent.$allocate();
                        ((api.android.content.Intent) arg1).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.androidx.core.app.JobIntentService$CompatWorkItem) o1).$init(self, arg1, arg3);
                        ((api.java.util.ArrayList) o0).add(o1);
                        iA1 = 1;
                        ((api.androidx.core.app.JobIntentService) self).ensureProcessorRunningLocked(iA1);
                        bridge.Runtime.unlock(oA2);
                        iA1 = 3;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    iA1 = 2;
                    return iA1;
            }
        }
    }

    /** onStopCurrentWork()Z */
    public static int onStopCurrentWork(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** processorFinished()V */
    public static void processorFinished(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.JobIntentService) self).mCompatQueue;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 2:
                    try {
                        ((api.androidx.core.app.JobIntentService) self).mCurProcessor = o1;
                        o1 = ((api.androidx.core.app.JobIntentService) self).mCompatQueue;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.java.util.ArrayList) o1).size();
                        if (i1 <= 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.androidx.core.app.JobIntentService) self).ensureProcessorRunningLocked(i1);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i1 = ((api.androidx.core.app.JobIntentService) self).mDestroyed;
                        if (i1 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.androidx.core.app.JobIntentService) self).mCompatWorkEnqueuer;
                        ((api.androidx.core.app.JobIntentService$WorkEnqueuer) o1).serviceProcessingFinished();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    throw (Throwable) o1;
                case 11:
                    return;
            }
        }
    }

    /** setInterruptIfStopped(Z)V */
    public static void setInterruptIfStopped(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.JobIntentService) self).mInterruptIfStopped = arg1;
        return;
    }
}
