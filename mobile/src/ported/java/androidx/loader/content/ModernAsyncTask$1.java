package androidx.loader.content;

/** ModernAsyncTask.java */
final class ModernAsyncTask$1 implements java.util.concurrent.ThreadFactory {
    private final java.util.concurrent.atomic.AtomicInteger mCount;

    public ModernAsyncTask$1() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(1);
        this.mCount = atomicInteger;
    }

    public Thread newThread(Runnable runnable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ModernAsyncTask #");
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.mCount;
        int value = atomicInteger.getAndIncrement();
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        return new Thread(runnable, text);
    }
}
