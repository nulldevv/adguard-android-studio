package lowered.io.sentry.android.core.internal.util;

/** ScreenshotUtils.java (io.sentry.android.core.internal.util.p) */
public final class ScreenshotUtils {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/view/View;Landroid/graphics/Canvas;Lio/sentry/ILogger;Ljava/util/concurrent/CountDownLatch;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.io.sentry.android.core.internal.util.ScreenshotUtils.e(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/CountDownLatch;I)V */
    public static void b(Object arg1, Object arg2, int arg3) throws Throwable {
        api.io.sentry.android.core.internal.util.ScreenshotUtils.d(arg1, arg2, arg3);
        return;
    }

    /** c(Landroid/app/Activity;)Z */
    public static int c(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.app.Activity) arg1).isFinishing();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    iA0 = ((api.android.app.Activity) arg1).isDestroyed();
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** d(Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/CountDownLatch;I)V */
    public static void d(Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    arg3 = 1;
                    block = 3; continue;
                case 2:
                    arg3 = 0;
                    oA2 = null;
                case 3:
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).set(arg3);
                    ((api.java.util.concurrent.CountDownLatch) arg2).countDown();
                    return;
            }
        }
    }

    /** e(Landroid/view/View;Landroid/graphics/Canvas;Lio/sentry/ILogger;Ljava/util/concurrent/CountDownLatch;)V */
    public static void e(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.android.view.View) arg1).draw(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    ((api.java.util.concurrent.CountDownLatch) arg4).countDown();
                    block = 5; continue;
                case 2:
                    arg1 = caughtError;
                case 3:
                    try {
                        arg2 = api.io.sentry.SentryLevel.ERROR;
                        o0 = "Taking screenshot failed (view.draw).";
                        ((api.io.sentry.ILogger) arg3).b(arg2, o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    return;
                case 6:
                    arg1 = caughtError;
                    ((api.java.util.concurrent.CountDownLatch) arg4).countDown();
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Landroid/app/Activity;Lio/sentry/util/thread/a;Lio/sentry/ILogger;Lio/sentry/android/core/T;)[B */
    public static Object f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0, iA1 = 0, iA3 = 0;
        long l9 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.io.sentry.android.core.internal.util.ScreenshotUtils.c(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.SentryLevel.DEBUG;
                    arg2 = "Activity isn\'t valid, not taking screenshot.";
                    arg4 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg3).c(arg1, arg2, arg4);
                    return o1;
                case 2:
                    o0 = ((api.android.app.Activity) arg1).getWindow();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.io.sentry.SentryLevel.DEBUG;
                    arg2 = "Activity window is null, not taking screenshot.";
                    arg4 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg3).c(arg1, arg2, arg4);
                    return o1;
                case 4:
                    o3 = ((api.android.view.Window) o0).peekDecorView();
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.io.sentry.SentryLevel.DEBUG;
                    arg2 = "DecorView is null, not taking screenshot.";
                    arg4 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg3).c(arg1, arg2, arg4);
                    return o1;
                case 6:
                    o3 = ((api.android.view.View) o3).getRootView();
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.io.sentry.SentryLevel.DEBUG;
                    arg2 = "Root view is null, not taking screenshot.";
                    arg4 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg3).c(arg1, arg2, arg4);
                    return o1;
                case 8:
                    i4 = ((api.android.view.View) o3).getWidth();
                    if (i4 <= 0) { block = 51; continue; }
                case 9:
                    i4 = ((api.android.view.View) o3).getHeight();
                    if (i4 > 0) { block = 11; continue; }
                case 10:
                    block = 51; continue;
                case 11:
                    try {
                        o4 = api.java.io.ByteArrayOutputStream.$allocate();
                        ((api.java.io.ByteArrayOutputStream) o4).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 12:
                    try {
                        i5 = ((api.android.view.View) o3).getWidth();
                        i6 = ((api.android.view.View) o3).getHeight();
                        o7 = api.android.graphics.Bitmap$Config.ARGB_8888;
                        o5 = api.android.graphics.Bitmap.createBitmap(i5, i6, o7);
                        o6 = api.java.util.concurrent.CountDownLatch.$allocate();
                        i7 = 1;
                        ((api.java.util.concurrent.CountDownLatch) o6).$init(i7);
                        iA3 = ((api.io.sentry.android.core.BuildInfoProvider) arg4).d();
                        i8 = 26;
                        l9 = 1000L;
                        if (iA3 < i8) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 13:
                    try {
                        arg1 = api.android.os.HandlerThread.$allocate();
                        arg2 = "SentryScreenshot";
                        ((api.android.os.HandlerThread) arg1).$init(arg2);
                        ((api.java.lang.Thread) arg1).start();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 14:
                    try {
                        arg2 = api.android.os.Handler.$allocate();
                        arg4 = ((api.android.os.HandlerThread) arg1).getLooper();
                        ((api.android.os.Handler) arg2).$init(arg4);
                        arg4 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                        ((api.java.util.concurrent.atomic.AtomicBoolean) arg4).$init(i2);
                        o3 = api.io.sentry.android.core.internal.util.n.$allocate();
                        ((api.io.sentry.android.core.internal.util.n) o3).$init(arg4, o6);
                        api.android.view.PixelCopy.request(o0, o5, o3, arg2);
                        arg2 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        iA1 = ((api.java.util.concurrent.CountDownLatch) o6).await(l9, arg2);
                        if (iA1 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 15:
                    try {
                        iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) arg4).get();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 16:
                    if (iA1 == 0) { block = 19; continue; }
                case 17:
                    block = 20; continue;
                case 18:
                    arg2 = caughtError;
                    block = 24; continue;
                case 19:
                    i7 = i2;
                case 20:
                    try {
                        ((api.android.os.HandlerThread) arg1).quit();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 21:
                    if (i7 != 0) { block = 38; continue; }
                case 22:
                    block = 26; continue;
                case 23:
                    arg1 = caughtError;
                    block = 45; continue;
                case 24:
                    try {
                        arg4 = api.io.sentry.SentryLevel.ERROR;
                        o0 = "Taking screenshot using PixelCopy failed.";
                        ((api.io.sentry.ILogger) arg3).b(arg4, o0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 25:
                    try {
                        ((api.android.os.HandlerThread) arg1).quit();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 26:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o4).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 27:
                    return o1;
                case 28:
                    arg1 = caughtError;
                    block = 50; continue;
                case 29:
                    arg2 = caughtError;
                case 30:
                    try {
                        ((api.android.os.HandlerThread) arg1).quit();
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 31:
                    try {
                        arg4 = api.android.graphics.Canvas.$allocate();
                        ((api.android.graphics.Canvas) arg4).$init(o5);
                        iA1 = ((api.io.sentry.util.thread.IMainThreadChecker) arg2).a();
                        if (iA1 == 0) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 32:
                    try {
                        ((api.android.view.View) o3).draw(arg4);
                        ((api.java.util.concurrent.CountDownLatch) o6).countDown();
                        block = 34; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 33:
                    try {
                        arg2 = api.io.sentry.android.core.internal.util.o.$allocate();
                        ((api.io.sentry.android.core.internal.util.o) arg2).$init(o3, arg4, arg3, o6);
                        ((api.android.app.Activity) arg1).runOnUiThread(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 34:
                    try {
                        arg1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        iA0 = ((api.java.util.concurrent.CountDownLatch) o6).await(l9, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 35:
                    if (iA0 != 0) { block = 38; continue; }
                case 36:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o4).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 37:
                    return o1;
                case 38:
                    try {
                        arg1 = api.android.graphics.Bitmap$CompressFormat.PNG;
                        ((api.android.graphics.Bitmap) o5).compress(arg1, i2, o4);
                        iA0 = ((api.java.io.ByteArrayOutputStream) o4).size();
                        if (iA0 > 0) { block = 42; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 39:
                    try {
                        arg1 = api.io.sentry.SentryLevel.DEBUG;
                        arg2 = "Screenshot is 0 bytes, not attaching the image.";
                        arg4 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) arg3).c(arg1, arg2, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 40:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o4).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 41:
                    return o1;
                case 42:
                    try {
                        arg1 = ((api.java.io.ByteArrayOutputStream) o4).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 43:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o4).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 44:
                    return arg1;
                case 45:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o4).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 46:
                    block = 49; continue;
                case 47:
                    arg2 = caughtError;
                case 48:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 49:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 50:
                    arg2 = api.io.sentry.SentryLevel.ERROR;
                    arg4 = "Taking screenshot failed.";
                    ((api.io.sentry.ILogger) arg3).b(arg2, arg4, arg1);
                    return o1;
                case 51:
                    arg1 = api.io.sentry.SentryLevel.DEBUG;
                    arg2 = "View\'s width and height is zeroed, not taking screenshot.";
                    arg4 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg3).c(arg1, arg2, arg4);
                    return o1;
            }
        }
    }
}
