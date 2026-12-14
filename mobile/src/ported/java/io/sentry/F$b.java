package io.sentry;

/** HostnameCache.java */
public final class F$b implements java.util.concurrent.ThreadFactory {
    public int e;

    public F$b() {}

    public F$b(io.sentry.F$a item) {
        this();
    }

    public Thread newThread(Runnable runnable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SentryHostnameCache-");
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
