package androidx.arch.core.executor;

/** DefaultTaskExecutor.java */
class DefaultTaskExecutor$1 implements java.util.concurrent.ThreadFactory {
    private static final String THREAD_NAME_STEM = "arch_disk_io_";
    private final java.util.concurrent.atomic.AtomicInteger mThreadId;
    final androidx.arch.core.executor.DefaultTaskExecutor this$0;

    public DefaultTaskExecutor$1(androidx.arch.core.executor.DefaultTaskExecutor defaultTaskExecutor) {
        this.this$0 = defaultTaskExecutor;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        this.mThreadId = atomicInteger;
    }

    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("arch_disk_io_");
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.mThreadId;
        int value = atomicInteger.getAndIncrement();
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        thread.setName(text);
        return thread;
    }
}
