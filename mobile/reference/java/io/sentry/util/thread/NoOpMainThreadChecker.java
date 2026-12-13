package io.sentry.util.thread;

/* JADX INFO: renamed from: io.sentry.util.thread.c, reason: use source file name */
/* JADX INFO: compiled from: NoOpMainThreadChecker.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpMainThreadChecker implements IMainThreadChecker {

    /* JADX INFO: renamed from: a */
    public static final NoOpMainThreadChecker f35877a = new NoOpMainThreadChecker();

    /* JADX INFO: renamed from: b */
    public static NoOpMainThreadChecker m32773b() {
        return f35877a;
    }

    @Override // io.sentry.util.thread.IMainThreadChecker
    /* JADX INFO: renamed from: a */
    public boolean mo30992a() {
        return false;
    }
}
