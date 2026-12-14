package m3;

/** DefaultThreading.android.kt */
public final class A implements java.util.concurrent.ThreadFactory {
    public final String e;
    public final boolean i;
    public final java.util.concurrent.atomic.AtomicInteger j;

    public A(String name, boolean flag) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        this.e = name;
        this.i = flag;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        this.j = atomicInteger;
    }

    public A(String text, boolean flag, int value, kotlin.jvm.internal.h item) {
        this(text, ((value & 2) != 0 ? false : flag));
    }

    public Thread newThread(Runnable runnable) {
        kotlin.jvm.internal.p.g((Object) runnable, "runnable");
        String text = this.e;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.j;
        int value = atomicInteger.incrementAndGet();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append("-");
        stringBuilder.append(value);
        String text2 = stringBuilder.toString();
        Thread thread = new Thread(runnable, text2);
        boolean flag = this.i;
        thread.setDaemon(flag);
        thread.setPriority(5);
        return thread;
    }
}
