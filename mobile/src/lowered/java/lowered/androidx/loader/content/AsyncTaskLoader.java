package lowered.androidx.loader.content;

/** androidx.loader.content.AsyncTaskLoader */
public abstract class AsyncTaskLoader {
    public static final boolean DEBUG = false;
    public static final String TAG = "AsyncTaskLoader";
    /** Landroidx/loader/content/AsyncTaskLoader$LoadTask; */
    public volatile Object mCancellingTask;
    /** Ljava/util/concurrent/Executor; */
    public Object mExecutor;
    /** Landroid/os/Handler; */
    public Object mHandler;
    public long mLastLoadCompleteTime;
    /** Landroidx/loader/content/AsyncTaskLoader$LoadTask; */
    public volatile Object mTask;
    public long mUpdateThrottle;

    /** loadInBackground()Ljava/lang/Object; */
    public abstract Object loadInBackground();

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.loader.content.ModernAsyncTask.THREAD_POOL_EXECUTOR;
        ((api.androidx.loader.content.AsyncTaskLoader) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        ((api.androidx.loader.content.Loader) self).$init(arg1);
        l0 = -10000L;
        ((api.androidx.loader.content.AsyncTaskLoader) self).mLastLoadCompleteTime = l0;
        ((api.androidx.loader.content.AsyncTaskLoader) self).mExecutor = arg2;
        return;
    }

    /** cancelLoadInBackground()V */
    public static void cancelLoadInBackground(Object self) throws Throwable {
        return;
    }

