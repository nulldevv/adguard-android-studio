package androidx.work.impl.utils.futures;

/** DirectExecutor.java */
enum DirectExecutor implements java.util.concurrent.Executor {
    INSTANCE;

    public void execute(Runnable runnable) {
        runnable.run();
    }

    public String toString() {
        return "DirectExecutor";
    }
}
