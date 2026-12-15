package lowered.androidx.work.impl;

/** Processor.java (androidx.work.impl.Processor) */
public final class Processor {
    public static final String FOREGROUND_WAKELOCK_TAG = "ProcessorForegroundLck";
    public static String TAG;
    /** Landroid/content/Context; */
    public Object mAppContext;
    /** Ljava/util/Set; */
    public Object mCancelledIds;
    /** Landroidx/work/Configuration; */
    public Object mConfiguration;
    /** Ljava/util/Map; */
    public Object mEnqueuedWorkMap;
    /** Landroid/os/PowerManager$WakeLock; */
    public Object mForegroundLock;
    /** Ljava/util/Map; */
    public Object mForegroundWorkMap;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Ljava/util/List; */
    public Object mOuterListeners;
    /** Landroidx/work/impl/WorkDatabase; */
    public Object mWorkDatabase;
    /** Ljava/util/Map; */
    public Object mWorkRuns;
    /** Landroidx/work/impl/utils/taskexecutor/TaskExecutor; */
    public Object mWorkTaskExecutor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "Processor";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.Processor.TAG = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.Processor) self).mAppContext = arg1;
        ((api.androidx.work.impl.Processor) self).mConfiguration = arg2;
        ((api.androidx.work.impl.Processor) self).mWorkTaskExecutor = arg3;
        ((api.androidx.work.impl.Processor) self).mWorkDatabase = arg4;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.work.impl.Processor) self).mEnqueuedWorkMap = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.work.impl.Processor) self).mForegroundWorkMap = arg1;
        arg1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) arg1).$init();
        ((api.androidx.work.impl.Processor) self).mCancelledIds = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.work.impl.Processor) self).mOuterListeners = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.work.impl.Processor) self).mForegroundLock = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.androidx.work.impl.Processor) self).mLock = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.work.impl.Processor) self).mWorkRuns = arg1;
        return;
    }

    /** a(Landroidx/work/impl/Processor;Ljava/util/ArrayList;Ljava/lang/String;)Landroidx/work/impl/model/WorkSpec; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.work.impl.Processor) arg1).lambda$startWork$0(arg2, arg3);
        return arg1;
    }

    /** b(Landroidx/work/impl/Processor;Landroidx/work/impl/model/WorkGenerationalId;Z)V */
    public static void b(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.work.impl.Processor) arg1).lambda$runOnExecuted$2(arg2, arg3);
        return;
    }

    /** c(Landroidx/work/impl/Processor;LW4/a;Landroidx/work/impl/WorkerWrapper;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.work.impl.Processor) arg1).lambda$startWork$1(arg2, arg3);
        return;
    }

    /** cleanUpWorkerUnsafe(Ljava/lang/String;)Landroidx/work/impl/WorkerWrapper; */
    public static Object cleanUpWorkerUnsafe(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mForegroundWorkMap;
                    o0 = ((api.java.util.Map) o0).remove(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.impl.WorkerWrapper.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.work.impl.Processor) self).mEnqueuedWorkMap;
                    o0 = ((api.java.util.Map) o0).remove(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.impl.WorkerWrapper.class);
                case 5:
                    o2 = ((api.androidx.work.impl.Processor) self).mWorkRuns;
                    ((api.java.util.Map) o2).remove(arg1);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.work.impl.Processor) self).stopForegroundService();
                case 7:
                    return o0;
            }
        }
    }

    /** getWorkerWrapperUnsafe(Ljava/lang/String;)Landroidx/work/impl/WorkerWrapper; */
    public static Object getWorkerWrapperUnsafe(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mForegroundWorkMap;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.impl.WorkerWrapper.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.Processor) self).mEnqueuedWorkMap;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.impl.WorkerWrapper.class);
                case 2:
                    return o0;
            }
        }
    }

    /** interrupt(Ljava/lang/String;Landroidx/work/impl/WorkerWrapper;I)Z */
    public static int interrupt(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.work.impl.WorkerWrapper) arg2).interrupt(arg3);
                    arg2 = api.androidx.work.Logger.get();
                    oA2 = api.androidx.work.impl.Processor.TAG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "WorkerWrapper interrupted for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.work.Logger) arg2).debug(oA2, arg1);
                    iA0 = 1;
                    return iA0;
                case 2:
                    arg2 = api.androidx.work.Logger.get();
                    oA2 = api.androidx.work.impl.Processor.TAG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "WorkerWrapper could not be found for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.work.Logger) arg2).debug(oA2, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** lambda$runOnExecuted$2(Landroidx/work/impl/model/WorkGenerationalId;Z)V */
    public static void lambda$runOnExecuted$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.Processor) self).mOuterListeners;
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.androidx.work.impl.ExecutionListener.class);
                        ((api.androidx.work.impl.ExecutionListener) o2).onExecuted(arg1, arg2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** lambda$startWork$0(Ljava/util/ArrayList;Ljava/lang/String;)Landroidx/work/impl/model/WorkSpec; */
    public static Object lambda$startWork$0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.Processor) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).workTagDao();
        o0 = ((api.androidx.work.impl.model.WorkTagDao) o0).getTagsForWorkSpecId(arg2);
        ((api.java.util.ArrayList) arg1).addAll(o0);
        arg1 = ((api.androidx.work.impl.Processor) self).mWorkDatabase;
        arg1 = ((api.androidx.work.impl.WorkDatabase) arg1).workSpecDao();
        arg1 = ((api.androidx.work.impl.model.WorkSpecDao) arg1).getWorkSpec(arg2);
        return arg1;
    }

    /** lambda$startWork$1(LW4/a;Landroidx/work/impl/WorkerWrapper;)V */
    public static void lambda$startWork$1(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.util.concurrent.Future) arg1).get();
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 1;
                case 3:
                    ((api.androidx.work.impl.Processor) self).onExecuted(arg2, iA1);
                    return;
            }
        }
    }

    /** onExecuted(Landroidx/work/impl/WorkerWrapper;Z)V */
    public static void onExecuted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.WorkerWrapper) arg1).getWorkGenerationalId();
                        o2 = ((api.androidx.work.impl.model.WorkGenerationalId) o1).getWorkSpecId();
                        o3 = ((api.androidx.work.impl.Processor) self).getWorkerWrapperUnsafe(o2);
                        if (o3 != arg1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.work.impl.Processor) self).cleanUpWorkerUnsafe(o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = api.androidx.work.Logger.get();
                        o3 = api.androidx.work.impl.Processor.TAG;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = ((api.java.lang.Object) self).$getClass();
                        o5 = ((api.java.lang.Class) o5).getSimpleName();
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        o5 = " ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = " executed; reschedule = ";
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        ((api.java.lang.StringBuilder) o4).append$3(arg2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.androidx.work.Logger) arg1).debug(o3, o2);
                        arg1 = ((api.androidx.work.impl.Processor) self).mOuterListeners;
                        arg1 = ((api.java.util.List) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i2 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.java.util.Iterator) arg1).next();
                        o2 = bridge.Runtime.cast(o2, api.androidx.work.impl.ExecutionListener.class);
                        ((api.androidx.work.impl.ExecutionListener) o2).onExecuted(o1, arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** runOnExecuted(Landroidx/work/impl/model/WorkGenerationalId;Z)V */
    public static void runOnExecuted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.Processor) self).mWorkTaskExecutor;
        o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getMainThreadExecutor();
        o1 = api.androidx.work.impl.a.$allocate();
        ((api.androidx.work.impl.a) o1).$init(self, arg1, arg2);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        return;
    }

    /** stopForegroundService()V */
    public static void stopForegroundService(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.Processor) self).mForegroundWorkMap;
                        i1 = ((api.java.util.Map) o1).isEmpty();
                        i1 = i1 ^ 1;
                        if (i1 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.work.impl.Processor) self).mAppContext;
                        o1 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.createStopForegroundIntent(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.androidx.work.impl.Processor) self).mAppContext;
                        ((api.android.content.Context) o2).startService(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    o1 = caughtError;
                case 6:
                    try {
                        o2 = api.androidx.work.Logger.get();
                        o3 = api.androidx.work.impl.Processor.TAG;
                        o4 = "Unable to stop foreground service";
                        ((api.androidx.work.Logger) o2).error(o3, o4, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.androidx.work.impl.Processor) self).mForegroundLock;
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        ((api.android.os.PowerManager$WakeLock) o1).release();
                        i1 = 0;
                        o1 = null;
                        ((api.androidx.work.impl.Processor) self).mForegroundLock = o1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    throw (Throwable) o1;
            }
        }
    }

    /** addExecutionListener(Landroidx/work/impl/ExecutionListener;)V */
    public static void addExecutionListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.Processor) self).mOuterListeners;
                        ((api.java.util.List) o1).add(arg1);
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

    /** getRunningWorkSpec(Ljava/lang/String;)Landroidx/work/impl/model/WorkSpec; */
    public static Object getRunningWorkSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = ((api.androidx.work.impl.Processor) self).getWorkerWrapperUnsafe(arg1);
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.androidx.work.impl.WorkerWrapper) arg1).getWorkSpec();
                        bridge.Runtime.unlock(o0);
                        return arg1;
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
                        iA1 = 0;
                        arg1 = null;
                        return arg1;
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

    /** hasWork()Z */
    public static int hasWork(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.Processor) self).mEnqueuedWorkMap;
                        i1 = ((api.java.util.Map) o1).isEmpty();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.work.impl.Processor) self).mForegroundWorkMap;
                        i1 = ((api.java.util.Map) o1).isEmpty();
                        if (i1 != 0) { block = 4; continue; }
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
                        i1 = 0;
                        o1 = null;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i1 = 1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) o1;
            }
        }
    }

    /** isCancelled(Ljava/lang/String;)Z */
    public static int isCancelled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.Processor) self).mCancelledIds;
                        iA1 = ((api.java.util.Set) o1).contains(arg1);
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

    /** isEnqueued(Ljava/lang/String;)Z */
    public static int isEnqueued(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = ((api.androidx.work.impl.Processor) self).getWorkerWrapperUnsafe(arg1);
                        if (arg1 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        iA1 = 1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        iA1 = 0;
                        arg1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** removeExecutionListener(Landroidx/work/impl/ExecutionListener;)V */
    public static void removeExecutionListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.Processor) self).mOuterListeners;
                        ((api.java.util.List) o1).remove(arg1);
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

    /** startForeground(Ljava/lang/String;Landroidx/work/ForegroundInfo;)V */
    public static void startForeground(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.Processor.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Moving WorkSpec (";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        o4 = ") to the foreground";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).info(o2, o3);
                        o1 = ((api.androidx.work.impl.Processor) self).mEnqueuedWorkMap;
                        o1 = ((api.java.util.Map) o1).remove(arg1);
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.WorkerWrapper.class);
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.androidx.work.impl.Processor) self).mForegroundLock;
                        if (o2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.androidx.work.impl.Processor) self).mAppContext;
                        o3 = "ProcessorForegroundLck";
                        o2 = api.androidx.work.impl.utils.WakeLocks.newWakeLock(o2, o3);
                        ((api.androidx.work.impl.Processor) self).mForegroundLock = o2;
                        ((api.android.os.PowerManager$WakeLock) o2).acquire();
                        block = 5; continue;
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
                        o2 = ((api.androidx.work.impl.Processor) self).mForegroundWorkMap;
                        ((api.java.util.Map) o2).put(arg1, o1);
                        arg1 = ((api.androidx.work.impl.Processor) self).mAppContext;
                        o1 = ((api.androidx.work.impl.WorkerWrapper) o1).getWorkGenerationalId();
                        arg1 = api.androidx.work.impl.foreground.SystemForegroundDispatcher.createStartForegroundIntent(arg1, o1, arg2);
                        arg2 = ((api.androidx.work.impl.Processor) self).mAppContext;
                        api.androidx.core.content.ContextCompat.startForegroundService(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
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

    /** startWork(Landroidx/work/impl/StartStopToken;)Z */
    public static int startWork(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.androidx.work.impl.Processor) self).startWork(arg1, o0);
        return iA1;
    }

    /** startWork(Landroidx/work/impl/StartStopToken;Landroidx/work/WorkerParameters$RuntimeExtras;)Z */
    public static int startWork$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.StartStopToken) arg1).getId();
                    o1 = ((api.androidx.work.impl.model.WorkGenerationalId) o0).getWorkSpecId();
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init();
                    o2 = ((api.androidx.work.impl.Processor) self).mWorkDatabase;
                    o3 = api.androidx.work.impl.b.$allocate();
                    ((api.androidx.work.impl.b) o3).$init(self, o9, o1);
                    o2 = ((api.androidx.room.RoomDatabase) o2).runInTransaction(o3);
                    o8 = o2;
                    o8 = bridge.Runtime.cast(o8, api.androidx.work.impl.model.WorkSpec.class);
                    i2 = 0;
                    o2 = null;
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.work.Logger.get();
                    arg2 = api.androidx.work.impl.Processor.TAG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Didn\'t find WorkSpec for id ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.work.Logger) arg1).warning(arg2, o1);
                    ((api.androidx.work.impl.Processor) self).runOnExecuted(o0, i2);
                    return i2;
                case 2:
                    o10 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o10);
                case 3:
                    try {
                        i3 = ((api.androidx.work.impl.Processor) self).isEnqueued(o1);
                        if (i3 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg2 = ((api.androidx.work.impl.Processor) self).mWorkRuns;
                        arg2 = ((api.java.util.Map) arg2).get(o1);
                        arg2 = bridge.Runtime.cast(arg2, api.java.util.Set.class);
                        o1 = ((api.java.util.Set) arg2).iterator();
                        o1 = ((api.java.util.Iterator) o1).next();
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.StartStopToken.class);
                        o1 = ((api.androidx.work.impl.StartStopToken) o1).getId();
                        i1 = ((api.androidx.work.impl.model.WorkGenerationalId) o1).getGeneration();
                        i3 = ((api.androidx.work.impl.model.WorkGenerationalId) o0).getGeneration();
                        if (i1 != i3) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.Set) arg2).add(arg1);
                        arg1 = api.androidx.work.Logger.get();
                        arg2 = api.androidx.work.impl.Processor.TAG;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o3 = "Work ";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        ((api.java.lang.StringBuilder) o1).append$2(o0);
                        o0 = " is already enqueued for processing";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.androidx.work.Logger) arg1).debug(arg2, o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        ((api.androidx.work.impl.Processor) self).runOnExecuted(o0, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o10);
                        return i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i3 = ((api.androidx.work.impl.model.WorkSpec) o8).getGeneration();
                        i4 = ((api.androidx.work.impl.model.WorkGenerationalId) o0).getGeneration();
                        if (i3 == i4) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        ((api.androidx.work.impl.Processor) self).runOnExecuted(o0, i2);
                        bridge.Runtime.unlock(o10);
                        return i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o11 = api.androidx.work.impl.WorkerWrapper$Builder.$allocate();
                        o3 = ((api.androidx.work.impl.Processor) self).mAppContext;
                        o4 = ((api.androidx.work.impl.Processor) self).mConfiguration;
                        o5 = ((api.androidx.work.impl.Processor) self).mWorkTaskExecutor;
                        o7 = ((api.androidx.work.impl.Processor) self).mWorkDatabase;
                        o2 = o11;
                        o6 = self;
                        ((api.androidx.work.impl.WorkerWrapper$Builder) o2).$init(o3, o4, o5, o6, o7, o8, o9);
                        arg2 = ((api.androidx.work.impl.WorkerWrapper$Builder) o11).withRuntimeExtras(arg2);
                        arg2 = ((api.androidx.work.impl.WorkerWrapper$Builder) arg2).build();
                        o2 = ((api.androidx.work.impl.WorkerWrapper) arg2).getFuture();
                        o3 = api.androidx.work.impl.c.$allocate();
                        ((api.androidx.work.impl.c) o3).$init(self, o2, arg2);
                        o4 = ((api.androidx.work.impl.Processor) self).mWorkTaskExecutor;
                        o4 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o4).getMainThreadExecutor();
                        ((api.W4.ListenableFuture) o2).addListener(o3, o4);
                        o2 = ((api.androidx.work.impl.Processor) self).mEnqueuedWorkMap;
                        ((api.java.util.Map) o2).put(o1, arg2);
                        o2 = api.java.util.HashSet.$allocate();
                        ((api.java.util.HashSet) o2).$init();
                        ((api.java.util.HashSet) o2).add(arg1);
                        arg1 = ((api.androidx.work.impl.Processor) self).mWorkRuns;
                        ((api.java.util.Map) arg1).put(o1, o2);
                        bridge.Runtime.unlock(o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    arg1 = ((api.androidx.work.impl.Processor) self).mWorkTaskExecutor;
                    arg1 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) arg1).getSerialTaskExecutor();
                    ((api.java.util.concurrent.Executor) arg1).execute(arg2);
                    arg1 = api.androidx.work.Logger.get();
                    arg2 = api.androidx.work.impl.Processor.TAG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.java.lang.Object) self).$getClass();
                    o2 = ((api.java.lang.Class) o2).getSimpleName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ": processing ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.work.Logger) arg1).debug(arg2, o0);
                    iA1 = 1;
                    return iA1;
                case 13:
                    try {
                        bridge.Runtime.unlock(o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    throw (Throwable) arg1;
            }
        }
    }

    /** stopAndCancelWork(Ljava/lang/String;I)Z */
    public static int stopAndCancelWork(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.Processor.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Processor cancelling ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        o1 = ((api.androidx.work.impl.Processor) self).mCancelledIds;
                        ((api.java.util.Set) o1).add(arg1);
                        o1 = ((api.androidx.work.impl.Processor) self).cleanUpWorkerUnsafe(arg1);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = api.androidx.work.impl.Processor.interrupt(arg1, o1, arg2);
                    return iA1;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    throw (Throwable) arg1;
            }
        }
    }

    /** stopForegroundWork(Landroidx/work/impl/StartStopToken;I)Z */
    public static int stopForegroundWork(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.work.impl.StartStopToken) arg1).getId();
                    arg1 = ((api.androidx.work.impl.model.WorkGenerationalId) arg1).getWorkSpecId();
                    o0 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.Processor) self).cleanUpWorkerUnsafe(arg1);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = api.androidx.work.impl.Processor.interrupt(arg1, o1, arg2);
                    return iA1;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    throw (Throwable) arg1;
            }
        }
    }

    /** stopWork(Landroidx/work/impl/StartStopToken;I)Z */
    public static int stopWork(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.StartStopToken) arg1).getId();
                    o0 = ((api.androidx.work.impl.model.WorkGenerationalId) o0).getWorkSpecId();
                    o1 = ((api.androidx.work.impl.Processor) self).mLock;
                    bridge.Runtime.lock(o1);
                case 1:
                    try {
                        o2 = ((api.androidx.work.impl.Processor) self).mForegroundWorkMap;
                        o2 = ((api.java.util.Map) o2).get(o0);
                        i3 = 0;
                        o3 = null;
                        if (o2 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = api.androidx.work.Logger.get();
                        oA2 = api.androidx.work.impl.Processor.TAG;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o4 = "Ignored stopWork. WorkerWrapper ";
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o0 = " is in foreground";
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.androidx.work.Logger) arg1).debug(oA2, o0);
                        bridge.Runtime.unlock(o1);
                        return i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.androidx.work.impl.Processor) self).mWorkRuns;
                        o2 = ((api.java.util.Map) o2).get(o0);
                        o2 = bridge.Runtime.cast(o2, api.java.util.Set.class);
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        iA1 = ((api.java.util.Set) o2).contains(arg1);
                        if (iA1 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.androidx.work.impl.Processor) self).cleanUpWorkerUnsafe(o0);
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    iA1 = api.androidx.work.impl.Processor.interrupt(o0, arg1, arg2);
                    return iA1;
                case 9:
                    try {
                        bridge.Runtime.unlock(o1);
                        return i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }
}
