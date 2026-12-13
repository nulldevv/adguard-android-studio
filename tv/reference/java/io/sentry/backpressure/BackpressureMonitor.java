package io.sentry.backpressure;

import com.fasterxml.jackson.core.JsonLocation;
import io.sentry.IHub;
import io.sentry.ISentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

/* JADX INFO: renamed from: io.sentry.backpressure.a, reason: use source file name */
/* JADX INFO: compiled from: BackpressureMonitor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class BackpressureMonitor implements IBackpressureMonitor, Runnable {

    /* JADX INFO: renamed from: e */
    public final SentryOptions f15320e;

    /* JADX INFO: renamed from: i */
    public final IHub f15321i;

    /* JADX INFO: renamed from: j */
    public int f15322j = 0;

    public BackpressureMonitor(SentryOptions sentryOptions, IHub iHub) {
        this.f15320e = sentryOptions;
        this.f15321i = iHub;
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    /* JADX INFO: renamed from: a */
    public int mo17365a() {
        return this.f15322j;
    }

    /* JADX INFO: renamed from: b */
    public void m17366b() {
        if (m17367c()) {
            if (this.f15322j > 0) {
                this.f15320e.getLogger().mo15857c(SentryLevel.DEBUG, "Health check positive, reverting to normal sampling.", new Object[0]);
            }
            this.f15322j = 0;
        } else {
            int i9 = this.f15322j;
            if (i9 < 10) {
                this.f15322j = i9 + 1;
                this.f15320e.getLogger().mo15857c(SentryLevel.DEBUG, "Health check negative, downsampling with a factor of %d", Integer.valueOf(this.f15322j));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m17367c() {
        return this.f15321i.mo16022e();
    }

    /* JADX INFO: renamed from: d */
    public final void m17368d(int i9) {
        ISentryExecutorService executorService = this.f15320e.getExecutorService();
        if (executorService.isClosed()) {
            return;
        }
        executorService.mo15978b(this, i9);
    }

    @Override // java.lang.Runnable
    public void run() {
        m17366b();
        m17368d(10000);
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    public void start() {
        m17368d(JsonLocation.MAX_CONTENT_SNIPPET);
    }
}
