package androidx.work;

/** Configuration.kt */
public final class ConfigurationKt$createDefaultExecutor$factory$1 implements java.util.concurrent.ThreadFactory {
    final boolean $isTaskExecutor;
    private final java.util.concurrent.atomic.AtomicInteger threadCount;

    public ConfigurationKt$createDefaultExecutor$factory$1(boolean flag) {
        this.$isTaskExecutor = flag;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        this.threadCount = atomicInteger;
    }

    public Thread newThread(Runnable runnable) {
        kotlin.jvm.internal.p.g((Object) runnable, "runnable");
        boolean flag = this.$isTaskExecutor;
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("androidx.work-");
            java.util.concurrent.atomic.AtomicInteger atomicInteger = this.threadCount;
            int value = atomicInteger.incrementAndGet();
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            return new Thread(runnable, text);
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("WM.task-");
        java.util.concurrent.atomic.AtomicInteger atomicInteger2 = this.threadCount;
        int value2 = atomicInteger2.incrementAndGet();
        stringBuilder2.append(value2);
        String text2 = stringBuilder2.toString();
        return new Thread(runnable, text2);
    }
}
