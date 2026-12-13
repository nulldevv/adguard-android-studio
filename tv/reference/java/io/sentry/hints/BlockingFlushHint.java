package io.sentry.hints;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.hints.d, reason: use source file name */
/* JADX INFO: compiled from: BlockingFlushHint.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BlockingFlushHint implements DiskFlushNotification, Flushable {

    /* JADX INFO: renamed from: a */
    public final CountDownLatch f15442a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b */
    public final long f15443b;

    /* JADX INFO: renamed from: c */
    public final ILogger f15444c;

    public BlockingFlushHint(long j9, ILogger iLogger) {
        this.f15443b = j9;
        this.f15444c = iLogger;
    }

    @Override // io.sentry.hints.DiskFlushNotification
    /* JADX INFO: renamed from: b */
    public void mo17561b() {
        this.f15442a.countDown();
    }

    @Override // io.sentry.hints.Flushable
    /* JADX INFO: renamed from: e */
    public boolean mo16712e() {
        try {
            return this.f15442a.await(this.f15443b, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e9) {
            Thread.currentThread().interrupt();
            this.f15444c.mo15856b(SentryLevel.ERROR, "Exception while awaiting for flush in BlockingFlushHint", e9);
            return false;
        }
    }
}
