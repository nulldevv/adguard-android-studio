package io.sentry.android.core.internal.util;

/** R8$$SyntheticClass */
public final class n implements android.view.PixelCopy.OnPixelCopyFinishedListener {
    public final java.util.concurrent.atomic.AtomicBoolean a;
    public final java.util.concurrent.CountDownLatch b;

    public n(java.util.concurrent.atomic.AtomicBoolean atomicBoolean, java.util.concurrent.CountDownLatch countDownLatch) {
        this.a = atomicBoolean;
        this.b = countDownLatch;
    }

    public final void onPixelCopyFinished(int value) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.a;
        java.util.concurrent.CountDownLatch countDownLatch = this.b;
        io.sentry.android.core.internal.util.p.b(atomicBoolean, countDownLatch, value);
    }
}
