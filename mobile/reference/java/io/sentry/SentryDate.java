package io.sentry;

/* JADX INFO: renamed from: io.sentry.z1, reason: use source file name */
/* JADX INFO: compiled from: SentryDate.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SentryDate implements Comparable<SentryDate> {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(SentryDate sentryDate) {
        return Long.valueOf(mo31685j()).compareTo(Long.valueOf(sentryDate.mo31685j()));
    }

    /* JADX INFO: renamed from: d */
    public long mo31830d(SentryDate sentryDate) {
        return mo31685j() - sentryDate.mo31685j();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m32918e(SentryDate sentryDate) {
        return mo31830d(sentryDate) > 0;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m32919f(SentryDate sentryDate) {
        return mo31830d(sentryDate) < 0;
    }

    /* JADX INFO: renamed from: i */
    public long mo31831i(SentryDate sentryDate) {
        return (sentryDate == null || compareTo(sentryDate) >= 0) ? mo31685j() : sentryDate.mo31685j();
    }

    /* JADX INFO: renamed from: j */
    public abstract long mo31685j();
}
