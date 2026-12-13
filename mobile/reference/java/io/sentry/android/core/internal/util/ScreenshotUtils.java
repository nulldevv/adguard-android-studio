package io.sentry.android.core.internal.util;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.p, reason: use source file name */
/* JADX INFO: compiled from: ScreenshotUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class ScreenshotUtils {
    /* JADX INFO: renamed from: c */
    public static boolean m31018c(Activity activity) {
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m31019d(AtomicBoolean atomicBoolean, CountDownLatch countDownLatch, int i10) {
        atomicBoolean.set(i10 == 0);
        countDownLatch.countDown();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m31020e(View view, Canvas canvas, ILogger iLogger, CountDownLatch countDownLatch) {
        try {
            view.draw(canvas);
        } catch (Throwable th) {
            try {
                iLogger.mo30036b(SentryLevel.ERROR, "Taking screenshot failed (view.draw).", th);
            } finally {
                countDownLatch.countDown();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
    
        if (r7 == false) goto L42;
     */
    @androidx.annotation.Nullable
    @android.annotation.SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] m31021f(android.app.Activity r11, io.sentry.util.thread.IMainThreadChecker r12, final io.sentry.ILogger r13, io.sentry.android.core.BuildInfoProvider r14) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.internal.util.ScreenshotUtils.m31021f(android.app.Activity, io.sentry.util.thread.a, io.sentry.ILogger, io.sentry.android.core.T):byte[]");
    }
}
