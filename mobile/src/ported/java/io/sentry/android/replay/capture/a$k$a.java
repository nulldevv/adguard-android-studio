package io.sentry.android.replay.capture;

/** BaseCaptureStrategy.kt */
public final class a$k$a implements Runnable {
    public final t7.a e;

    public a$k$a(t7.a item) {
        this.e = item;
    }

    public final void run() {
        t7.a item = this.e;
        item.invoke();
    }
}
