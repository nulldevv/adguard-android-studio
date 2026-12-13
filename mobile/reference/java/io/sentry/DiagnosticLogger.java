package io.sentry;

import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.n, reason: use source file name */
/* JADX INFO: compiled from: DiagnosticLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DiagnosticLogger implements ILogger {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f35412a;

    /* JADX INFO: renamed from: b */
    public final ILogger f35413b;

    public DiagnosticLogger(SentryOptions sentryOptions, ILogger iLogger) {
        this.f35412a = (SentryOptions) Objects.m32754c(sentryOptions, "SentryOptions is required.");
        this.f35413b = iLogger;
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: a */
    public void mo30035a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
        if (this.f35413b == null || !mo30038d(sentryLevel)) {
            return;
        }
        this.f35413b.mo30035a(sentryLevel, th, str, objArr);
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: b */
    public void mo30036b(SentryLevel sentryLevel, String str, Throwable th) {
        if (this.f35413b == null || !mo30038d(sentryLevel)) {
            return;
        }
        this.f35413b.mo30036b(sentryLevel, str, th);
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo30037c(SentryLevel sentryLevel, String str, Object... objArr) {
        if (this.f35413b == null || !mo30038d(sentryLevel)) {
            return;
        }
        this.f35413b.mo30037c(sentryLevel, str, objArr);
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo30038d(SentryLevel sentryLevel) {
        return sentryLevel != null && this.f35412a.isDebug() && sentryLevel.ordinal() >= this.f35412a.getDiagnosticLevel().ordinal();
    }
}
