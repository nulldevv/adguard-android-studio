package lowered.androidx.loader.content;

/** ModernAsyncTask.java (androidx.loader.content.ModernAsyncTask) */
public abstract class ModernAsyncTask {
    public static final int CORE_POOL_SIZE = 5;
    public static final int KEEP_ALIVE = 1;
    public static final String LOG_TAG = "AsyncTask";
    public static final int MAXIMUM_POOL_SIZE = 128;
    public static final int MESSAGE_POST_PROGRESS = 2;
    public static final int MESSAGE_POST_RESULT = 1;
    /** Ljava/util/concurrent/Executor; */
    public static Object THREAD_POOL_EXECUTOR;
    /** Ljava/util/concurrent/Executor; */
    public static volatile Object sDefaultExecutor;
    /** Landroidx/loader/content/ModernAsyncTask$InternalHandler; */
    public static Object sHandler;
    /** Ljava/util/concurrent/BlockingQueue; */
    public static Object sPoolWorkQueue;
    /** Ljava/util/concurrent/ThreadFactory; */
    public static Object sThreadFactory;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object mCancelled;
    /** Ljava/util/concurrent/FutureTask; */
    public Object mFuture;
    /** Landroidx/loader/content/ModernAsyncTask$Status; */
    public volatile Object mStatus;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object mTaskInvoked;
    /** Landroidx/loader/content/ModernAsyncTask$WorkerRunnable; */
    public Object mWorker;

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object doInBackground(Object[] arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l3 = 0L;
        o7 = api.androidx.loader.content.ModernAsyncTask$1.$allocate();
        ((api.androidx.loader.content.ModernAsyncTask$1) o7).$init();
        api.androidx.loader.content.ModernAsyncTask.sThreadFactory = o7;
        o6 = api.java.util.concurrent.LinkedBlockingQueue.$allocate();
        i0 = 10;
        ((api.java.util.concurrent.LinkedBlockingQueue) o6).$init(i0);
        api.androidx.loader.content.ModernAsyncTask.sPoolWorkQueue = o6;
        o8 = api.java.util.concurrent.ThreadPoolExecutor.$allocate();
        l3 = 1L;
        o5 = api.java.util.concurrent.TimeUnit.SECONDS;
        i1 = 5;
        i2 = 128;
        o0 = o8;
        ((api.java.util.concurrent.ThreadPoolExecutor) o0).$init(i1, i2, l3, o5, o6, o7);
        api.androidx.loader.content.ModernAsyncTask.THREAD_POOL_EXECUTOR = o8;
        api.androidx.loader.content.ModernAsyncTask.sDefaultExecutor = o8;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.loader.content.ModernAsyncTask$Status.PENDING;
        ((api.androidx.loader.content.ModernAsyncTask) self).mStatus = o0;
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init();
        ((api.androidx.loader.content.ModernAsyncTask) self).mCancelled = o0;
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init();
        ((api.androidx.loader.content.ModernAsyncTask) self).mTaskInvoked = o0;
        o0 = api.androidx.loader.content.ModernAsyncTask$2.$allocate();
        ((api.androidx.loader.content.ModernAsyncTask$2) o0).$init(self);
        ((api.androidx.loader.content.ModernAsyncTask) self).mWorker = o0;
        o1 = api.androidx.loader.content.ModernAsyncTask$3.$allocate();
        ((api.androidx.loader.content.ModernAsyncTask$3) o1).$init(self, o0);
        ((api.androidx.loader.content.ModernAsyncTask) self).mFuture = o1;
        return;
    }

    /** execute(Ljava/lang/Runnable;)V */
    public static void execute(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.loader.content.ModernAsyncTask.sDefaultExecutor;
        ((api.java.util.concurrent.Executor) o0).execute(arg1);
        return;
    }

    /** getHandler()Landroid/os/Handler; */
    public static Object getHandler() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.loader.content.ModernAsyncTask.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.loader.content.ModernAsyncTask.sHandler;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.loader.content.ModernAsyncTask$InternalHandler.$allocate();
                        ((api.androidx.loader.content.ModernAsyncTask$InternalHandler) o1).$init();
                        api.androidx.loader.content.ModernAsyncTask.sHandler = o1;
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
                        o1 = api.androidx.loader.content.ModernAsyncTask.sHandler;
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

    /** setDefaultExecutor(Ljava/util/concurrent/Executor;)V */
    public static void setDefaultExecutor(Object arg1) throws Throwable {
        api.androidx.loader.content.ModernAsyncTask.sDefaultExecutor = arg1;
        return;
    }

