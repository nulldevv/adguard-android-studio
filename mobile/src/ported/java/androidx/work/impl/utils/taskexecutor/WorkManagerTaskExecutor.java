package androidx.work.impl.utils.taskexecutor;

/** WorkManagerTaskExecutor.java */
public class WorkManagerTaskExecutor implements androidx.work.impl.utils.taskexecutor.TaskExecutor {
    private final androidx.work.impl.utils.SerialExecutorImpl mBackgroundExecutor;
    private final java.util.concurrent.Executor mMainThreadExecutor;
    final android.os.Handler mMainThreadHandler;
    private final P8.D mTaskDispatcher;

    public WorkManagerTaskExecutor(java.util.concurrent.Executor executor) {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        this.mMainThreadHandler = handler;
        androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor$1 item = new androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor$1(this);
        this.mMainThreadExecutor = item;
        androidx.work.impl.utils.SerialExecutorImpl serialExecutorImpl = new androidx.work.impl.utils.SerialExecutorImpl(executor);
        this.mBackgroundExecutor = serialExecutorImpl;
        P8.D item2 = P8.f0.a((java.util.concurrent.Executor) serialExecutorImpl);
        this.mTaskDispatcher = item2;
    }

    public java.util.concurrent.Executor getMainThreadExecutor() {
        return this.mMainThreadExecutor;
    }

    public androidx.work.impl.utils.SerialExecutorImpl getSerialTaskExecutorTyped() {
        return this.mBackgroundExecutor;
    }

    public androidx.work.impl.utils.taskexecutor.SerialExecutor getSerialTaskExecutor() {
        androidx.work.impl.utils.SerialExecutorImpl serialExecutorImpl = this.getSerialTaskExecutorTyped();
        return serialExecutorImpl;
    }

    public P8.D getTaskCoroutineDispatcher() {
        return this.mTaskDispatcher;
    }
}
