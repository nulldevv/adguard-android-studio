package io.sentry.hints;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.hints.d, reason: use source file name */
/* JADX INFO: compiled from: BlockingFlushHint.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BlockingFlushHint implements DiskFlushNotification, Flushable {

    /* JADX INFO: renamed from: a */
    public final CountDownLatch f35294a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b */
    public final long f35295b;

    /* JADX INFO: renamed from: c */
    public final ILogger f35296c;

    public BlockingFlushHint(long j10, ILogger iLogger) {
        this.f35295b = j10;
        this.f35296c = iLogger;
    }

    @Override // io.sentry.hints.DiskFlushNotification
    /* JADX INFO: renamed from: b */
    public void mo31741b() {
        this.f35294a.countDown();
    }

    @Override // io.sentry.hints.Flushable
    /* JADX INFO: renamed from: e */
    public boolean mo30892e() {
        try {
            return this.f35294a.await(this.f35295b, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            this.f35296c.mo30036b(SentryLevel.ERROR, "Exception while awaiting for flush in BlockingFlushHint", e10);
            return false;
        }
    }
}
