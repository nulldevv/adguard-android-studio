package io.sentry;

import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.n, reason: use source file name */
/* JADX INFO: compiled from: DiagnosticLogger.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DiagnosticLogger implements ILogger {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f15560a;

    /* JADX INFO: renamed from: b */
    public final ILogger f15561b;

    public DiagnosticLogger(SentryOptions sentryOptions, ILogger iLogger) {
        this.f15560a = (SentryOptions) Objects.m18574c(sentryOptions, "SentryOptions is required.");
        this.f15561b = iLogger;
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: a */
    public void mo15855a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
        if (this.f15561b == null || !mo15858d(sentryLevel)) {
            return;
        }
        this.f15561b.mo15855a(sentryLevel, th, str, objArr);
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: b */
    public void mo15856b(SentryLevel sentryLevel, String str, Throwable th) {
        if (this.f15561b == null || !mo15858d(sentryLevel)) {
            return;
        }
        this.f15561b.mo15856b(sentryLevel, str, th);
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo15857c(SentryLevel sentryLevel, String str, Object... objArr) {
        if (this.f15561b == null || !mo15858d(sentryLevel)) {
            return;
        }
        this.f15561b.mo15857c(sentryLevel, str, objArr);
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo15858d(SentryLevel sentryLevel) {
        return sentryLevel != null && this.f15560a.isDebug() && sentryLevel.ordinal() >= this.f15560a.getDiagnosticLevel().ordinal();
    }
}
