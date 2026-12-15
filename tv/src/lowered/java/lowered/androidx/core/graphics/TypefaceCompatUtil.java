package lowered.androidx.core.graphics;

/** TypefaceCompatUtil.java (androidx.core.graphics.TypefaceCompatUtil) */
public final class TypefaceCompatUtil {
    public static final String CACHE_FILE_PREFIX = ".font";
    public static final String TAG = "TypefaceCompatUtil";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** closeQuietly(Ljava/io/Closeable;)V */
    public static void closeQuietly(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    try {
                        ((api.java.io.Closeable) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }

    /** copyToDirectBuffer(Landroid/content/Context;Landroid/content/res/Resources;I)Ljava/nio/ByteBuffer; */
    public static Object copyToDirectBuffer(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.graphics.TypefaceCompatUtil.getTempFile(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    try {
                        iA1 = api.androidx.core.graphics.TypefaceCompatUtil.copyToFile(arg1, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    ((api.java.io.File) arg1).delete();
                    return o0;
                case 5:
                    try {
                        arg2 = api.androidx.core.graphics.TypefaceCompatUtil.mmap(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    ((api.java.io.File) arg1).delete();
                    return arg2;
                case 7:
                    arg2 = caughtError;
                    ((api.java.io.File) arg1).delete();
                    throw (Throwable) arg2;
            }
        }
    }

    /** copyToFile(Ljava/io/File;Landroid/content/res/Resources;I)Z */
    public static int copyToFile(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg2 = ((api.android.content.res.Resources) arg2).openRawResource(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        iA0 = api.androidx.core.graphics.TypefaceCompatUtil.copyToFile(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.androidx.core.graphics.TypefaceCompatUtil.closeQuietly(arg2);
                    return iA0;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    iA1 = 0;
                    arg2 = null;
                case 5:
                    api.androidx.core.graphics.TypefaceCompatUtil.closeQuietly(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** copyToFile(Ljava/io/File;Ljava/io/InputStream;)Z */
    public static int copyToFile$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.StrictMode.allowThreadDiskWrites();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o3 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o3).$init(arg1, i1);
                        o2 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.b(o3, arg1, i1);
                        iA0 = 1024;
                        arg1 = new byte[iA0];
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.io.InputStream) arg2).read(arg1);
                        i4 = -1;
                        if (i3 == i4) { block = 7; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.java.io.FileOutputStream) o2).write(arg1, i1, i3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    arg1 = caughtError;
                    block = 10; continue;
                case 6:
                    arg1 = caughtError;
                    block = 8; continue;
                case 7:
                    api.androidx.core.graphics.TypefaceCompatUtil.closeQuietly(o2);
                    api.android.os.StrictMode.setThreadPolicy(o0);
                    iA0 = 1;
                    return iA0;
                case 8:
                    try {
                        arg2 = "TypefaceCompatUtil";
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Error copying resource contents to temp file: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.d(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    api.androidx.core.graphics.TypefaceCompatUtil.closeQuietly(o2);
                    api.android.os.StrictMode.setThreadPolicy(o0);
                    return i1;
                case 10:
                    api.androidx.core.graphics.TypefaceCompatUtil.closeQuietly(o2);
                    api.android.os.StrictMode.setThreadPolicy(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getTempFile(Landroid/content/Context;)Ljava/io/File; */
    public static Object getTempFile(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getCacheDir();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ".font";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = api.android.os.Process.myPid();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = "-";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i3 = api.android.os.Process.myTid();
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    i2 = 0;
                    o2 = null;
                case 3:
                    i3 = 100;
                    if (i2 >= i3) { block = 9; continue; }
                case 4:
                    o3 = api.java.io.File.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.io.File) o3).$init(arg1, o4);
                case 5:
                    try {
                        i4 = ((api.java.io.File) o3).createNewFile();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    return o3;
                case 8:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** mmap(Landroid/content/Context;Landroid/os/CancellationSignal;Landroid/net/Uri;)Ljava/nio/ByteBuffer; */
    public static Object mmap(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getContentResolver();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "r";
                        arg1 = ((api.android.content.ContentResolver) arg1).openFileDescriptor(arg3, o1, arg2);
                        if (arg1 != null) { block = 5; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 2:
                    try {
                        if (arg1 == null) { block = 4; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 3:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 4:
                    return o0;
                case 5:
                    try {
                        arg2 = api.java.io.FileInputStream.$allocate();
                        arg3 = ((api.android.os.ParcelFileDescriptor) arg1).getFileDescriptor();
                        ((api.java.io.FileInputStream) arg2).$init$3(arg3);
                        arg2 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.b(arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.java.io.FileInputStream) arg2).getChannel();
                        l5 = ((api.java.nio.channels.FileChannel) o1).size();
                        o2 = api.java.nio.channels.FileChannel$MapMode.READ_ONLY;
                        l3 = 0L;
                        arg3 = ((api.java.nio.channels.FileChannel) o1).map(o2, l3, l5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        ((api.java.io.FileInputStream) arg2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 9:
                    return arg3;
                case 10:
                    arg2 = caughtError;
                    block = 17; continue;
                case 11:
                    arg3 = caughtError;
                case 12:
                    try {
                        ((api.java.io.FileInputStream) arg2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 16; continue;
                case 14:
                    arg2 = caughtError;
                case 15:
                    try {
                        ((api.java.lang.Throwable) arg3).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) arg3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 21; continue;
                case 19:
                    arg1 = caughtError;
                case 20:
                    try {
                        ((api.java.lang.Throwable) arg2).addSuppressed(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    try {
                        throw (Throwable) arg2;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    return o0;
            }
        }
    }

    /** mmap(Ljava/io/File;)Ljava/nio/ByteBuffer; */
    public static Object mmap$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        long l2 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o0).$init(arg1);
                        arg1 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o0, arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.java.io.FileInputStream) arg1).getChannel();
                        l4 = ((api.java.nio.channels.FileChannel) o0).size();
                        o1 = api.java.nio.channels.FileChannel$MapMode.READ_ONLY;
                        l2 = 0L;
                        o0 = ((api.java.nio.channels.FileChannel) o0).map(o1, l2, l4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.FileInputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    o0 = caughtError;
                case 5:
                    try {
                        ((api.java.io.FileInputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    arg1 = caughtError;
                case 8:
                    try {
                        ((api.java.lang.Throwable) o0).addSuppressed(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        throw (Throwable) o0;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** readFontInfoIntoByteBuffer(Landroid/content/Context;[Landroidx/core/provider/FontsContractCompat$FontInfo;Landroid/os/CancellationSignal;)Ljava/util/Map; */
    public static Object readFontInfoIntoByteBuffer(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 8; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i2];
                    i4 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o3).getResultCode();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o3 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o3).getUri();
                    i4 = ((api.java.util.HashMap) o0).containsKey(o3);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o4 = api.androidx.core.graphics.TypefaceCompatUtil.mmap(arg1, arg3, o3);
                    ((api.java.util.HashMap) o0).put(o3, o4);
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    arg1 = api.java.util.Collections.unmodifiableMap(o0);
                    return arg1;
            }
        }
    }
}
