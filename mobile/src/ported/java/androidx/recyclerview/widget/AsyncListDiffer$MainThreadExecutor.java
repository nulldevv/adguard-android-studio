package androidx.recyclerview.widget;

/** AsyncListDiffer.java */
class AsyncListDiffer$MainThreadExecutor implements java.util.concurrent.Executor {
    final android.os.Handler mHandler;

    public AsyncListDiffer$MainThreadExecutor() {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        this.mHandler = handler;
    }

    public void execute(Runnable runnable) {
        android.os.Handler handler = this.mHandler;
        handler.post(runnable);
    }
}
