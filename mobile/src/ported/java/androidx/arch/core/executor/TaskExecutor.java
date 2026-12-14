package androidx.arch.core.executor;

/** TaskExecutor.java */
public abstract class TaskExecutor {
    public TaskExecutor() {}

    public abstract void executeOnDiskIO(Runnable runnable);

    public void executeOnMainThread(Runnable runnable) {
        boolean flag = this.isMainThread();
        if (!flag) {
            this.postToMainThread(runnable);
            return;
        }
        runnable.run();
    }

    public abstract boolean isMainThread();

    public abstract void postToMainThread(Runnable runnable);
}