    /** dispatchOnCancelled(Landroidx/loader/content/AsyncTaskLoader$LoadTask;Ljava/lang/Object;)V */
    public static void dispatchOnCancelled(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.loader.content.AsyncTaskLoader) self).onCanceled(arg2);
                    arg2 = ((api.androidx.loader.content.AsyncTaskLoader) self).mCancellingTask;
                    if (arg2 != arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.loader.content.Loader) self).rollbackContentChanged();
                    lA1 = api.android.os.SystemClock.uptimeMillis();
                    ((api.androidx.loader.content.AsyncTaskLoader) self).mLastLoadCompleteTime = lA1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.loader.content.AsyncTaskLoader) self).mCancellingTask = arg1;
                    ((api.androidx.loader.content.Loader) self).deliverCancellation();
                    ((api.androidx.loader.content.AsyncTaskLoader) self).executePendingTask();
                case 2:
                    return;
            }
        }
    }

    /** dispatchOnLoadComplete(Landroidx/loader/content/AsyncTaskLoader$LoadTask;Ljava/lang/Object;)V */
    public static void dispatchOnLoadComplete(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.loader.content.AsyncTaskLoader) self).dispatchOnCancelled(arg1, arg2);
                    block = 5; continue;
                case 2:
                    iA1 = ((api.androidx.loader.content.Loader) self).isAbandoned();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.loader.content.AsyncTaskLoader) self).onCanceled(arg2);
                    block = 5; continue;
                case 4:
                    ((api.androidx.loader.content.Loader) self).commitContentChanged();
                    l0 = api.android.os.SystemClock.uptimeMillis();
                    ((api.androidx.loader.content.AsyncTaskLoader) self).mLastLoadCompleteTime = l0;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.loader.content.AsyncTaskLoader) self).mTask = arg1;
                    ((api.androidx.loader.content.Loader) self).deliverResult(arg2);
                case 5:
                    return;
            }
        }
    }

    /** dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void dump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.loader.content.Loader) self).$parent$dump(arg1, arg2, arg3, arg4);
                    arg2 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    arg4 = " waiting=";
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg2 = "mTask=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    arg2 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    ((api.java.io.PrintWriter) arg3).print$2(arg2);
                    ((api.java.io.PrintWriter) arg3).print(arg4);
                    arg2 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    iA2 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) arg2).waiting;
                    ((api.java.io.PrintWriter) arg3).println(iA2);
                case 2:
                    arg2 = ((api.androidx.loader.content.AsyncTaskLoader) self).mCancellingTask;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg2 = "mCancellingTask=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    arg2 = ((api.androidx.loader.content.AsyncTaskLoader) self).mCancellingTask;
                    ((api.java.io.PrintWriter) arg3).print$2(arg2);
                    ((api.java.io.PrintWriter) arg3).print(arg4);
                    arg2 = ((api.androidx.loader.content.AsyncTaskLoader) self).mCancellingTask;
                    iA2 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) arg2).waiting;
                    ((api.java.io.PrintWriter) arg3).println(iA2);
                case 4:
                    l0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mUpdateThrottle;
                    l2 = 0L;
                    iA2 = Long.compare(l0, l2);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg1 = "mUpdateThrottle=";
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    lA1 = ((api.androidx.loader.content.AsyncTaskLoader) self).mUpdateThrottle;
                    api.androidx.core.util.TimeUtils.formatDuration$2(lA1, arg3);
                    arg1 = " mLastLoadCompleteTime=";
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    lA1 = ((api.androidx.loader.content.AsyncTaskLoader) self).mLastLoadCompleteTime;
                    l0 = api.android.os.SystemClock.uptimeMillis();
                    api.androidx.core.util.TimeUtils.formatDuration(lA1, l0, arg3);
                    ((api.java.io.PrintWriter) arg3).println();
                case 6:
                    return;
            }
        }
    }

    /** executePendingTask()V */
    public static void executePendingTask(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mCancellingTask;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    i0 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) o0).waiting;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) o0).waiting = i1;
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mHandler;
                    o1 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    ((api.android.os.Handler) o0).removeCallbacks(o1);
                case 4:
                    l0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mUpdateThrottle;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 7; continue; }
                case 5:
                    l0 = api.android.os.SystemClock.uptimeMillis();
                    l2 = ((api.androidx.loader.content.AsyncTaskLoader) self).mLastLoadCompleteTime;
                    l4 = ((api.androidx.loader.content.AsyncTaskLoader) self).mUpdateThrottle;
                    l2 = l2 + l4;
                    i0 = Long.compare(l0, l2);
                    if (i0 >= 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    i1 = 1;
                    ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) o0).waiting = i1;
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mHandler;
                    o1 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    l2 = ((api.androidx.loader.content.AsyncTaskLoader) self).mLastLoadCompleteTime;
                    l4 = ((api.androidx.loader.content.AsyncTaskLoader) self).mUpdateThrottle;
                    l2 = l2 + l4;
                    ((api.android.os.Handler) o0).postAtTime(o1, l2);
                    return;
                case 7:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    o1 = ((api.androidx.loader.content.AsyncTaskLoader) self).mExecutor;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.loader.content.ModernAsyncTask) o0).executeOnExecutor(o1, o2);
                case 8:
                    return;
            }
        }
    }

    /** isLoadInBackgroundCanceled()Z */
    public static int isLoadInBackgroundCanceled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mCancellingTask;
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

    /** onCancelLoad()Z */
    public static int onCancelLoad(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    i0 = ((api.androidx.loader.content.Loader) self).mStarted;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    ((api.androidx.loader.content.Loader) self).mContentChanged = i0;
                case 3:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mCancellingTask;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    i0 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) o0).waiting;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) o0).waiting = i1;
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mHandler;
                    o3 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    ((api.android.os.Handler) o0).removeCallbacks(o3);
                case 6:
                    ((api.androidx.loader.content.AsyncTaskLoader) self).mTask = o2;
                    return i1;
                case 7:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    i0 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) o0).waiting;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) o0).waiting = i1;
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mHandler;
                    o3 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    ((api.android.os.Handler) o0).removeCallbacks(o3);
                    ((api.androidx.loader.content.AsyncTaskLoader) self).mTask = o2;
                    return i1;
                case 9:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    i0 = ((api.androidx.loader.content.ModernAsyncTask) o0).cancel(i1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    ((api.androidx.loader.content.AsyncTaskLoader) self).mCancellingTask = o1;
                    ((api.androidx.loader.content.AsyncTaskLoader) self).cancelLoadInBackground();
                case 11:
                    ((api.androidx.loader.content.AsyncTaskLoader) self).mTask = o2;
                    return i0;
                case 12:
                    return i1;
            }
        }
    }

    /** onCanceled(Ljava/lang/Object;)V */
    public static void onCanceled(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onForceLoad()V */
    public static void onForceLoad(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.loader.content.Loader) self).$parent$onForceLoad();
        ((api.androidx.loader.content.Loader) self).cancelLoad();
        o0 = api.androidx.loader.content.AsyncTaskLoader$LoadTask.$allocate();
        ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) o0).$init(self);
        ((api.androidx.loader.content.AsyncTaskLoader) self).mTask = o0;
        ((api.androidx.loader.content.AsyncTaskLoader) self).executePendingTask();
        return;
    }

    /** onLoadInBackground()Ljava/lang/Object; */
    public static Object onLoadInBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).loadInBackground();
        return o0;
    }

    /** setUpdateThrottle(J)V */
    public static void setUpdateThrottle(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.loader.content.AsyncTaskLoader) self).mUpdateThrottle = arg1;
                    l0 = 0L;
                    iA1 = Long.compare(arg1, l0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.android.os.Handler.$allocate();
                    ((api.android.os.Handler) oA1).$init();
                    ((api.androidx.loader.content.AsyncTaskLoader) self).mHandler = oA1;
                case 2:
                    return;
            }
        }
    }

    /** waitForLoader()V */
    public static void waitForLoader(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader) self).mTask;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) o0).waitForLoader();
                case 2:
                    return;
            }
        }
    }
}
