package io.sentry.util.thread;

/* JADX INFO: renamed from: io.sentry.util.thread.b, reason: use source file name */
/* JADX INFO: compiled from: MainThreadChecker.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MainThreadChecker implements IMainThreadChecker {

    /* JADX INFO: renamed from: a */
    public static final long f35875a = Thread.currentThread().getId();

    /* JADX INFO: renamed from: b */
    public static final MainThreadChecker f35876b = new MainThreadChecker();

    /* JADX INFO: renamed from: b */
    public static MainThreadChecker m32770b() {
        return f35876b;
    }

    @Override // io.sentry.util.thread.IMainThreadChecker
    /* JADX INFO: renamed from: a */
    public boolean mo30992a() {
        return m32772d(Thread.currentThread());
    }

    /* JADX INFO: renamed from: c */
    public boolean m32771c(long j10) {
        return f35875a == j10;
    }

    /* JADX INFO: renamed from: d */
    public boolean m32772d(Thread thread) {
        return m32771c(thread.getId());
    }
}
