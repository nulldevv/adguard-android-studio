package io.sentry.util.thread;

/* JADX INFO: renamed from: io.sentry.util.thread.c, reason: use source file name */
/* JADX INFO: compiled from: NoOpMainThreadChecker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpMainThreadChecker implements IMainThreadChecker {

    /* JADX INFO: renamed from: a */
    public static final NoOpMainThreadChecker f16025a = new NoOpMainThreadChecker();

    /* JADX INFO: renamed from: b */
    public static NoOpMainThreadChecker m18593b() {
        return f16025a;
    }

    @Override // io.sentry.util.thread.IMainThreadChecker
    /* JADX INFO: renamed from: a */
    public boolean mo16812a() {
        return false;
    }
}
