package androidx.work.impl.utils;

/** WorkProgressUpdater.java */
public class WorkProgressUpdater implements androidx.work.ProgressUpdater {
    static final String TAG;
    final androidx.work.impl.utils.taskexecutor.TaskExecutor mTaskExecutor;
    final androidx.work.impl.WorkDatabase mWorkDatabase;

    static {
        String text = androidx.work.Logger.tagWithPrefix("WorkProgressUpdater");
        TAG = text;
    }

    public WorkProgressUpdater(androidx.work.impl.WorkDatabase workDatabase, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor) {
        this.mWorkDatabase = workDatabase;
        this.mTaskExecutor = taskExecutor;
    }

    public a6.a updateProgress(android.content.Context context, java.util.UUID uUID, androidx.work.Data data) {
        androidx.work.impl.utils.futures.SettableFuture settableFuture = androidx.work.impl.utils.futures.SettableFuture.create();
        androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor = this.mTaskExecutor;
        androidx.work.impl.utils.WorkProgressUpdater$1 item = new androidx.work.impl.utils.WorkProgressUpdater$1(this, uUID, data, settableFuture);
        taskExecutor.executeOnTaskThread((Runnable) item);
        return settableFuture;
    }
}
