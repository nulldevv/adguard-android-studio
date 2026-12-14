package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class D0 implements Runnable {
    public final java.util.concurrent.atomic.AtomicReference e;
    public final android.view.View i;
    public final java.util.List j;
    public final java.util.concurrent.CountDownLatch k;
    public final io.sentry.ILogger l;

    public D0(java.util.concurrent.atomic.AtomicReference atomicReference, android.view.View view, java.util.List list, java.util.concurrent.CountDownLatch countDownLatch, io.sentry.ILogger iLogger) {
        this.e = atomicReference;
        this.i = view;
        this.j = list;
        this.k = countDownLatch;
        this.l = iLogger;
    }

    public final void run() {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.e;
        android.view.View view = this.i;
        java.util.List list = this.j;
        java.util.concurrent.CountDownLatch countDownLatch = this.k;
        io.sentry.ILogger iLogger = this.l;
        io.sentry.android.core.ViewHierarchyEventProcessor.a(atomicReference, view, list, countDownLatch, iLogger);
    }
}
