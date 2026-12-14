package androidx.work.impl.utils.taskexecutor;

/** TaskExecutor.java */
public interface TaskExecutor {
    default void executeOnTaskThread(Runnable runnable) {
        androidx.work.impl.utils.taskexecutor.SerialExecutor serialExecutor = this.getSerialTaskExecutor();
        ((java.util.concurrent.Executor) serialExecutor).execute(runnable);
    }

    java.util.concurrent.Executor getMainThreadExecutor();

    androidx.work.impl.utils.taskexecutor.SerialExecutor getSerialTaskExecutor();

    default P8.D getTaskCoroutineDispatcher() {
        androidx.work.impl.utils.taskexecutor.SerialExecutor serialExecutor = this.getSerialTaskExecutor();
        return P8.f0.a((java.util.concurrent.Executor) serialExecutor);
    }
}
