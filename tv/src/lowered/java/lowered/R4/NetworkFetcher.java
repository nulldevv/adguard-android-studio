package lowered.R4;

/** NetworkFetcher.java (R4.h) */
public final class NetworkFetcher {
    /** LR4/g; */
    public Object a;
    /** LR4/f; */
    public Object b;

    /** <init>(LR4/g;LR4/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.R4.NetworkFetcher) self).a = arg1;
        ((api.R4.NetworkFetcher) self).b = arg2;
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/h; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg2 = ((api.R4.NetworkFetcher) self).a;
                    arg2 = ((api.R4.NetworkCache) arg2).a(arg1);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o1 = ((api.android.util.Pair) arg2).first;
                    o1 = bridge.Runtime.cast(o1, api.R4.FileExtension.class);
                    arg2 = ((api.android.util.Pair) arg2).second;
                    arg2 = bridge.Runtime.cast(arg2, api.java.io.InputStream.class);
                    o2 = api.R4.FileExtension.ZIP;
                    if (o1 != o2) { block = 6; continue; }
                case 5:
                    o1 = api.java.util.zip.ZipInputStream.$allocate();
                    ((api.java.util.zip.ZipInputStream) o1).$init(arg2);
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.y(o1, arg1);
                    block = 7; continue;
                case 6:
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.o(arg2, arg1);
                case 7:
                    arg2 = ((api.com.airbnb.lottie.LottieResult) arg1).b();
                    if (arg2 == null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.airbnb.lottie.LottieResult) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.com.airbnb.lottie.LottieComposition.class);
                    return arg1;
                case 9:
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "LottieFetchResult close failed ";
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fetching ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.U4.Logger.a(o1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.R4.NetworkFetcher) self).b;
                        o1 = ((api.R4.LottieNetworkFetcher) o2).a(arg1);
                        i2 = ((api.R4.LottieFetchResult) o1).u0();
                        if (i2 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.R4.LottieFetchResult) o1).h0();
                        o3 = ((api.R4.LottieFetchResult) o1).a0();
                        arg1 = ((api.R4.NetworkFetcher) self).d(arg1, o2, o3, arg2);
                        arg2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg2).$init();
                        o2 = "Completed fetch from network. Success: ";
                        ((api.java.lang.StringBuilder) arg2).append(o2);
                        o2 = ((api.com.airbnb.lottie.LottieResult) arg1).b();
                        if (o2 == null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        i2 = 1;
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        ((api.java.lang.StringBuilder) arg2).append$3(i2);
                        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                        api.U4.Logger.a(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        ((api.java.io.Closeable) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg2 = caughtError;
                    api.U4.Logger.d(o0, arg2);
                case 9:
                    return arg1;
                case 10:
                    arg1 = caughtError;
                    block = 23; continue;
                case 11:
                    arg1 = caughtError;
                    block = 17; continue;
                case 12:
                    try {
                        arg1 = api.com.airbnb.lottie.LottieResult.$allocate();
                        arg2 = api.java.lang.IllegalArgumentException.$allocate();
                        o2 = ((api.R4.LottieFetchResult) o1).c0();
                        ((api.java.lang.IllegalArgumentException) arg2).$init(o2);
                        ((api.com.airbnb.lottie.LottieResult) arg1).$init(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        ((api.java.io.Closeable) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    arg2 = caughtError;
                    api.U4.Logger.d(o0, arg2);
                case 16:
                    return arg1;
                case 17:
                    try {
                        arg2 = api.com.airbnb.lottie.LottieResult.$allocate();
                        ((api.com.airbnb.lottie.LottieResult) arg2).$init(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    if (o1 == null) { block = 22; continue; }
                case 19:
                    try {
                        ((api.java.io.Closeable) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    block = 22; continue;
                case 21:
                    arg1 = caughtError;
                    api.U4.Logger.d(o0, arg1);
                case 22:
                    return arg2;
                case 23:
                    if (o1 == null) { block = 27; continue; }
                case 24:
                    try {
                        ((api.java.io.Closeable) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 27; continue;
                case 26:
                    arg2 = caughtError;
                    api.U4.Logger.d(o0, arg2);
                case 27:
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R4.NetworkFetcher) self).a(arg1, arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.airbnb.lottie.LottieResult.$allocate();
                    ((api.com.airbnb.lottie.LottieResult) arg1).$init$2(o0);
                    return arg1;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Animation for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = " not found in cache. Fetching from network.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.U4.Logger.a(o0);
                    arg1 = ((api.R4.NetworkFetcher) self).b(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/io/InputStream;Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object d(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = "application/json";
                case 2:
                    o0 = "application/zip";
                    i0 = ((api.java.lang.String) arg3).contains(o0);
                    if (i0 != 0) { block = 8; continue; }
                case 3:
                    o0 = "application/x-zip";
                    i0 = ((api.java.lang.String) arg3).contains(o0);
                    if (i0 != 0) { block = 8; continue; }
                case 4:
                    o0 = "application/x-zip-compressed";
                    iA3 = ((api.java.lang.String) arg3).contains(o0);
                    if (iA3 != 0) { block = 8; continue; }
                case 5:
                    arg3 = "\\?";
                    arg3 = ((api.java.lang.String) arg1).split(arg3);
                    i0 = 0;
                    o0 = null;
                    arg3 = ((Object[]) arg3)[i0];
                    o0 = ".lottie";
                    iA3 = ((api.java.lang.String) arg3).endsWith(o0);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg3 = "Received json response.";
                    api.U4.Logger.a(arg3);
                    arg3 = api.R4.FileExtension.JSON;
                    arg2 = ((api.R4.NetworkFetcher) self).e(arg1, arg2, arg4);
                    block = 9; continue;
                case 8:
                    arg3 = "Handling zip response.";
                    api.U4.Logger.a(arg3);
                    arg3 = api.R4.FileExtension.ZIP;
                    arg2 = ((api.R4.NetworkFetcher) self).f(arg1, arg2, arg4);
                case 9:
                    if (arg4 == null) { block = 12; continue; }
                case 10:
                    arg4 = ((api.com.airbnb.lottie.LottieResult) arg2).b();
                    if (arg4 == null) { block = 12; continue; }
                case 11:
                    arg4 = ((api.R4.NetworkFetcher) self).a;
                    ((api.R4.NetworkCache) arg4).e(arg1, arg3);
                case 12:
                    return arg2;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/io/InputStream;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.o(arg2, arg1);
                    return arg1;
                case 2:
                    arg3 = ((api.R4.NetworkFetcher) self).a;
                    o0 = api.R4.FileExtension.JSON;
                    arg2 = ((api.R4.NetworkCache) arg3).f(arg1, arg2, o0);
                    arg3 = api.java.io.FileInputStream.$allocate();
                    arg2 = ((api.java.io.File) arg2).getAbsolutePath();
                    ((api.java.io.FileInputStream) arg3).$init$2(arg2);
                    arg2 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.c(arg3, arg2);
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.o(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/String;Ljava/io/InputStream;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.zip.ZipInputStream.$allocate();
                    ((api.java.util.zip.ZipInputStream) arg1).$init(arg2);
                    iA2 = 0;
                    arg2 = null;
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.y(arg1, arg2);
                    return arg1;
                case 2:
                    arg3 = ((api.R4.NetworkFetcher) self).a;
                    o0 = api.R4.FileExtension.ZIP;
                    arg2 = ((api.R4.NetworkCache) arg3).f(arg1, arg2, o0);
                    arg3 = api.java.util.zip.ZipInputStream.$allocate();
                    o0 = api.java.io.FileInputStream.$allocate();
                    ((api.java.io.FileInputStream) o0).$init(arg2);
                    arg2 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o0, arg2);
                    ((api.java.util.zip.ZipInputStream) arg3).$init(arg2);
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.y(arg3, arg1);
                    return arg1;
            }
        }
    }
}
