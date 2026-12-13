package io.sentry;

/* JADX INFO: loaded from: classes3.dex */
public interface ILogger {
    /* JADX INFO: renamed from: a */
    void mo30035a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr);

    /* JADX INFO: renamed from: b */
    void mo30036b(SentryLevel sentryLevel, String str, Throwable th);

    /* JADX INFO: renamed from: c */
    void mo30037c(SentryLevel sentryLevel, String str, Object... objArr);

    /* JADX INFO: renamed from: d */
    boolean mo30038d(SentryLevel sentryLevel);
}
