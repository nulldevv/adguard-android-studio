package ch.qos.logback.core.util;

public class ExecutorServiceUtil {
    private static final java.util.concurrent.ThreadFactory THREAD_FACTORY;

    static {
        ch.qos.logback.core.util.ExecutorServiceUtil$1 item = new ch.qos.logback.core.util.ExecutorServiceUtil$1();
        THREAD_FACTORY = item;
    }

    public ExecutorServiceUtil() {}

    public static java.util.concurrent.ExecutorService newExecutorService() {
        int value = ch.qos.logback.core.CoreConstants.CORE_POOL_SIZE;
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
        java.util.concurrent.SynchronousQueue synchronousQueue = new java.util.concurrent.SynchronousQueue();
        java.util.concurrent.ThreadFactory threadFactory = ch.qos.logback.core.util.ExecutorServiceUtil.THREAD_FACTORY;
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(value, 32, 0L, timeUnit, (java.util.concurrent.BlockingQueue) synchronousQueue, threadFactory);
        return threadPoolExecutor;
    }

    public static java.util.concurrent.ScheduledExecutorService newScheduledExecutorService() {
        java.util.concurrent.ThreadFactory threadFactory = ch.qos.logback.core.util.ExecutorServiceUtil.THREAD_FACTORY;
        java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new java.util.concurrent.ScheduledThreadPoolExecutor(2, threadFactory);
        return scheduledThreadPoolExecutor;
    }

    public static void shutdown(java.util.concurrent.ExecutorService executorService) {
        executorService.shutdownNow();
    }
}
