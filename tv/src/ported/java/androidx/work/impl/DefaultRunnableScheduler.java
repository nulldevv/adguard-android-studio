package androidx.work.impl;

/** DefaultRunnableScheduler.java */
public class DefaultRunnableScheduler implements androidx.work.RunnableScheduler {
    private final android.os.Handler mHandler;

    public DefaultRunnableScheduler() {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = androidx.core.os.HandlerCompat.createAsync(looper);
        this.mHandler = handler;
    }

    public void cancel(Runnable runnable) {
        android.os.Handler handler = this.mHandler;
        handler.removeCallbacks(runnable);
    }

    public android.os.Handler getHandler() {
        return this.mHandler;
    }

    public void scheduleWithDelay(long value, Runnable runnable) {
        android.os.Handler handler = this.mHandler;
        handler.postDelayed(runnable, value);
    }
}
