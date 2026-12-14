package androidx.work;

/** Worker.java */
public abstract class Worker extends androidx.work.ListenableWorker {
    androidx.work.impl.utils.futures.SettableFuture mFuture;

    public Worker(android.content.Context context, androidx.work.WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract androidx.work.ListenableWorker$Result doWork();

    public androidx.work.ForegroundInfo getForegroundInfo() {
        IllegalStateException illegalStateException = new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
        throw illegalStateException;
    }

    public W4.a getForegroundInfoAsync() {
        androidx.work.impl.utils.futures.SettableFuture settableFuture = androidx.work.impl.utils.futures.SettableFuture.create();
        java.util.concurrent.Executor executor = this.getBackgroundExecutor();
        androidx.work.Worker$2 item = new androidx.work.Worker$2(this, settableFuture);
        executor.execute((Runnable) item);
        return settableFuture;
    }

    public final W4.a startWork() {
        androidx.work.impl.utils.futures.SettableFuture settableFuture = androidx.work.impl.utils.futures.SettableFuture.create();
        this.mFuture = settableFuture;
        java.util.concurrent.Executor executor = this.getBackgroundExecutor();
        androidx.work.Worker$1 item = new androidx.work.Worker$1(this);
        executor.execute((Runnable) item);
        androidx.work.impl.utils.futures.SettableFuture settableFuture2 = this.mFuture;
        return settableFuture2;
    }
}
