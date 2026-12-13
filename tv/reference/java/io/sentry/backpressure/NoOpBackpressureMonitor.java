package io.sentry.backpressure;

/* JADX INFO: renamed from: io.sentry.backpressure.c, reason: use source file name */
/* JADX INFO: compiled from: NoOpBackpressureMonitor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpBackpressureMonitor implements IBackpressureMonitor {

    /* JADX INFO: renamed from: e */
    public static final NoOpBackpressureMonitor f15323e = new NoOpBackpressureMonitor();

    /* JADX INFO: renamed from: b */
    public static NoOpBackpressureMonitor m17369b() {
        return f15323e;
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    /* JADX INFO: renamed from: a */
    public int mo17365a() {
        return 0;
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    public void start() {
    }
}
