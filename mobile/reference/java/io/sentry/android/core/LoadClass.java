package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

/* JADX INFO: renamed from: io.sentry.android.core.h0, reason: use source file name */
/* JADX INFO: compiled from: LoadClass.java */
/* JADX INFO: loaded from: classes3.dex */
public final class LoadClass {
    /* JADX INFO: renamed from: a */
    public boolean m30924a(String str, ILogger iLogger) {
        return m30926c(str, iLogger) != null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m30925b(String str, SentryOptions sentryOptions) {
        return m30924a(str, sentryOptions != null ? sentryOptions.getLogger() : null);
    }

    /* JADX INFO: renamed from: c */
    public Class<?> m30926c(String str, ILogger iLogger) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo30036b(SentryLevel.DEBUG, "Class not available:" + str, e10);
            return null;
        } catch (UnsatisfiedLinkError e11) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo30036b(SentryLevel.ERROR, "Failed to load (UnsatisfiedLinkError) " + str, e11);
            return null;
        } catch (Throwable th) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo30036b(SentryLevel.ERROR, "Failed to initialize " + str, th);
            return null;
        }
    }
}
