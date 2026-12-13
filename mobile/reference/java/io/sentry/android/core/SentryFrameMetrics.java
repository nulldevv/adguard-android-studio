package io.sentry.android.core;

/* JADX INFO: renamed from: io.sentry.android.core.v0, reason: use source file name */
/* JADX INFO: compiled from: SentryFrameMetrics.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryFrameMetrics {

    /* JADX INFO: renamed from: a */
    public int f34700a;

    /* JADX INFO: renamed from: b */
    public int f34701b;

    /* JADX INFO: renamed from: c */
    public long f34702c;

    /* JADX INFO: renamed from: d */
    public long f34703d;

    /* JADX INFO: renamed from: e */
    public long f34704e;

    /* JADX INFO: renamed from: a */
    public void m31115a(long j10, long j11, boolean z9, boolean z10) {
        this.f34704e += j10;
        if (z10) {
            this.f34703d += j11;
            this.f34701b++;
        } else if (z9) {
            this.f34702c += j11;
            this.f34700a++;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m31116b() {
        return this.f34701b;
    }

    /* JADX INFO: renamed from: c */
    public long m31117c() {
        return this.f34703d;
    }

    /* JADX INFO: renamed from: d */
    public int m31118d() {
        return this.f34700a;
    }

    /* JADX INFO: renamed from: e */
    public long m31119e() {
        return this.f34702c;
    }

    /* JADX INFO: renamed from: f */
    public int m31120f() {
        return this.f34700a + this.f34701b;
    }

    /* JADX INFO: renamed from: g */
    public long m31121g() {
        return this.f34704e;
    }
}
