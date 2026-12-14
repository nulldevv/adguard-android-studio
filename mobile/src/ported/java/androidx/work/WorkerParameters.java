package androidx.work;

/** WorkerParameters.java */
public final class WorkerParameters {
    private java.util.concurrent.Executor mBackgroundExecutor;
    private androidx.work.ForegroundUpdater mForegroundUpdater;
    private int mGeneration;
    private java.util.UUID mId;
    private androidx.work.Data mInputData;
    private androidx.work.ProgressUpdater mProgressUpdater;
    private int mRunAttemptCount;
    private androidx.work.WorkerParameters$RuntimeExtras mRuntimeExtras;
    private java.util.Set mTags;
    private androidx.work.impl.utils.taskexecutor.TaskExecutor mWorkTaskExecutor;
    private androidx.work.WorkerFactory mWorkerFactory;

    public WorkerParameters(java.util.UUID uUID, androidx.work.Data data, java.util.Collection collection, androidx.work.WorkerParameters$RuntimeExtras runtimeExtras, int value, int value2, java.util.concurrent.Executor executor, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor, androidx.work.WorkerFactory workerFactory, androidx.work.ProgressUpdater progressUpdater, androidx.work.ForegroundUpdater foregroundUpdater) {
        this.mId = uUID;
        this.mInputData = data;
        java.util.HashSet hashSet = new java.util.HashSet(collection);
        this.mTags = hashSet;
        this.mRuntimeExtras = runtimeExtras;
        this.mRunAttemptCount = value;
        this.mGeneration = value2;
        this.mBackgroundExecutor = executor;
        this.mWorkTaskExecutor = taskExecutor;
        this.mWorkerFactory = workerFactory;
        this.mProgressUpdater = progressUpdater;
        this.mForegroundUpdater = foregroundUpdater;
    }

    public java.util.concurrent.Executor getBackgroundExecutor() {
        return this.mBackgroundExecutor;
    }

    public androidx.work.ForegroundUpdater getForegroundUpdater() {
        return this.mForegroundUpdater;
    }

    public int getGeneration() {
        return this.mGeneration;
    }

    public java.util.UUID getId() {
        return this.mId;
    }

    public androidx.work.Data getInputData() {
        return this.mInputData;
    }

    public android.net.Network getNetwork() {
        androidx.work.WorkerParameters$RuntimeExtras runtimeExtras = this.mRuntimeExtras;
        return runtimeExtras.network;
    }

    public androidx.work.ProgressUpdater getProgressUpdater() {
        return this.mProgressUpdater;
    }

    public int getRunAttemptCount() {
        return this.mRunAttemptCount;
    }

    public androidx.work.WorkerParameters$RuntimeExtras getRuntimeExtras() {
        return this.mRuntimeExtras;
    }

    public java.util.Set getTags() {
        return this.mTags;
    }

    public androidx.work.impl.utils.taskexecutor.TaskExecutor getTaskExecutor() {
        return this.mWorkTaskExecutor;
    }

    public java.util.List getTriggeredContentAuthorities() {
        androidx.work.WorkerParameters$RuntimeExtras runtimeExtras = this.mRuntimeExtras;
        return runtimeExtras.triggeredContentAuthorities;
    }

    public java.util.List getTriggeredContentUris() {
        androidx.work.WorkerParameters$RuntimeExtras runtimeExtras = this.mRuntimeExtras;
        return runtimeExtras.triggeredContentUris;
    }

    public androidx.work.WorkerFactory getWorkerFactory() {
        return this.mWorkerFactory;
    }
}
