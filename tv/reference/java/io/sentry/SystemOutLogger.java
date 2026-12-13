package io.sentry;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: io.sentry.U2, reason: use source file name */
/* JADX INFO: compiled from: SystemOutLogger.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemOutLogger implements ILogger {
    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: a */
    public void mo15855a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
        if (th == null) {
            mo15857c(sentryLevel, str, objArr);
        } else {
            System.out.println(String.format("%s: %s \n %s\n%s", sentryLevel, String.format(str, objArr), th.toString(), m16199e(th)));
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: b */
    public void mo15856b(SentryLevel sentryLevel, String str, Throwable th) {
        if (th == null) {
            mo15857c(sentryLevel, str, new Object[0]);
        } else {
            System.out.println(String.format("%s: %s\n%s", sentryLevel, String.format(str, th.toString()), m16199e(th)));
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo15857c(SentryLevel sentryLevel, String str, Object... objArr) {
        System.out.println(String.format("%s: %s", sentryLevel, String.format(str, objArr)));
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo15858d(SentryLevel sentryLevel) {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final String m16199e(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
