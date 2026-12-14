package androidx.work.impl.utils.taskexecutor;

/** SerialExecutor.java */
public interface SerialExecutor extends java.util.concurrent.Executor {
    boolean hasPendingTasks();
}
