package androidx.appcompat.app;

/** AppCompatDelegate.java */
class AppCompatDelegate$ThreadPerTaskExecutor implements java.util.concurrent.Executor {
    public AppCompatDelegate$ThreadPerTaskExecutor() {}

    public void execute(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.start();
    }
}
