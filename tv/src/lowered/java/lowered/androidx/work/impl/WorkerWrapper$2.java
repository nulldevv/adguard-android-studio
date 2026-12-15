package lowered.androidx.work.impl;

/** WorkerWrapper.java (androidx.work.impl.WorkerWrapper$2) */
public final class WorkerWrapper$2 {
    /** Landroidx/work/impl/WorkerWrapper; */
    public Object this$0;
    public String val$workDescription;

    /** <init>(Landroidx/work/impl/WorkerWrapper;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.WorkerWrapper$2) self).this$0 = arg1;
        ((api.androidx.work.impl.WorkerWrapper$2) self).val$workDescription = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.work.impl.WorkerWrapper$2) self).this$0;
                        o0 = ((api.androidx.work.impl.WorkerWrapper) o0).mWorkerResultFuture;
                        o0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).get();
                        o0 = bridge.Runtime.cast(o0, api.androidx.work.ListenableWorker$Result.class);
                        if (o0 != null) { block = 6; continue; }
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o0 = api.androidx.work.Logger.get();
                        o1 = api.androidx.work.impl.WorkerWrapper.TAG;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = ((api.androidx.work.impl.WorkerWrapper$2) self).this$0;
                        o3 = ((api.androidx.work.impl.WorkerWrapper) o3).mWorkSpec;
                        o3 = ((api.androidx.work.impl.model.WorkSpec) o3).workerClassName;
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = " returned a null result. Treating it as a failure.";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.androidx.work.Logger) o0).error(o1, o2);
                        block = 7; continue;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.WorkerWrapper.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.androidx.work.impl.WorkerWrapper$2) self).this$0;
                        o4 = ((api.androidx.work.impl.WorkerWrapper) o4).mWorkSpec;
                        o4 = ((api.androidx.work.impl.model.WorkSpec) o4).workerClassName;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = " returned a ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o0);
                        o4 = ".";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).debug(o2, o3);
                        o1 = ((api.androidx.work.impl.WorkerWrapper$2) self).this$0;
                        ((api.androidx.work.impl.WorkerWrapper) o1).mResult = o0;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    o0 = ((api.androidx.work.impl.WorkerWrapper$2) self).this$0;
                    ((api.androidx.work.impl.WorkerWrapper) o0).onWorkFinished();
                    block = 11; continue;
                case 8:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.WorkerWrapper.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.androidx.work.impl.WorkerWrapper$2) self).val$workDescription;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = " failed because it threw an exception/error";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).error(o2, o3, o0);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.WorkerWrapper.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.androidx.work.impl.WorkerWrapper$2) self).val$workDescription;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = " was cancelled";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o1).info(o2, o3, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    block = 7; continue;
                case 11:
                    return;
                case 12:
                    o1 = ((api.androidx.work.impl.WorkerWrapper$2) self).this$0;
                    ((api.androidx.work.impl.WorkerWrapper) o1).onWorkFinished();
                    throw (Throwable) o0;
            }
        }
    }
}
