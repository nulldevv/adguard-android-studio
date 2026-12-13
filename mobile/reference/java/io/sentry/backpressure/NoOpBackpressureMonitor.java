package io.sentry.backpressure;

/* JADX INFO: renamed from: io.sentry.backpressure.c, reason: use source file name */
/* JADX INFO: compiled from: NoOpBackpressureMonitor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpBackpressureMonitor implements IBackpressureMonitor {

    /* JADX INFO: renamed from: e */
    public static final NoOpBackpressureMonitor f35175e = new NoOpBackpressureMonitor();

    /* JADX INFO: renamed from: b */
    public static NoOpBackpressureMonitor m31549b() {
        return f35175e;
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    /* JADX INFO: renamed from: a */
    public int mo31545a() {
        return 0;
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    public void start() {
    }
}
