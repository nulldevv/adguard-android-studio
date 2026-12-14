package io.sentry.android.replay.capture;

/** BaseCaptureStrategy.kt */
public final class a$c implements java.util.concurrent.ThreadFactory {
    public int e;

    public a$c() {}

    public Thread newThread(Runnable r) {
        kotlin.jvm.internal.p.g((Object) r, "r");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SentryReplayPersister-");
        int value = this.e;
        int value2 = (value + 1);
        this.e = value2;
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        Thread thread = new Thread(r, text);
        thread.setDaemon(true);
        return thread;
    }
}
