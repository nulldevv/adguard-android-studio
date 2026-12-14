package io.sentry.transport;

/** AsyncHttpTransport.java */
public final class e$b implements java.util.concurrent.ThreadFactory {
    public int e;

    public e$b() {}

    public e$b(io.sentry.transport.e$a item) {
        this();
    }

    public Thread newThread(Runnable runnable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SentryAsyncConnection-");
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
