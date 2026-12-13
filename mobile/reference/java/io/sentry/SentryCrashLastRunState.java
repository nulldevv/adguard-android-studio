package io.sentry;

/* JADX INFO: renamed from: io.sentry.y1, reason: use source file name */
/* JADX INFO: compiled from: SentryCrashLastRunState.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryCrashLastRunState {

    /* JADX INFO: renamed from: d */
    public static final SentryCrashLastRunState f35955d = new SentryCrashLastRunState();

    /* JADX INFO: renamed from: a */
    public boolean f35956a;

    /* JADX INFO: renamed from: b */
    public Boolean f35957b;

    /* JADX INFO: renamed from: c */
    public final Object f35958c = new Object();

    /* JADX INFO: renamed from: a */
    public static SentryCrashLastRunState m32914a() {
        return f35955d;
    }

    /* JADX INFO: renamed from: b */
    public void m32915b(boolean z9) {
        synchronized (this.f35958c) {
            try {
                if (!this.f35956a) {
                    this.f35957b = Boolean.valueOf(z9);
                    this.f35956a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
