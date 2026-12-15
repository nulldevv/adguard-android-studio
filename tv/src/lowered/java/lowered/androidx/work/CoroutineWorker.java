package lowered.androidx.work;

/** CoroutineWorker.kt (androidx.work.CoroutineWorker) */
public abstract class CoroutineWorker {
    /** LX7/D; */
    public Object coroutineContext;
    /** Landroidx/work/impl/utils/futures/SettableFuture; */
    public Object future;
    /** LX7/u; */
    public Object job;

    /** doWork(Lr6/d;)Ljava/lang/Object; */
    public abstract Object doWork(Object arg1);

    /** <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V */
    public static void initialize(Object self, Object appContext, Object params) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        o0 = "appContext";
        api.kotlin.jvm.internal.Intrinsics.f(appContext, o0);
        o0 = "params";
        api.kotlin.jvm.internal.Intrinsics.f(params, o0);
        ((api.androidx.work.ListenableWorker) self).$init(appContext, params);
        iA1 = 0;
        appContext = null;
        iA2 = 1;
        appContext = api.X7.r0.b(appContext, iA2, appContext);
        ((api.androidx.work.CoroutineWorker) self).job = appContext;
        appContext = api.androidx.work.impl.utils.futures.SettableFuture.create();
        params = "create()";
        api.kotlin.jvm.internal.Intrinsics.e(appContext, params);
        ((api.androidx.work.CoroutineWorker) self).future = appContext;
        params = api.androidx.work.a.$allocate();
        ((api.androidx.work.a) params).$init(self);
        o0 = ((api.androidx.work.ListenableWorker) self).getTaskExecutor();
        o0 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getSerialTaskExecutor();
        ((api.androidx.work.impl.utils.futures.AbstractFuture) appContext).addListener(params, o0);
        appContext = api.X7.Dispatchers.a();
        ((api.androidx.work.CoroutineWorker) self).coroutineContext = appContext;
        return;
    }

    /** _init_$lambda$0(Landroidx/work/CoroutineWorker;)V */
    public static void _init_$lambda$0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.work.CoroutineWorker) arg1).future;
                    i0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).isCancelled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.work.CoroutineWorker) arg1).job;
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    api.X7.Job$a.a(arg1, o1, i0, o1);
                case 2:
                    return;
            }
        }
    }

    /** a(Landroidx/work/CoroutineWorker;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.work.CoroutineWorker._init_$lambda$0(arg1);
        return;
    }

    /** getCoroutineContext$annotations()V */
    public static void getCoroutineContext$annotations() throws Throwable {
        return;
    }

    /** getForegroundInfo$suspendImpl(Landroidx/work/CoroutineWorker;Lr6/d;)Ljava/lang/Object; */
    public static Object getForegroundInfo$suspendImpl(Object arg1, Object arg2) throws Throwable {
        arg1 = api.java.lang.IllegalStateException.$allocate();
        arg2 = "Not implemented";
        ((api.java.lang.IllegalStateException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** getCoroutineContext()LX7/D; */
    public static Object getCoroutineContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.CoroutineWorker) self).coroutineContext;
        return o0;
    }

    /** getForegroundInfo(Lr6/d;)Ljava/lang/Object; */
    public static Object getForegroundInfo(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.work.CoroutineWorker.getForegroundInfo$suspendImpl(self, arg1);
        return arg1;
    }

    /** getForegroundInfoAsync()LW4/a; */
    public static Object getForegroundInfoAsync(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        o0 = api.X7.r0.b(o1, i0, o1);
        o2 = ((api.androidx.work.CoroutineWorker) self).getCoroutineContext();
        o2 = ((api.r6.a) o2).plus(o0);
        o3 = api.X7.CoroutineScope$H.a(o2);
        o2 = api.androidx.work.JobListenableFuture.$allocate();
        i4 = 2;
        ((api.androidx.work.JobListenableFuture) o2).$init(o0, o1, i4, o1);
        o6 = api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1.$allocate();
        ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) o6).$init(o2, self, o1);
        i7 = 3;
        i8 = 0;
        o8 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        api.X7.g.b(o3, o4, o5, o6, i7, o8);
        return o2;
    }

    /** getFuture$work_runtime_release()Landroidx/work/impl/utils/futures/SettableFuture; */
    public static Object getFuture(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.CoroutineWorker) self).future;
        return o0;
    }

    /** getJob$work_runtime_release()LX7/u; */
    public static Object getJob(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.CoroutineWorker) self).job;
        return o0;
    }

    /** onStopped()V */
    public static void onStopped(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.work.ListenableWorker) self).$parent$onStopped();
        o0 = ((api.androidx.work.CoroutineWorker) self).future;
        i1 = 0;
        o1 = null;
        ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).cancel(i1);
        return;
    }

    /** setForeground(Landroidx/work/ForegroundInfo;Lr6/d;)Ljava/lang/Object; */
    public static Object setForeground(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.work.ListenableWorker) self).setForegroundAsync(arg1);
                    o0 = "setForegroundAsync(foregroundInfo)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    i0 = ((api.java.util.concurrent.Future) arg1).isDone();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    try {
                        ((api.java.util.concurrent.Future) arg1).get();
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 11; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.java.lang.Throwable) arg1).getCause();
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = arg2;
                case 6:
                    throw (Throwable) arg1;
                case 7:
                    o0 = api.X7.CancellableContinuationImpl$m.$allocate();
                    o1 = api.s6.b.c(arg2);
                    i2 = 1;
                    ((api.X7.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.X7.CancellableContinuationImpl$m) o0).z();
                    o1 = api.androidx.work.ListenableFutureKt$await$2$1.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$1) o1).$init(o0, arg1);
                    o2 = api.androidx.work.DirectExecutor.INSTANCE;
                    ((api.W4.ListenableFuture) arg1).addListener(o1, o2);
                    o1 = api.androidx.work.ListenableFutureKt$await$2$2.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$2) o1).$init(arg1);
                    ((api.X7.CancellableContinuation$l) o0).b(o1);
                    arg1 = ((api.X7.CancellableContinuationImpl$m) o0).w();
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 9; continue; }
                case 8:
                    api.t6.DebugProbes.c(arg2);
                case 9:
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 11; continue; }
                case 10:
                    return arg1;
                case 11:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }

    /** setProgress(Landroidx/work/Data;Lr6/d;)Ljava/lang/Object; */
    public static Object setProgress(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.work.ListenableWorker) self).setProgressAsync(arg1);
                    o0 = "setProgressAsync(data)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    i0 = ((api.java.util.concurrent.Future) arg1).isDone();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    try {
                        ((api.java.util.concurrent.Future) arg1).get();
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 11; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.java.lang.Throwable) arg1).getCause();
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = arg2;
                case 6:
                    throw (Throwable) arg1;
                case 7:
                    o0 = api.X7.CancellableContinuationImpl$m.$allocate();
                    o1 = api.s6.b.c(arg2);
                    i2 = 1;
                    ((api.X7.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.X7.CancellableContinuationImpl$m) o0).z();
                    o1 = api.androidx.work.ListenableFutureKt$await$2$1.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$1) o1).$init(o0, arg1);
                    o2 = api.androidx.work.DirectExecutor.INSTANCE;
                    ((api.W4.ListenableFuture) arg1).addListener(o1, o2);
                    o1 = api.androidx.work.ListenableFutureKt$await$2$2.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$2) o1).$init(arg1);
                    ((api.X7.CancellableContinuation$l) o0).b(o1);
                    arg1 = ((api.X7.CancellableContinuationImpl$m) o0).w();
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 9; continue; }
                case 8:
                    api.t6.DebugProbes.c(arg2);
                case 9:
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 11; continue; }
                case 10:
                    return arg1;
                case 11:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }

    /** startWork()LW4/a; */
    public static Object startWork(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o0 = ((api.androidx.work.CoroutineWorker) self).getCoroutineContext();
        o1 = ((api.androidx.work.CoroutineWorker) self).job;
        o0 = ((api.r6.a) o0).plus(o1);
        o1 = api.X7.CoroutineScope$H.a(o0);
        o4 = api.androidx.work.CoroutineWorker$startWork$1.$allocate();
        i0 = 0;
        o0 = null;
        ((api.androidx.work.CoroutineWorker$startWork$1) o4).$init(self, o0);
        i5 = 3;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.X7.g.b(o1, o2, o3, o4, i5, o6);
        o0 = ((api.androidx.work.CoroutineWorker) self).future;
        return o0;
    }
}
