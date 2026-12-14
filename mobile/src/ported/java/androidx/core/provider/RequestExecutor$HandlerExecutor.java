package androidx.core.provider;

/** RequestExecutor.java */
class RequestExecutor$HandlerExecutor implements java.util.concurrent.Executor {
    private final android.os.Handler mHandler;

    public RequestExecutor$HandlerExecutor(android.os.Handler handler) {
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) handler);
        android.os.Handler handler2 = (android.os.Handler) object;
        this.mHandler = handler2;
    }

    public void execute(Runnable runnable) {
        android.os.Handler handler = this.mHandler;
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) runnable);
        Runnable runnable2 = (Runnable) object;
        boolean flag = handler.post(runnable2);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            android.os.Handler handler2 = this.mHandler;
            stringBuilder.append((Object) handler2);
            stringBuilder.append(" is shutting down");
            String text = stringBuilder.toString();
            java.util.concurrent.RejectedExecutionException rejectedExecutionException = new java.util.concurrent.RejectedExecutionException(text);
            throw rejectedExecutionException;
        }
    }
}