    /** cancel(Z)Z */
    public static int cancel(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.loader.content.ModernAsyncTask) self).mCancelled;
        i1 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
        o0 = ((api.androidx.loader.content.ModernAsyncTask) self).mFuture;
        arg1 = ((api.java.util.concurrent.FutureTask) o0).cancel(arg1);
        return arg1;
    }

    /** execute([Ljava/lang/Object;)Landroidx/loader/content/ModernAsyncTask; */
    public static Object execute$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.loader.content.ModernAsyncTask.sDefaultExecutor;
        arg1 = ((api.androidx.loader.content.ModernAsyncTask) self).executeOnExecutor(o0, arg1);
        return arg1;
    }

    /** executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroidx/loader/content/ModernAsyncTask; */
    public static Object executeOnExecutor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.content.ModernAsyncTask) self).mStatus;
                    o1 = api.androidx.loader.content.ModernAsyncTask$Status.PENDING;
                    if (o0 == o1) { block = 6; continue; }
                case 1:
                    arg1 = api.androidx.loader.content.ModernAsyncTask$4.$SwitchMap$androidx$loader$content$ModernAsyncTask$Status;
                    arg2 = ((api.androidx.loader.content.ModernAsyncTask) self).mStatus;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) arg1)[iA2];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 5; continue; }
                case 2:
                    iA2 = 2;
                    if (iA1 == iA2) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "We should never reach this state";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Cannot execute task: the task has already been executed (a task can be executed only once)";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Cannot execute task: the task is already running.";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    o0 = api.androidx.loader.content.ModernAsyncTask$Status.RUNNING;
                    ((api.androidx.loader.content.ModernAsyncTask) self).mStatus = o0;
                    ((api.androidx.loader.content.ModernAsyncTask) self).onPreExecute();
                    o0 = ((api.androidx.loader.content.ModernAsyncTask) self).mWorker;
                    ((api.androidx.loader.content.ModernAsyncTask$WorkerRunnable) o0).mParams = arg2;
                    arg2 = ((api.androidx.loader.content.ModernAsyncTask) self).mFuture;
                    ((api.java.util.concurrent.Executor) arg1).execute(arg2);
                    return self;
            }
        }
    }

    /** finish(Ljava/lang/Object;)V */
    public static void finish(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.loader.content.ModernAsyncTask) self).isCancelled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.loader.content.ModernAsyncTask) self).onCancelled(arg1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.loader.content.ModernAsyncTask) self).onPostExecute(arg1);
                case 3:
                    arg1 = api.androidx.loader.content.ModernAsyncTask$Status.FINISHED;
                    ((api.androidx.loader.content.ModernAsyncTask) self).mStatus = arg1;
                    return;
            }
        }
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.content.ModernAsyncTask) self).mFuture;
        o0 = ((api.java.util.concurrent.FutureTask) o0).get();
        return o0;
    }

    /** get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object; */
    public static Object get$2(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.loader.content.ModernAsyncTask) self).mFuture;
        oA1 = ((api.java.util.concurrent.FutureTask) o0).get(arg1, arg2);
        return oA1;
    }

    /** getStatus()Landroidx/loader/content/ModernAsyncTask$Status; */
    public static Object getStatus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.content.ModernAsyncTask) self).mStatus;
        return o0;
    }

    /** isCancelled()Z */
    public static int isCancelled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.loader.content.ModernAsyncTask) self).mCancelled;
        i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
        return i0;
    }

    /** onCancelled()V */
    public static void onCancelled(Object self) throws Throwable {
        return;
    }

    /** onCancelled(Ljava/lang/Object;)V */
    public static void onCancelled$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.loader.content.ModernAsyncTask) self).onCancelled();
        return;
    }

    /** onPostExecute(Ljava/lang/Object;)V */
    public static void onPostExecute(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onPreExecute()V */
    public static void onPreExecute(Object self) throws Throwable {
        return;
    }

    /** onProgressUpdate([Ljava/lang/Object;)V */
    public static void onProgressUpdate(Object self, Object arg1) throws Throwable {
        return;
    }

    /** postResult(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object postResult(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.androidx.loader.content.ModernAsyncTask.getHandler();
        o1 = api.androidx.loader.content.ModernAsyncTask$AsyncTaskResult.$allocate();
        o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        ((api.androidx.loader.content.ModernAsyncTask$AsyncTaskResult) o1).$init(self, o2);
        i2 = 1;
        o0 = ((api.android.os.Handler) o0).obtainMessage(i2, o1);
        ((api.android.os.Message) o0).sendToTarget();
        return arg1;
    }

    /** postResultIfNotInvoked(Ljava/lang/Object;)V */
    public static void postResultIfNotInvoked(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.content.ModernAsyncTask) self).mTaskInvoked;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.loader.content.ModernAsyncTask) self).postResult(arg1);
                case 2:
                    return;
            }
        }
    }

    /** publishProgress([Ljava/lang/Object;)V */
    public static void publishProgress(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.loader.content.ModernAsyncTask) self).isCancelled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.loader.content.ModernAsyncTask.getHandler();
                    o1 = api.androidx.loader.content.ModernAsyncTask$AsyncTaskResult.$allocate();
                    ((api.androidx.loader.content.ModernAsyncTask$AsyncTaskResult) o1).$init(self, arg1);
                    iA1 = 2;
                    arg1 = ((api.android.os.Handler) o0).obtainMessage(iA1, o1);
                    ((api.android.os.Message) arg1).sendToTarget();
                case 2:
                    return;
            }
        }
    }
}
