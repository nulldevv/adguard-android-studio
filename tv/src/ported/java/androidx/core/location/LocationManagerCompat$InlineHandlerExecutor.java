package androidx.core.location;

/** LocationManagerCompat.java */
final class LocationManagerCompat$InlineHandlerExecutor implements java.util.concurrent.Executor {
    private final android.os.Handler mHandler;

    public LocationManagerCompat$InlineHandlerExecutor(android.os.Handler handler) {
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) handler);
        android.os.Handler handler2 = (android.os.Handler) object;
        this.mHandler = handler2;
    }

    public void execute(Runnable runnable) {
        android.os.Looper looper = android.os.Looper.myLooper();
        android.os.Handler handler = this.mHandler;
        android.os.Looper looper2 = handler.getLooper();
        if (looper != looper2) {
            android.os.Handler handler2 = this.mHandler;
            Object object = androidx.core.util.Preconditions.checkNotNull((Object) runnable);
            Runnable runnable2 = (Runnable) object;
            boolean flag = handler2.post(runnable2);
            if (!flag) {
                StringBuilder stringBuilder = new StringBuilder();
                android.os.Handler handler3 = this.mHandler;
                stringBuilder.append((Object) handler3);
                stringBuilder.append(" is shutting down");
                String text = stringBuilder.toString();
                java.util.concurrent.RejectedExecutionException rejectedExecutionException = new java.util.concurrent.RejectedExecutionException(text);
                throw rejectedExecutionException;
            }
            return;
        }
        runnable.run();
    }
}
