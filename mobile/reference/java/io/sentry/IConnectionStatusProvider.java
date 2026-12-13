package io.sentry;

/* JADX INFO: renamed from: io.sentry.L, reason: use source file name */
/* JADX INFO: compiled from: IConnectionStatusProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public interface IConnectionStatusProvider {

    /* JADX INFO: renamed from: io.sentry.L$a */
    /* JADX INFO: compiled from: IConnectionStatusProvider.java */
    public enum a {
        UNKNOWN,
        CONNECTED,
        DISCONNECTED,
        NO_PERMISSION
    }

    /* JADX INFO: renamed from: io.sentry.L$b */
    /* JADX INFO: compiled from: IConnectionStatusProvider.java */
    public interface b {
        /* JADX INFO: renamed from: n */
        void mo30253n(a aVar);
    }

    /* JADX INFO: renamed from: a */
    String mo30249a();

    /* JADX INFO: renamed from: b */
    a mo30250b();

    /* JADX INFO: renamed from: c */
    boolean mo30251c(b bVar);

    /* JADX INFO: renamed from: d */
    void mo30252d(b bVar);
}
