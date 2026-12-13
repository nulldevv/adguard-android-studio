package io.sentry.transport;

/* JADX INFO: renamed from: io.sentry.transport.n, reason: use source file name */
/* JADX INFO: compiled from: CurrentDateProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CurrentDateProvider implements ICurrentDateProvider {

    /* JADX INFO: renamed from: a */
    public static final ICurrentDateProvider f15969a = new CurrentDateProvider();

    /* JADX INFO: renamed from: b */
    public static ICurrentDateProvider m18428b() {
        return f15969a;
    }

    @Override // io.sentry.transport.ICurrentDateProvider
    /* JADX INFO: renamed from: a */
    public final long mo16682a() {
        return System.currentTimeMillis();
    }
}
