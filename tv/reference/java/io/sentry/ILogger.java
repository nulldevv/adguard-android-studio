package io.sentry;

/* JADX INFO: loaded from: classes2.dex */
public interface ILogger {
    /* JADX INFO: renamed from: a */
    void mo15855a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr);

    /* JADX INFO: renamed from: b */
    void mo15856b(SentryLevel sentryLevel, String str, Throwable th);

    /* JADX INFO: renamed from: c */
    void mo15857c(SentryLevel sentryLevel, String str, Object... objArr);

    /* JADX INFO: renamed from: d */
    boolean mo15858d(SentryLevel sentryLevel);
}
