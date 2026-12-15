package lowered.io.sentry.android.ndk;

/** SentryNdk.java (io.sentry.android.ndk.SentryNdk) */
public final class SentryNdk {
    /** Ljava/util/concurrent/CountDownLatch; */
    public static Object loadLibraryLatch;

    /** initSentryNative(Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static native void initSentryNative(Object arg1);

    /** shutdown()V */
    public static native void shutdown();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.java.util.concurrent.CountDownLatch.$allocate();
        i1 = 1;
        ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
        api.io.sentry.android.ndk.SentryNdk.loadLibraryLatch = o0;
        o0 = api.java.lang.Thread.$allocate();
        o1 = api.io.sentry.android.ndk.g.$allocate();
        ((api.io.sentry.android.ndk.g) o1).$init();
        o2 = "SentryNdkLoadLibs";
        ((api.java.lang.Thread) o0).$init$2(o1, o2);
        ((api.java.lang.Thread) o0).start();
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()V */
    public static void a() throws Throwable {
        api.io.sentry.android.ndk.SentryNdk.lambda$static$0();
        return;
    }

    /** close()V */
    public static void close() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.io.sentry.android.ndk.SentryNdk.loadLibraryLatch;
                        o1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        l2 = 2000L;
                        i0 = ((api.java.util.concurrent.CountDownLatch) o0).await(l2, o1);
                        if (i0 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        api.io.sentry.android.ndk.SentryNdk.shutdown();
                        return;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 4; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = api.java.lang.IllegalStateException.$allocate();
                        o1 = "Timeout waiting for Sentry NDK library to load";
                        ((api.java.lang.IllegalStateException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = "Thread interrupted while waiting for NDK libs to be loaded";
                    ((api.java.lang.IllegalStateException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** init(Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void init(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getSdkVersion();
                    api.io.sentry.android.ndk.SentryNdkUtil.a(o0);
                case 1:
                    try {
                        o0 = api.io.sentry.android.ndk.SentryNdk.loadLibraryLatch;
                        o1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        l2 = 2000L;
                        i0 = ((api.java.util.concurrent.CountDownLatch) o0).await(l2, o1);
                        if (i0 == 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        api.io.sentry.android.ndk.SentryNdk.initSentryNative(arg1);
                        i0 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).isEnableScopeSync();
                        if (i0 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = api.io.sentry.android.ndk.NdkScopeObserver.$allocate();
                        ((api.io.sentry.android.ndk.NdkScopeObserver) o0).$init(arg1);
                        ((api.io.sentry.SentryOptions) arg1).addScopeObserver(o0);
                        block = 5; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.io.sentry.android.ndk.DebugImagesLoader.$allocate();
                        o1 = api.io.sentry.android.ndk.NativeModuleListLoader.$allocate();
                        ((api.io.sentry.android.ndk.NativeModuleListLoader) o1).$init();
                        ((api.io.sentry.android.ndk.DebugImagesLoader) o0).$init(arg1, o1);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg1).setDebugImagesLoader(o0);
                        return;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        o0 = "Timeout waiting for Sentry NDK library to load";
                        ((api.java.lang.IllegalStateException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Thread interrupted while waiting for NDK libs to be loaded";
                    ((api.java.lang.IllegalStateException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** lambda$static$0()V */
    public static void lambda$static$0() throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "log";
                        api.java.lang.System.loadLibrary(o0);
                        o0 = "sentry";
                        api.java.lang.System.loadLibrary(o0);
                        o0 = "sentry-android";
                        api.java.lang.System.loadLibrary(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    o0 = api.io.sentry.android.ndk.SentryNdk.loadLibraryLatch;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                    return;
            }
        }
    }
}
