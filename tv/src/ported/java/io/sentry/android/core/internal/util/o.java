package io.sentry.android.core.internal.util;

/** R8$$SyntheticClass */
public final class o implements Runnable {
    public final android.view.View e;
    public final android.graphics.Canvas i;
    public final io.sentry.ILogger j;
    public final java.util.concurrent.CountDownLatch k;

    public o(android.view.View view, android.graphics.Canvas canvas, io.sentry.ILogger iLogger, java.util.concurrent.CountDownLatch countDownLatch) {
        this.e = view;
        this.i = canvas;
        this.j = iLogger;
        this.k = countDownLatch;
    }

    public final void run() {
        android.view.View view = this.e;
        android.graphics.Canvas canvas = this.i;
        io.sentry.ILogger iLogger = this.j;
        java.util.concurrent.CountDownLatch countDownLatch = this.k;
        io.sentry.android.core.internal.util.p.a(view, canvas, iLogger, countDownLatch);
    }
}
