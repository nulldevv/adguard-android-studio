package androidx.work.impl.utils;

/** WorkForegroundRunnable.java */
public class WorkForegroundRunnable implements Runnable {
    static final String TAG;
    final android.content.Context mContext;
    final androidx.work.ForegroundUpdater mForegroundUpdater;
    final androidx.work.impl.utils.futures.SettableFuture mFuture;
    final androidx.work.impl.utils.taskexecutor.TaskExecutor mTaskExecutor;
    final androidx.work.impl.model.WorkSpec mWorkSpec;
    final androidx.work.ListenableWorker mWorker;

    static {
        String text = androidx.work.Logger.tagWithPrefix("WorkForegroundRunnable");
        TAG = text;
    }

    public WorkForegroundRunnable(android.content.Context context, androidx.work.impl.model.WorkSpec workSpec, androidx.work.ListenableWorker listenableWorker, androidx.work.ForegroundUpdater foregroundUpdater, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor) {
        androidx.work.impl.utils.futures.SettableFuture settableFuture = androidx.work.impl.utils.futures.SettableFuture.create();
        this.mFuture = settableFuture;
        this.mContext = context;
        this.mWorkSpec = workSpec;
        this.mWorker = listenableWorker;
        this.mForegroundUpdater = foregroundUpdater;
        this.mTaskExecutor = taskExecutor;
    }

    public static void a(androidx.work.impl.utils.WorkForegroundRunnable workForegroundRunnable, androidx.work.impl.utils.futures.SettableFuture settableFuture) {
        workForegroundRunnable.lambda$run$0(settableFuture);
    }

    private void lambda$run$0(androidx.work.impl.utils.futures.SettableFuture settableFuture) {
        androidx.work.impl.utils.futures.SettableFuture settableFuture2 = this.mFuture;
        boolean flag = ((androidx.work.impl.utils.futures.AbstractFuture) settableFuture2).isCancelled();
        if (flag) {
            ((androidx.work.impl.utils.futures.AbstractFuture) settableFuture).cancel(true);
            return;
        }
        androidx.work.ListenableWorker listenableWorker = this.mWorker;
        a6.a item = listenableWorker.getForegroundInfoAsync();
        settableFuture.setFuture(item);
    }

    public a6.a getFuture() {
        androidx.work.impl.utils.futures.SettableFuture settableFuture = this.mFuture;
        return settableFuture;
    }

    public void run() {
        androidx.work.impl.model.WorkSpec workSpec = this.mWorkSpec;
        boolean flag = workSpec.expedited;
        if (!flag) {
            androidx.work.impl.utils.futures.SettableFuture settableFuture = this.mFuture;
            settableFuture.set((Object) null);
            return;
        }
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 31) {
            androidx.work.impl.utils.futures.SettableFuture settableFuture2 = androidx.work.impl.utils.futures.SettableFuture.create();
            androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor = this.mTaskExecutor;
            java.util.concurrent.Executor executor = taskExecutor.getMainThreadExecutor();
            androidx.work.impl.utils.h item = new androidx.work.impl.utils.h(this, settableFuture2);
            executor.execute((Runnable) item);
            androidx.work.impl.utils.WorkForegroundRunnable$1 item2 = new androidx.work.impl.utils.WorkForegroundRunnable$1(this, settableFuture2);
            androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor2 = this.mTaskExecutor;
            java.util.concurrent.Executor executor2 = taskExecutor2.getMainThreadExecutor();
            ((androidx.work.impl.utils.futures.AbstractFuture) settableFuture2).addListener((Runnable) item2, executor2);
            return;
        }
        androidx.work.impl.utils.futures.SettableFuture settableFuture3 = this.mFuture;
        settableFuture3.set((Object) null);
    }
}
