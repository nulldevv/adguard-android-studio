package io.sentry.android.core;

/** ScreenshotEventProcessor.java */
public final class ScreenshotEventProcessor implements io.sentry.y {
    public final io.sentry.android.core.SentryAndroidOptions e;
    public final io.sentry.android.core.T i;
    public final io.sentry.android.core.internal.util.g j;

    public ScreenshotEventProcessor(io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions, io.sentry.android.core.T item) {
        Object object = io.sentry.util.p.c((Object) sentryAndroidOptions, "SentryAndroidOptions is required");
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions2 = (io.sentry.android.core.SentryAndroidOptions) object;
        this.e = sentryAndroidOptions2;
        Object object2 = io.sentry.util.p.c((Object) item, "BuildInfoProvider is required");
        io.sentry.android.core.T item2 = (io.sentry.android.core.T) object2;
        this.i = item2;
        io.sentry.transport.p item3 = io.sentry.android.core.internal.util.b.b();
        io.sentry.android.core.internal.util.g item4 = new io.sentry.android.core.internal.util.g(item3, 2000L, 3);
        this.j = item4;
        boolean flag = sentryAndroidOptions.isAttachScreenshot();
        if (!flag) {
            return;
        }
        io.sentry.util.k.a("Screenshot");
    }

    public io.sentry.a2 i(io.sentry.a2 item, io.sentry.C item2) {
        boolean flag = item.y0();
        if (flag) {
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.e;
            boolean flag2 = sentryAndroidOptions.isAttachScreenshot();
            if (flag2) {
                io.sentry.android.core.X item3 = io.sentry.android.core.X.c();
                android.app.Activity activity = item3.b();
                if (activity == null) {
                    return item;
                }
                boolean flag3 = io.sentry.util.j.i(item2);
                if (!flag3) {
                    io.sentry.android.core.internal.util.g item4 = this.j;
                    boolean flag4 = item4.a();
                    io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions2 = this.e;
                    sentryAndroidOptions2.getBeforeScreenshotCaptureCallback();
                    if (!flag4) {
                        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions3 = this.e;
                        io.sentry.util.thread.a item5 = ((io.sentry.q2) sentryAndroidOptions3).getMainThreadChecker();
                        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions4 = this.e;
                        io.sentry.ILogger iLogger = ((io.sentry.q2) sentryAndroidOptions4).getLogger();
                        io.sentry.android.core.T item6 = this.i;
                        byte[] array = io.sentry.android.core.internal.util.p.f(activity, item5, iLogger, item6);
                        if (array != null) {
                            io.sentry.b item7 = io.sentry.b.a(array);
                            item2.m(item7);
                            item2.k("android:activity", (Object) activity);
                            return item;
                        }
                        return item;
                    }
                    return item;
                }
                return item;
            }
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions5 = this.e;
            io.sentry.ILogger iLogger2 = ((io.sentry.q2) sentryAndroidOptions5).getLogger();
            io.sentry.h2 item8 = io.sentry.h2.DEBUG;
            Object[] array2 = new Object[0];
            iLogger2.c(item8, "attachScreenshot is disabled.", array2);
            return item;
        }
        return item;
    }

    public io.sentry.protocol.y m(io.sentry.protocol.y item, io.sentry.C item2) {
        return item;
    }
}
