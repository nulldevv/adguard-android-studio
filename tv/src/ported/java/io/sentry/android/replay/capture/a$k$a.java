package io.sentry.android.replay.capture;

/** BaseCaptureStrategy.kt */
public final class a$k$a implements Runnable {
    public final B6.a e;

    public a$k$a(B6.a item) {
        this.e = item;
    }

    public final void run() {
        B6.a item = this.e;
        item.invoke();
    }
}
