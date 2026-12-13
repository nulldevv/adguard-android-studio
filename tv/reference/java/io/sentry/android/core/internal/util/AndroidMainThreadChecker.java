package io.sentry.android.core.internal.util;

import android.os.Looper;
import io.sentry.protocol.SentryThread;
import io.sentry.util.thread.IMainThreadChecker;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidMainThreadChecker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidMainThreadChecker implements IMainThreadChecker {

    /* JADX INFO: renamed from: a */
    public static final AndroidMainThreadChecker f14716a = new AndroidMainThreadChecker();

    /* JADX INFO: renamed from: b */
    public static AndroidMainThreadChecker m16811b() {
        return f14716a;
    }

    @Override // io.sentry.util.thread.IMainThreadChecker
    /* JADX INFO: renamed from: a */
    public boolean mo16812a() {
        return m16815e(Thread.currentThread());
    }

    /* JADX INFO: renamed from: c */
    public boolean m16813c(long j9) {
        return Looper.getMainLooper().getThread().getId() == j9;
    }

    /* JADX INFO: renamed from: d */
    public boolean m16814d(SentryThread sentryThread) {
        Long lM18081l = sentryThread.m18081l();
        return lM18081l != null && m16813c(lM18081l.longValue());
    }

    /* JADX INFO: renamed from: e */
    public boolean m16815e(Thread thread) {
        return m16813c(thread.getId());
    }
}
