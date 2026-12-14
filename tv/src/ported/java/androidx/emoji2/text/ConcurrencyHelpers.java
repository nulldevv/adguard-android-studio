package androidx.emoji2.text;

/** ConcurrencyHelpers.java */
class ConcurrencyHelpers {
    private static final int FONT_LOAD_TIMEOUT_SECONDS = 15;

    private ConcurrencyHelpers() {}

    public static Thread a(String text, Runnable runnable) {
        return androidx.emoji2.text.ConcurrencyHelpers.lambda$createBackgroundPriorityExecutor$0(text, runnable);
    }

    public static java.util.concurrent.Executor convertHandlerToExecutor(android.os.Handler handler) {
        java.util.Objects.requireNonNull((Object) handler);
        androidx.emoji2.text.a item = new androidx.emoji2.text.a(handler);
        return item;
    }

    public static java.util.concurrent.ThreadPoolExecutor createBackgroundPriorityExecutor(String text) {
        androidx.emoji2.text.b item = new androidx.emoji2.text.b(text);
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
        java.util.concurrent.LinkedBlockingDeque linkedBlockingDeque = new java.util.concurrent.LinkedBlockingDeque();
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(0, 1, 15L, timeUnit, (java.util.concurrent.BlockingQueue) linkedBlockingDeque, (java.util.concurrent.ThreadFactory) item);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    private static Thread lambda$createBackgroundPriorityExecutor$0(String text, Runnable runnable) {
        Thread thread = new Thread(runnable, text);
        thread.setPriority(10);
        return thread;
    }

    public static android.os.Handler mainHandlerAsync() {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        return androidx.emoji2.text.ConcurrencyHelpers$Handler28Impl.createAsync(looper);
    }
}
