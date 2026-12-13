package io.sentry.android.core.internal.util;

import android.os.Looper;
import io.sentry.protocol.SentryThread;
import io.sentry.util.thread.IMainThreadChecker;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidMainThreadChecker.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidMainThreadChecker implements IMainThreadChecker {

    /* JADX INFO: renamed from: a */
    public static final AndroidMainThreadChecker f34568a = new AndroidMainThreadChecker();

    /* JADX INFO: renamed from: b */
    public static AndroidMainThreadChecker m30991b() {
        return f34568a;
    }

    @Override // io.sentry.util.thread.IMainThreadChecker
    /* JADX INFO: renamed from: a */
    public boolean mo30992a() {
        return m30995e(Thread.currentThread());
    }

    /* JADX INFO: renamed from: c */
    public boolean m30993c(long j10) {
        return Looper.getMainLooper().getThread().getId() == j10;
    }

    /* JADX INFO: renamed from: d */
    public boolean m30994d(SentryThread sentryThread) {
        Long lM32261l = sentryThread.m32261l();
        return lM32261l != null && m30993c(lM32261l.longValue());
    }

    /* JADX INFO: renamed from: e */
    public boolean m30995e(Thread thread) {
        return m30993c(thread.getId());
    }
}
