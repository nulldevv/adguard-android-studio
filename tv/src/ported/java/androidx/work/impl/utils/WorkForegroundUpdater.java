package androidx.work.impl.utils;

/** WorkForegroundUpdater.java */
public class WorkForegroundUpdater implements androidx.work.ForegroundUpdater {
    private static final String TAG;
    final androidx.work.impl.foreground.ForegroundProcessor mForegroundProcessor;
    private final androidx.work.impl.utils.taskexecutor.TaskExecutor mTaskExecutor;
    final androidx.work.impl.model.WorkSpecDao mWorkSpecDao;

    static {
        String text = androidx.work.Logger.tagWithPrefix("WMFgUpdater");
        TAG = text;
    }

    public WorkForegroundUpdater(androidx.work.impl.WorkDatabase workDatabase, androidx.work.impl.foreground.ForegroundProcessor foregroundProcessor, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor) {
        this.mForegroundProcessor = foregroundProcessor;
        this.mTaskExecutor = taskExecutor;
        androidx.work.impl.model.WorkSpecDao workSpecDao = workDatabase.workSpecDao();
        this.mWorkSpecDao = workSpecDao;
    }

    public W4.a setForegroundAsync(android.content.Context context, java.util.UUID uUID, androidx.work.ForegroundInfo foregroundInfo) {
        androidx.work.impl.utils.futures.SettableFuture settableFuture = androidx.work.impl.utils.futures.SettableFuture.create();
        androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor = this.mTaskExecutor;
        androidx.work.impl.utils.WorkForegroundUpdater$1 item = new androidx.work.impl.utils.WorkForegroundUpdater$1(this, settableFuture, uUID, foregroundInfo, context);
        taskExecutor.executeOnTaskThread((Runnable) item);
        return settableFuture;
    }
}
