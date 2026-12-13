package io.sentry;

/* JADX INFO: renamed from: io.sentry.x0, reason: use source file name */
/* JADX INFO: compiled from: NoOpConnectionStatusProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpConnectionStatusProvider implements IConnectionStatusProvider {
    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: a */
    public String mo30249a() {
        return null;
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: b */
    public IConnectionStatusProvider.a mo30250b() {
        return IConnectionStatusProvider.a.UNKNOWN;
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: c */
    public boolean mo30251c(IConnectionStatusProvider.b bVar) {
        return false;
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: d */
    public void mo30252d(IConnectionStatusProvider.b bVar) {
    }
}
