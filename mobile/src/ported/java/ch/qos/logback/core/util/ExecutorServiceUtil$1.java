package ch.qos.logback.core.util;

final class ExecutorServiceUtil$1 implements java.util.concurrent.ThreadFactory {
    private final java.util.concurrent.ThreadFactory defaultFactory;
    private final java.util.concurrent.atomic.AtomicInteger threadNumber;

    public ExecutorServiceUtil$1() {
        java.util.concurrent.ThreadFactory threadFactory = java.util.concurrent.Executors.defaultThreadFactory();
        this.defaultFactory = threadFactory;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(1);
        this.threadNumber = atomicInteger;
    }

    public Thread newThread(Runnable runnable) {
        java.util.concurrent.ThreadFactory threadFactory = this.defaultFactory;
        Thread thread = threadFactory.newThread(runnable);
        boolean flag = thread.isDaemon();
        if (flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("logback-");
            java.util.concurrent.atomic.AtomicInteger atomicInteger = this.threadNumber;
            int value = atomicInteger.getAndIncrement();
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            thread.setName(text);
            return thread;
        }
        thread.setDaemon(true);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("logback-");
        java.util.concurrent.atomic.AtomicInteger atomicInteger2 = this.threadNumber;
        int value2 = atomicInteger2.getAndIncrement();
        stringBuilder2.append(value2);
        String text2 = stringBuilder2.toString();
        thread.setName(text2);
        return thread;
    }
}
