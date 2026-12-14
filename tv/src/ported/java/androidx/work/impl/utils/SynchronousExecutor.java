package androidx.work.impl.utils;

/** SynchronousExecutor.java */
public class SynchronousExecutor implements java.util.concurrent.Executor {
    public SynchronousExecutor() {}

    public void execute(Runnable runnable) {
        runnable.run();
    }
}
