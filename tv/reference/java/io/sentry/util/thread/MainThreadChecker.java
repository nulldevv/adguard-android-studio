package io.sentry.util.thread;

/* JADX INFO: renamed from: io.sentry.util.thread.b, reason: use source file name */
/* JADX INFO: compiled from: MainThreadChecker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MainThreadChecker implements IMainThreadChecker {

    /* JADX INFO: renamed from: a */
    public static final long f16023a = Thread.currentThread().getId();

    /* JADX INFO: renamed from: b */
    public static final MainThreadChecker f16024b = new MainThreadChecker();

    /* JADX INFO: renamed from: b */
    public static MainThreadChecker m18590b() {
        return f16024b;
    }

    @Override // io.sentry.util.thread.IMainThreadChecker
    /* JADX INFO: renamed from: a */
    public boolean mo16812a() {
        return m18592d(Thread.currentThread());
    }

    /* JADX INFO: renamed from: c */
    public boolean m18591c(long j9) {
        return f16023a == j9;
    }

    /* JADX INFO: renamed from: d */
    public boolean m18592d(Thread thread) {
        return m18591c(thread.getId());
    }
}
