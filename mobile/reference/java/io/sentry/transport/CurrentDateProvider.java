package io.sentry.transport;

/* JADX INFO: renamed from: io.sentry.transport.n, reason: use source file name */
/* JADX INFO: compiled from: CurrentDateProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CurrentDateProvider implements ICurrentDateProvider {

    /* JADX INFO: renamed from: a */
    public static final ICurrentDateProvider f35821a = new CurrentDateProvider();

    /* JADX INFO: renamed from: b */
    public static ICurrentDateProvider m32608b() {
        return f35821a;
    }

    @Override // io.sentry.transport.ICurrentDateProvider
    /* JADX INFO: renamed from: a */
    public final long mo30862a() {
        return System.currentTimeMillis();
    }
}
