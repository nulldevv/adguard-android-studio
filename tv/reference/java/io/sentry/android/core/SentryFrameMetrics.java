package io.sentry.android.core;

/* JADX INFO: renamed from: io.sentry.android.core.v0, reason: use source file name */
/* JADX INFO: compiled from: SentryFrameMetrics.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryFrameMetrics {

    /* JADX INFO: renamed from: a */
    public int f14848a;

    /* JADX INFO: renamed from: b */
    public int f14849b;

    /* JADX INFO: renamed from: c */
    public long f14850c;

    /* JADX INFO: renamed from: d */
    public long f14851d;

    /* JADX INFO: renamed from: e */
    public long f14852e;

    /* JADX INFO: renamed from: a */
    public void m16936a(long j9, long j10, boolean z9, boolean z10) {
        this.f14852e += j9;
        if (z10) {
            this.f14851d += j10;
            this.f14849b++;
        } else if (z9) {
            this.f14850c += j10;
            this.f14848a++;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m16937b() {
        return this.f14849b;
    }

    /* JADX INFO: renamed from: c */
    public long m16938c() {
        return this.f14851d;
    }

    /* JADX INFO: renamed from: d */
    public int m16939d() {
        return this.f14848a;
    }

    /* JADX INFO: renamed from: e */
    public long m16940e() {
        return this.f14850c;
    }

    /* JADX INFO: renamed from: f */
    public int m16941f() {
        return this.f14848a + this.f14849b;
    }

    /* JADX INFO: renamed from: g */
    public long m16942g() {
        return this.f14852e;
    }
}
