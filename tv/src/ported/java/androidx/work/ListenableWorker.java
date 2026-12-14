package androidx.work;

/** ListenableWorker.java */
public abstract class ListenableWorker {
    private android.content.Context mAppContext;
    private volatile int mStopReason;
    private boolean mUsed;
    private androidx.work.WorkerParameters mWorkerParams;

    public ListenableWorker(android.content.Context context, androidx.work.WorkerParameters workerParameters) {
        this.mStopReason = -256;
        if (context == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Application Context is null");
            throw illegalArgumentException;
        }
        if (workerParameters == null) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("WorkerParameters is null");
            throw illegalArgumentException2;
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    public final android.content.Context getApplicationContext() {
        return this.mAppContext;
    }

    public java.util.concurrent.Executor getBackgroundExecutor() {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.getBackgroundExecutor();
    }

    public W4.a getForegroundInfoAsync() {
        androidx.work.impl.utils.futures.SettableFuture settableFuture = androidx.work.impl.utils.futures.SettableFuture.create();
        IllegalStateException illegalStateException = new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`");
        settableFuture.setException((Throwable) illegalStateException);
        return settableFuture;
    }

    public final java.util.UUID getId() {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.getId();
    }

    public final androidx.work.Data getInputData() {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.getInputData();
    }

    public final android.net.Network getNetwork() {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.getNetwork();
    }

    public final int getRunAttemptCount() {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.getRunAttemptCount();
    }

    public final int getStopReason() {
        return this.mStopReason;
    }

    public final java.util.Set getTags() {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.getTags();
    }

    public androidx.work.impl.utils.taskexecutor.TaskExecutor getTaskExecutor() {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.getTaskExecutor();
    }

    public final java.util.List getTriggeredContentAuthorities() {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.getTriggeredContentAuthorities();
    }

    public final java.util.List getTriggeredContentUris() {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.getTriggeredContentUris();
    }

    public androidx.work.WorkerFactory getWorkerFactory() {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.getWorkerFactory();
    }

    public final boolean isStopped() {
        int value = this.mStopReason;
        if (value == -256) {
            return false;
        }
        return true;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {

    }

    public final W4.a setForegroundAsync(androidx.work.ForegroundInfo foregroundInfo) {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        androidx.work.ForegroundUpdater foregroundUpdater = workerParameters.getForegroundUpdater();
        android.content.Context context = this.getApplicationContext();
        java.util.UUID uUID = this.getId();
        return foregroundUpdater.setForegroundAsync(context, uUID, foregroundInfo);
    }

    public W4.a setProgressAsync(androidx.work.Data data) {
        androidx.work.WorkerParameters workerParameters = this.mWorkerParams;
        androidx.work.ProgressUpdater progressUpdater = workerParameters.getProgressUpdater();
        android.content.Context context = this.getApplicationContext();
        java.util.UUID uUID = this.getId();
        return progressUpdater.updateProgress(context, uUID, data);
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract W4.a startWork();

    public final void stop(int value) {
        this.mStopReason = value;
        this.onStopped();
    }
}
