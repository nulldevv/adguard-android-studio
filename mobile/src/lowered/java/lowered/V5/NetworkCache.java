package lowered.V5;

/** NetworkCache.java (V5.g) */
public final class NetworkCache {
    /** LV5/e; */
    public Object a;

    /** <init>(LV5/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.V5.NetworkCache) self).a = arg1;
        return;
    }

    /** b(Ljava/lang/String;LV5/c;Z)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "lottie_cache_";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\\W+";
                    o2 = "";
                    arg1 = ((api.java.lang.String) arg1).replaceAll(o1, o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.V5.FileExtension) arg2).tempExtension();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.V5.FileExtension) arg2).extension;
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/String;)Landroid/util/Pair; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.V5.NetworkCache) self).c(arg1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    try {
                        o2 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o2).$init(o1);
                        o0 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o2, o1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    o2 = ((api.java.io.File) o1).getAbsolutePath();
                    o3 = ".zip";
                    i2 = ((api.java.lang.String) o2).endsWith(o3);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = api.V5.FileExtension.ZIP;
                    block = 8; continue;
                case 7:
                    o2 = api.V5.FileExtension.JSON;
                case 8:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Cache hit for ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = " at ";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.io.File) o1).getAbsolutePath();
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.Y5.Logger.a(arg1);
                    arg1 = api.android.util.Pair.$allocate();
                    ((api.android.util.Pair) arg1).$init(o2, o0);
                    return arg1;
                case 9:
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/io/File; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.V5.NetworkCache) self).d();
                    o2 = api.V5.FileExtension.JSON;
                    i3 = 0;
                    o3 = null;
                    o2 = api.V5.NetworkCache.b(arg1, o2, i3);
                    ((api.java.io.File) o0).$init(o1, o2);
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.V5.NetworkCache) self).d();
                    o2 = api.V5.FileExtension.ZIP;
                    arg1 = api.V5.NetworkCache.b(arg1, o2, i3);
                    ((api.java.io.File) o0).$init(o1, arg1);
                    iA1 = ((api.java.io.File) o0).exists();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** d()Ljava/io/File; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V5.NetworkCache) self).a;
                    o0 = ((api.V5.LottieNetworkCacheProvider) o0).b();
                    i1 = ((api.java.io.File) o0).isFile();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.io.File) o0).delete();
                case 2:
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.java.io.File) o0).mkdirs();
                case 4:
                    return o0;
            }
        }
    }

    /** e(Ljava/lang/String;LV5/c;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg1 = api.V5.NetworkCache.b(arg1, arg2, i0);
                    arg2 = api.java.io.File.$allocate();
                    o0 = ((api.V5.NetworkCache) self).d();
                    ((api.java.io.File) arg2).$init(o0, arg1);
                    arg1 = ((api.java.io.File) arg2).getAbsolutePath();
                    o0 = ".temp";
                    o1 = "";
                    arg1 = ((api.java.lang.String) arg1).replace(o0, o1);
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg1);
                    iA1 = ((api.java.io.File) arg2).renameTo(o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Copying temp file to real file (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.Y5.Logger.a(o1);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "Unable to rename cache file ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg2 = ((api.java.io.File) arg2).getAbsolutePath();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = " to ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.java.io.File) o0).getAbsolutePath();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ".";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.Y5.Logger.c(arg1);
                case 2:
                    return;
            }
        }
    }

    /** f(Ljava/lang/String;Ljava/io/InputStream;LV5/c;)Ljava/io/File; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg1 = api.V5.NetworkCache.b(arg1, arg3, i0);
                    arg3 = api.java.io.File.$allocate();
                    o0 = ((api.V5.NetworkCache) self).d();
                    ((api.java.io.File) arg3).$init(o0, arg1);
                case 1:
                    try {
                        arg1 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) arg1).$init(arg3);
                        arg1 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(arg1, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    i0 = 1024;
                case 3:
                    try {
                        o0 = new byte[i0];
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i1 = ((api.java.io.InputStream) arg2).read(o0);
                        i2 = -1;
                        if (i1 == i2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        i2 = 0;
                        o2 = null;
                        ((api.java.io.OutputStream) arg1).write(o0, i2, i1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg3 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        ((api.java.io.OutputStream) arg1).flush();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        ((api.java.io.OutputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    ((api.java.io.InputStream) arg2).close();
                    return arg3;
                case 10:
                    arg1 = caughtError;
                    block = 12; continue;
                case 11:
                    try {
                        ((api.java.io.OutputStream) arg1).close();
                        throw (Throwable) arg3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    ((api.java.io.InputStream) arg2).close();
                    throw (Throwable) arg1;
            }
        }
    }
}
