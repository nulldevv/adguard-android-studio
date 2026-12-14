package androidx.work.impl.utils.taskexecutor;

/** WorkManagerTaskExecutor.java */
class WorkManagerTaskExecutor$1 implements java.util.concurrent.Executor {
    final androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor this$0;

    public WorkManagerTaskExecutor$1(androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor workManagerTaskExecutor) {
        this.this$0 = workManagerTaskExecutor;
    }

    public void execute(Runnable runnable) {
        androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor workManagerTaskExecutor = this.this$0;
        android.os.Handler handler = workManagerTaskExecutor.mMainThreadHandler;
        handler.post(runnable);
    }
}
