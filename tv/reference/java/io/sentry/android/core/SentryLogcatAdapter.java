package io.sentry.android.core;

import android.util.Log;
import io.sentry.Breadcrumb;
import io.sentry.Sentry;
import io.sentry.SentryLevel;

/* JADX INFO: renamed from: io.sentry.android.core.w0, reason: use source file name */
/* JADX INFO: compiled from: SentryLogcatAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryLogcatAdapter {
    /* JADX INFO: renamed from: a */
    public static void m16943a(String str, SentryLevel sentryLevel, String str2) {
        m16944b(str, sentryLevel, str2, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m16944b(String str, SentryLevel sentryLevel, String str2, Throwable th) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.m17521m("Logcat");
        breadcrumb.m17524p(str2);
        breadcrumb.m17523o(sentryLevel);
        if (str != null) {
            breadcrumb.m17522n("tag", str);
        }
        if (th != null && th.getMessage() != null) {
            breadcrumb.m17522n("throwable", th.getMessage());
        }
        Sentry.m18151e(breadcrumb);
    }

    /* JADX INFO: renamed from: c */
    public static void m16945c(String str, SentryLevel sentryLevel, Throwable th) {
        m16944b(str, sentryLevel, null, th);
    }

    /* JADX INFO: renamed from: d */
    public static int m16946d(String str, String str2) {
        m16943a(str, SentryLevel.ERROR, str2);
        return Log.e(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static int m16947e(String str, String str2, Throwable th) {
        m16944b(str, SentryLevel.ERROR, str2, th);
        return Log.e(str, str2, th);
    }

    /* JADX INFO: renamed from: f */
    public static int m16948f(String str, String str2) {
        m16943a(str, SentryLevel.WARNING, str2);
        return Log.w(str, str2);
    }

    /* JADX INFO: renamed from: g */
    public static int m16949g(String str, String str2, Throwable th) {
        m16944b(str, SentryLevel.WARNING, str2, th);
        return Log.w(str, str2, th);
    }

    /* JADX INFO: renamed from: h */
    public static int m16950h(String str, Throwable th) {
        m16945c(str, SentryLevel.WARNING, th);
        return Log.w(str, th);
    }

    /* JADX INFO: renamed from: i */
    public static int m16951i(String str, Throwable th) {
        m16945c(str, SentryLevel.ERROR, th);
        return Log.wtf(str, th);
    }
}
