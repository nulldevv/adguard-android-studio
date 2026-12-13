package io.sentry.util;

import io.sentry.ILogger;
import io.sentry.SentryLevel;

/* JADX INFO: renamed from: io.sentry.util.n, reason: use source file name */
/* JADX INFO: compiled from: LogUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class LogUtils {
    /* JADX INFO: renamed from: a */
    public static void m32745a(Class<?> cls, Object obj, ILogger iLogger) {
        iLogger.mo30037c(SentryLevel.DEBUG, "%s is not %s", obj != null ? obj.getClass().getCanonicalName() : "Hint", cls.getCanonicalName());
    }
}
