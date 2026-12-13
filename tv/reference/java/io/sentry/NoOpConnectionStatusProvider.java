package io.sentry;

/* JADX INFO: renamed from: io.sentry.x0, reason: use source file name */
/* JADX INFO: compiled from: NoOpConnectionStatusProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpConnectionStatusProvider implements IConnectionStatusProvider {
    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: a */
    public String mo16069a() {
        return null;
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: b */
    public IConnectionStatusProvider.a mo16070b() {
        return IConnectionStatusProvider.a.UNKNOWN;
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: c */
    public boolean mo16071c(IConnectionStatusProvider.b bVar) {
        return false;
    }

    @Override // io.sentry.IConnectionStatusProvider
    /* JADX INFO: renamed from: d */
    public void mo16072d(IConnectionStatusProvider.b bVar) {
    }
}
