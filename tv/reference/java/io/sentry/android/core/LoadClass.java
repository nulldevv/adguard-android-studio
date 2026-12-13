package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

/* JADX INFO: renamed from: io.sentry.android.core.h0, reason: use source file name */
/* JADX INFO: compiled from: LoadClass.java */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadClass {
    /* JADX INFO: renamed from: a */
    public boolean m16744a(String str, ILogger iLogger) {
        return m16746c(str, iLogger) != null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m16745b(String str, SentryOptions sentryOptions) {
        return m16744a(str, sentryOptions != null ? sentryOptions.getLogger() : null);
    }

    /* JADX INFO: renamed from: c */
    public Class<?> m16746c(String str, ILogger iLogger) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e9) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo15856b(SentryLevel.DEBUG, "Class not available:" + str, e9);
            return null;
        } catch (UnsatisfiedLinkError e10) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo15856b(SentryLevel.ERROR, "Failed to load (UnsatisfiedLinkError) " + str, e10);
            return null;
        } catch (Throwable th) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo15856b(SentryLevel.ERROR, "Failed to initialize " + str, th);
            return null;
        }
    }
}
