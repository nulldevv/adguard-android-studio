package io.sentry.backpressure;

import com.fasterxml.jackson.core.JsonLocation;
import io.sentry.IHub;
import io.sentry.ISentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

/* JADX INFO: renamed from: io.sentry.backpressure.a, reason: use source file name */
/* JADX INFO: compiled from: BackpressureMonitor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class BackpressureMonitor implements IBackpressureMonitor, Runnable {

    /* JADX INFO: renamed from: e */
    public final SentryOptions f35172e;

    /* JADX INFO: renamed from: i */
    public final IHub f35173i;

    /* JADX INFO: renamed from: j */
    public int f35174j = 0;

    public BackpressureMonitor(SentryOptions sentryOptions, IHub iHub) {
        this.f35172e = sentryOptions;
        this.f35173i = iHub;
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    /* JADX INFO: renamed from: a */
    public int mo31545a() {
        return this.f35174j;
    }

    /* JADX INFO: renamed from: b */
    public void m31546b() {
        if (m31547c()) {
            if (this.f35174j > 0) {
                this.f35172e.getLogger().mo30037c(SentryLevel.DEBUG, "Health check positive, reverting to normal sampling.", new Object[0]);
            }
            this.f35174j = 0;
        } else {
            int i10 = this.f35174j;
            if (i10 < 10) {
                this.f35174j = i10 + 1;
                this.f35172e.getLogger().mo30037c(SentryLevel.DEBUG, "Health check negative, downsampling with a factor of %d", Integer.valueOf(this.f35174j));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m31547c() {
        return this.f35173i.mo30202e();
    }

    /* JADX INFO: renamed from: d */
    public final void m31548d(int i10) {
        ISentryExecutorService executorService = this.f35172e.getExecutorService();
        if (executorService.isClosed()) {
            return;
        }
        executorService.mo30158b(this, i10);
    }

    @Override // java.lang.Runnable
    public void run() {
        m31546b();
        m31548d(10000);
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    public void start() {
        m31548d(JsonLocation.MAX_CONTENT_SNIPPET);
    }
}
