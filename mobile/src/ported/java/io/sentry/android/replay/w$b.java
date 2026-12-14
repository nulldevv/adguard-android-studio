package io.sentry.android.replay;

/** WindowRecorder.kt */
public final class w$b implements java.util.concurrent.ThreadFactory {
    public int e;

    public w$b() {}

    public Thread newThread(Runnable r) {
        kotlin.jvm.internal.p.g((Object) r, "r");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SentryWindowRecorder-");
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
