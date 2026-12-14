package io.sentry;

/** SentryExecutorService.java */
public final class c2$b implements java.util.concurrent.ThreadFactory {
    public int e;

    public c2$b() {}

    public c2$b(io.sentry.c2$a item) {
        this();
    }

    public Thread newThread(Runnable runnable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SentryExecutorServiceThreadFactory-");
        int value = this.e;
        int value2 = (value + 1);
        this.e = value2;
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        Thread thread = new Thread(runnable, text);
        thread.setDaemon(true);
        return thread;
    }
}
