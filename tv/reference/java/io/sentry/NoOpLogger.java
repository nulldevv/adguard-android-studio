package io.sentry;

/* JADX INFO: renamed from: io.sentry.A0, reason: use source file name */
/* JADX INFO: compiled from: NoOpLogger.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpLogger implements ILogger {

    /* JADX INFO: renamed from: a */
    public static final NoOpLogger f14064a = new NoOpLogger();

    /* JADX INFO: renamed from: e */
    public static NoOpLogger m15854e() {
        return f14064a;
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo15858d(SentryLevel sentryLevel) {
        return false;
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: b */
    public void mo15856b(SentryLevel sentryLevel, String str, Throwable th) {
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo15857c(SentryLevel sentryLevel, String str, Object... objArr) {
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: a */
    public void mo15855a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
    }
}
