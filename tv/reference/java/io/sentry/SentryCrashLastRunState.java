package io.sentry;

/* JADX INFO: renamed from: io.sentry.y1, reason: use source file name */
/* JADX INFO: compiled from: SentryCrashLastRunState.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryCrashLastRunState {

    /* JADX INFO: renamed from: d */
    public static final SentryCrashLastRunState f16103d = new SentryCrashLastRunState();

    /* JADX INFO: renamed from: a */
    public boolean f16104a;

    /* JADX INFO: renamed from: b */
    public Boolean f16105b;

    /* JADX INFO: renamed from: c */
    public final Object f16106c = new Object();

    /* JADX INFO: renamed from: a */
    public static SentryCrashLastRunState m18734a() {
        return f16103d;
    }

    /* JADX INFO: renamed from: b */
    public void m18735b(boolean z9) {
        synchronized (this.f16106c) {
            try {
                if (!this.f16104a) {
                    this.f16105b = Boolean.valueOf(z9);
                    this.f16104a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
