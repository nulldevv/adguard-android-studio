package io.sentry;

/* JADX INFO: renamed from: io.sentry.A0, reason: use source file name */
/* JADX INFO: compiled from: NoOpLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpLogger implements ILogger {

    /* JADX INFO: renamed from: a */
    public static final NoOpLogger f33916a = new NoOpLogger();

    /* JADX INFO: renamed from: e */
    public static NoOpLogger m30034e() {
        return f33916a;
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo30038d(SentryLevel sentryLevel) {
        return false;
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: b */
    public void mo30036b(SentryLevel sentryLevel, String str, Throwable th) {
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo30037c(SentryLevel sentryLevel, String str, Object... objArr) {
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: a */
    public void mo30035a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
    }
}
