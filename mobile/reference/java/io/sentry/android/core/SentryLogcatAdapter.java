package io.sentry.android.core;

import android.util.Log;
import io.sentry.Breadcrumb;
import io.sentry.Sentry;
import io.sentry.SentryLevel;

/* JADX INFO: renamed from: io.sentry.android.core.w0, reason: use source file name */
/* JADX INFO: compiled from: SentryLogcatAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryLogcatAdapter {
    /* JADX INFO: renamed from: a */
    public static void m31122a(String str, SentryLevel sentryLevel, String str2) {
        m31123b(str, sentryLevel, str2, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m31123b(String str, SentryLevel sentryLevel, String str2, Throwable th) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.m31701m("Logcat");
        breadcrumb.m31704p(str2);
        breadcrumb.m31703o(sentryLevel);
        if (str != null) {
            breadcrumb.m31702n("tag", str);
        }
        if (th != null && th.getMessage() != null) {
            breadcrumb.m31702n("throwable", th.getMessage());
        }
        Sentry.m32331e(breadcrumb);
    }

    /* JADX INFO: renamed from: c */
    public static void m31124c(String str, SentryLevel sentryLevel, Throwable th) {
        m31123b(str, sentryLevel, null, th);
    }

    /* JADX INFO: renamed from: d */
    public static int m31125d(String str, String str2) {
        m31122a(str, SentryLevel.ERROR, str2);
        return Log.e(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static int m31126e(String str, String str2, Throwable th) {
        m31123b(str, SentryLevel.ERROR, str2, th);
        return Log.e(str, str2, th);
    }

    /* JADX INFO: renamed from: f */
    public static int m31127f(String str, String str2) {
        m31122a(str, SentryLevel.WARNING, str2);
        return Log.w(str, str2);
    }

    /* JADX INFO: renamed from: g */
    public static int m31128g(String str, String str2, Throwable th) {
        m31123b(str, SentryLevel.WARNING, str2, th);
        return Log.w(str, str2, th);
    }

    /* JADX INFO: renamed from: h */
    public static int m31129h(String str, Throwable th) {
        m31124c(str, SentryLevel.WARNING, th);
        return Log.w(str, th);
    }

    /* JADX INFO: renamed from: i */
    public static int m31130i(String str, Throwable th) {
        m31124c(str, SentryLevel.ERROR, th);
        return Log.wtf(str, th);
    }
}
