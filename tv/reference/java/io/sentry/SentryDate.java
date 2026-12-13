package io.sentry;

/* JADX INFO: renamed from: io.sentry.z1, reason: use source file name */
/* JADX INFO: compiled from: SentryDate.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SentryDate implements Comparable<SentryDate> {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(SentryDate sentryDate) {
        return Long.valueOf(mo17505j()).compareTo(Long.valueOf(sentryDate.mo17505j()));
    }

    /* JADX INFO: renamed from: e */
    public long mo17650e(SentryDate sentryDate) {
        return mo17505j() - sentryDate.mo17505j();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m18738f(SentryDate sentryDate) {
        return mo17650e(sentryDate) > 0;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m18739g(SentryDate sentryDate) {
        return mo17650e(sentryDate) < 0;
    }

    /* JADX INFO: renamed from: i */
    public long mo17651i(SentryDate sentryDate) {
        return (sentryDate == null || compareTo(sentryDate) >= 0) ? mo17505j() : sentryDate.mo17505j();
    }

    /* JADX INFO: renamed from: j */
    public abstract long mo17505j();
}
