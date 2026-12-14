package androidx.work.impl;

/** WorkerWrapper.java */
public class WorkerWrapper$Builder {
    android.content.Context mAppContext;
    androidx.work.Configuration mConfiguration;
    androidx.work.impl.foreground.ForegroundProcessor mForegroundProcessor;
    androidx.work.WorkerParameters$RuntimeExtras mRuntimeExtras;
    private final java.util.List mTags;
    androidx.work.impl.WorkDatabase mWorkDatabase;
    androidx.work.impl.model.WorkSpec mWorkSpec;
    androidx.work.impl.utils.taskexecutor.TaskExecutor mWorkTaskExecutor;
    androidx.work.ListenableWorker mWorker;

    public WorkerWrapper$Builder(android.content.Context context, androidx.work.Configuration configuration, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor, androidx.work.impl.foreground.ForegroundProcessor foregroundProcessor, androidx.work.impl.WorkDatabase workDatabase, androidx.work.impl.model.WorkSpec workSpec, java.util.List list) {
        androidx.work.WorkerParameters$RuntimeExtras runtimeExtras = new androidx.work.WorkerParameters$RuntimeExtras();
        this.mRuntimeExtras = runtimeExtras;
        android.content.Context context2 = context.getApplicationContext();
        this.mAppContext = context2;
        this.mWorkTaskExecutor = taskExecutor;
        this.mForegroundProcessor = foregroundProcessor;
        this.mConfiguration = configuration;
        this.mWorkDatabase = workDatabase;
        this.mWorkSpec = workSpec;
        this.mTags = list;
    }

    public static java.util.List access$000(androidx.work.impl.WorkerWrapper$Builder builder) {
        return builder.mTags;
    }

    public androidx.work.impl.WorkerWrapper build() {
        return new androidx.work.impl.WorkerWrapper(this);
    }

    public androidx.work.impl.WorkerWrapper$Builder withRuntimeExtras(androidx.work.WorkerParameters$RuntimeExtras runtimeExtras) {
        if (runtimeExtras == null) {
            return this;
        }
        this.mRuntimeExtras = runtimeExtras;
        return this;
    }

    public androidx.work.impl.WorkerWrapper$Builder withWorker(androidx.work.ListenableWorker listenableWorker) {
        this.mWorker = listenableWorker;
        return this;
    }
}
