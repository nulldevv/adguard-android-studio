package lowered.u3;

/** AndroidZipperImpl.kt (u3.e) */
public final class AndroidZipperImpl {
    /** Lu3/e$a; */
    public static Object c;
    /** LF2/n; */
    public static Object d;
    /** Lo3/a; */
    public Object fileSystemAdapter;
    /** Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative; */
    public Object zipperNative;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.u3.AndroidZipperImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.u3.AndroidZipperImpl$a) o0).$init(o1);
        api.u3.AndroidZipperImpl.c = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.u3.AndroidZipperImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.u3.AndroidZipperImpl.d = o0;
        return;
    }

    /** <init>(Lo3/a;)V */
    public static void initialize(Object self, Object fileSystemAdapter) throws Throwable {
        Object o0 = null;
        o0 = "fileSystemAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fileSystemAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.u3.AndroidZipperImpl) self).fileSystemAdapter = fileSystemAdapter;
        fileSystemAdapter = api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative.$allocate();
        ((api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative) fileSystemAdapter).$init();
        ((api.u3.AndroidZipperImpl) self).zipperNative = fileSystemAdapter;
        return;
    }

    /** c(Lkotlin/jvm/functions/Function1;D)V */
    public static void c(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        api.u3.AndroidZipperImpl.i(arg1, Double.longBitsToDouble(bits1));
        return;
    }

    /** i(Lkotlin/jvm/functions/Function1;D)V */
    public static void i(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, oA1 = null;
        o0 = "$callback";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits1));
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(oA1);
        return;
    }

    /** a(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lu3/f;Lkotlin/jvm/functions/Function1;)Z */
    public static int a(Object self, Object directoryPath, Object destination, Object pathInZip, Object compression, Object onProgress) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "directoryPath";
        api.kotlin.jvm.internal.Intrinsics.f(directoryPath, o0);
        o0 = "destination";
        api.kotlin.jvm.internal.Intrinsics.f(destination, o0);
        o0 = "pathInZip";
        api.kotlin.jvm.internal.Intrinsics.f(pathInZip, o0);
        o0 = "compression";
        api.kotlin.jvm.internal.Intrinsics.f(compression, o0);
        o0 = api.u3.Zippable$a.$allocate();
        ((api.u3.Zippable$a) o0).$init(directoryPath, pathInZip);
        directoryPath = api.n6.q.e(o0);
        iA1 = ((api.u3.AndroidZipperImpl) self).b(directoryPath, destination, compression, onProgress);
        return iA1;
    }

    /** b(Ljava/util/List;Landroid/net/Uri;Lu3/f;Lkotlin/jvm/functions/Function1;)Z */
    public static int b(Object self, Object zippables, Object destination, Object compression, Object onProgress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "zippables";
                    api.kotlin.jvm.internal.Intrinsics.f(zippables, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.f(destination, o0);
                    o0 = "compression";
                    api.kotlin.jvm.internal.Intrinsics.f(compression, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        zippables = ((api.u3.AndroidZipperImpl) self).e(zippables);
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        zippables = ((api.java.lang.Iterable) zippables).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) zippables).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) zippables).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.u3.Zippable.class);
                        o4 = api.u3.ZippableValidator.a;
                        o3 = ((api.u3.Zippable) o3).a();
                        i3 = ((api.u3.ZippableValidator) o4).a(o3);
                        if (i3 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.java.util.Collection) o1).add(o2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        zippables = caughtError;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        iA1 = ((api.java.util.List) o1).isEmpty();
                        if (iA1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        zippables = api.u3.AndroidZipperImpl.d;
                        compression = "ZIP operation failed: No files to zip";
                        ((api.F2.Logger) zippables).warn(compression);
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        zippables = ((api.u3.AndroidZipperImpl) self).fileSystemAdapter;
                        zippables = ((api.o3.FileSystemAdapter) zippables).s(destination);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    if (zippables == null) { block = 26; continue; }
                case 10:
                    try {
                        o2 = api.java.util.ArrayList.$allocate();
                        i3 = 10;
                        i3 = api.n6.q.x(o1, i3);
                        ((api.java.util.ArrayList) o2).$init(i3);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.u3.Zippable.class);
                        o3 = ((api.u3.AndroidZipperImpl) self).h(o3);
                        ((api.java.util.Collection) o2).add(o3);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        compression = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        o1 = new api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry[i0];
                        o1 = ((api.java.util.Collection) o2).toArray(o1);
                        o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry[].class);
                        o2 = api.u3.ZipStreamWriteCallback.$allocate();
                        ((api.u3.ZipStreamWriteCallback) o2).$init(zippables);
                        i3 = 0;
                        o3 = null;
                        if (onProgress == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        o4 = api.u3.d.$allocate();
                        ((api.u3.d) o4).$init(onProgress);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        o4 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        onProgress = ((api.u3.AndroidZipperImpl) self).zipperNative;
                        iA3 = ((api.u3.AndroidZipperImpl) self).g(compression);
                        iA3 = ((api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative) onProgress).a(o1, iA3, o2, o4);
                        onProgress = "ZIP (URI)";
                        l1 = ((api.u3.ZipStreamWriteCallback) o2).a();
                        o1 = api.java.lang.Long.valueOf(l1);
                        ((api.u3.AndroidZipperImpl) self).f(onProgress, iA3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    if (iA3 != 0) { block = 20; continue; }
                case 19:
                    iA3 = 1;
                    block = 21; continue;
                case 20:
                    iA3 = i0;
                case 21:
                    try {
                        api.y6.Closeable.a(zippables, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    i0 = iA3;
                    block = 29; continue;
                case 23:
                    try {
                        throw (Throwable) compression;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    onProgress = caughtError;
                case 25:
                    try {
                        api.y6.Closeable.a(zippables, compression);
                        throw (Throwable) onProgress;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 26:
                    try {
                        zippables = api.u3.AndroidZipperImpl.d;
                        compression = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) compression).$init();
                        onProgress = "Failed to create output stream for URI: ";
                        ((api.java.lang.StringBuilder) compression).append(onProgress);
                        ((api.java.lang.StringBuilder) compression).append$2(destination);
                        compression = ((api.java.lang.StringBuilder) compression).$toString();
                        ((api.F2.Logger) zippables).error(compression);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 27:
                    return i0;
                case 28:
                    compression = api.u3.AndroidZipperImpl.d;
                    onProgress = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) onProgress).$init();
                    o1 = "Failed to create ZIP archive with URI: ";
                    ((api.java.lang.StringBuilder) onProgress).append(o1);
                    ((api.java.lang.StringBuilder) onProgress).append$2(destination);
                    destination = ((api.java.lang.StringBuilder) onProgress).$toString();
                    ((api.F2.Logger) compression).error(destination, zippables);
                case 29:
                    return i0;
            }
        }
    }

    /** d(Lo3/c;Ljava/lang/String;)Ljava/util/List; */
    public static Object d(Object self, Object directoryUrl, Object basePathInZip) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 1:
                    try {
                        o1 = ((api.u3.AndroidZipperImpl) self).fileSystemAdapter;
                        o1 = ((api.o3.FileSystemAdapter) o1).c(directoryUrl);
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.o3.Url.class);
                        o3 = ((api.o3.Url) o2).c();
                        i4 = api.V7.o.y(o3);
                        i4 = i4 ^ 1;
                        if (i4 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 5:
                    try {
                        i3 = 0;
                        o3 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 6:
                    try {
                        if (o3 != null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 7:
                    try {
                        block = 2; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.java.lang.CharSequence) basePathInZip).length();
                        if (i4 != 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    try {
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 10:
                    try {
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(basePathInZip);
                        o5 = "/";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        o4 = api.u3.ZippableValidator.a;
                        i4 = ((api.u3.ZippableValidator) o4).a(o3);
                        if (i4 != 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        o2 = api.u3.AndroidZipperImpl.d;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Skipping unsafe path: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.F2.Logger) o2).warn(o3);
                        block = 2; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        basePathInZip = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        o4 = ((api.u3.AndroidZipperImpl) self).fileSystemAdapter;
                        i4 = ((api.o3.FileSystemAdapter) o4).t(o2);
                        if (i4 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        o2 = ((api.u3.AndroidZipperImpl) self).d(o2, o3);
                        ((api.java.util.List) o0).addAll(o2);
                        block = 2; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        o4 = ((api.u3.AndroidZipperImpl) self).fileSystemAdapter;
                        l4 = ((api.o3.FileSystemAdapter) o4).k(o2);
                        l6 = 0L;
                        i4 = Long.compare(l4, l6);
                        if (i4 < 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        o4 = api.u3.Zippable$b.$allocate();
                        o2 = ((api.o3.Url) o2).a();
                        ((api.u3.Zippable$b) o4).$init(o2, o3);
                        ((api.java.util.List) o0).add(o4);
                        block = 2; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    try {
                        o3 = api.u3.AndroidZipperImpl.d;
                        o2 = ((api.o3.Url) o2).a();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Skipping inaccessible file: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.F2.Logger) o3).warn(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 19:
                    block = 2; continue;
                case 20:
                    o1 = api.u3.AndroidZipperImpl.d;
                    directoryUrl = ((api.o3.Url) directoryUrl).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error processing directory: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(directoryUrl);
                    directoryUrl = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).error(directoryUrl, basePathInZip);
                case 21:
                    return o0;
            }
        }
    }

    /** e(Ljava/util/List;)Ljava/util/List; */
    public static Object e(Object self, Object zippables) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    zippables = ((api.java.lang.Iterable) zippables).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) zippables).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) zippables).next();
                    o1 = bridge.Runtime.cast(o1, api.u3.Zippable.class);
                    i2 = (o1 instanceof api.u3.Zippable$b ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 4:
                    i2 = (o1 instanceof api.u3.Zippable$c ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 6:
                    i2 = (o1 instanceof api.u3.Zippable$a ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 7:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.u3.Zippable$a.class);
                    o3 = ((api.u3.Zippable$a) o2).b();
                    i3 = api.V7.o.y(o3);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o1 = api.u3.AndroidZipperImpl.d;
                    o2 = "Skipping directory with empty path";
                    ((api.F2.Logger) o1).warn(o2);
                    block = 1; continue;
                case 9:
                    o3 = ((api.u3.AndroidZipperImpl) self).fileSystemAdapter;
                    o4 = ((api.u3.Zippable$a) o2).b();
                    o3 = ((api.o3.FileSystemAdapter) o3).j(o4);
                    o4 = ((api.u3.AndroidZipperImpl) self).fileSystemAdapter;
                    i4 = ((api.o3.FileSystemAdapter) o4).r(o3);
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    o1 = api.u3.AndroidZipperImpl.d;
                    o2 = ((api.u3.Zippable$a) o2).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Skipping non-existent directory: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).warn(o2);
                    block = 1; continue;
                case 11:
                    o4 = ((api.u3.AndroidZipperImpl) self).fileSystemAdapter;
                    i4 = ((api.o3.FileSystemAdapter) o4).t(o3);
                    if (i4 != 0) { block = 13; continue; }
                case 12:
                    o1 = api.u3.AndroidZipperImpl.d;
                    o2 = ((api.u3.Zippable$a) o2).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Skipping non-directory: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).warn(o2);
                    block = 1; continue;
                case 13:
                    o1 = ((api.u3.Zippable) o1).a();
                    o1 = ((api.u3.AndroidZipperImpl) self).d(o3, o1);
                    ((api.java.util.List) o0).addAll(o1);
                    block = 1; continue;
                case 14:
                    return o0;
            }
        }
    }

    /** f(Ljava/lang/String;ILjava/lang/Long;)V */
    public static void f(Object self, Object operation, int arg2, Object bytesWritten) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 8; continue; }
                case 1:
                    iA3 = 2;
                    if (arg2 == iA3) { block = 7; continue; }
                case 2:
                    iA3 = 4;
                    if (arg2 == iA3) { block = 6; continue; }
                case 3:
                    iA3 = 99;
                    if (arg2 == iA3) { block = 5; continue; }
                case 4:
                    bytesWritten = api.u3.AndroidZipperImpl.d;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(operation);
                    operation = " failed: Unexpected error code ";
                    ((api.java.lang.StringBuilder) o0).append(operation);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    operation = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) bytesWritten).error(operation);
                    block = 12; continue;
                case 5:
                    oA2 = api.u3.AndroidZipperImpl.d;
                    bytesWritten = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) bytesWritten).$init();
                    ((api.java.lang.StringBuilder) bytesWritten).append(operation);
                    operation = " failed: Unknown error";
                    ((api.java.lang.StringBuilder) bytesWritten).append(operation);
                    operation = ((api.java.lang.StringBuilder) bytesWritten).$toString();
                    ((api.F2.Logger) oA2).error(operation);
                    block = 12; continue;
                case 6:
                    oA2 = api.u3.AndroidZipperImpl.d;
                    bytesWritten = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) bytesWritten).$init();
                    ((api.java.lang.StringBuilder) bytesWritten).append(operation);
                    operation = " failed: Invalid input";
                    ((api.java.lang.StringBuilder) bytesWritten).append(operation);
                    operation = ((api.java.lang.StringBuilder) bytesWritten).$toString();
                    ((api.F2.Logger) oA2).error(operation);
                    block = 12; continue;
                case 7:
                    oA2 = api.u3.AndroidZipperImpl.d;
                    bytesWritten = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) bytesWritten).$init();
                    ((api.java.lang.StringBuilder) bytesWritten).append(operation);
                    operation = " failed: Write failed";
                    ((api.java.lang.StringBuilder) bytesWritten).append(operation);
                    operation = ((api.java.lang.StringBuilder) bytesWritten).$toString();
                    ((api.F2.Logger) oA2).error(operation);
                    block = 12; continue;
                case 8:
                    if (bytesWritten == null) { block = 10; continue; }
                case 9:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(operation);
                    operation = " completed successfully, bytes written: ";
                    ((api.java.lang.StringBuilder) oA2).append(operation);
                    ((api.java.lang.StringBuilder) oA2).append$2(bytesWritten);
                    operation = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 11; continue;
                case 10:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(operation);
                    operation = " completed successfully";
                    ((api.java.lang.StringBuilder) oA2).append(operation);
                    operation = ((api.java.lang.StringBuilder) oA2).$toString();
                case 11:
                    oA2 = api.u3.AndroidZipperImpl.d;
                    ((api.F2.Logger) oA2).i(operation);
                case 12:
                    return;
            }
        }
    }

    /** g(Lu3/f;)I */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u3.AndroidZipperImpl$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 == i1) { block = 8; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    i0 = 9;
                    block = 8; continue;
                case 5:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    i0 = 6;
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    return i0;
            }
        }
    }

    /** h(Lu3/h;)Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.u3.Zippable$b ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry.$allocate();
                    o2 = ((api.u3.Zippable) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.u3.Zippable$b.class);
                    arg1 = ((api.u3.Zippable$b) arg1).b();
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry) o0).$init(i3, o2, arg1, o1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.u3.Zippable$c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.u3.Zippable$c.class);
                    o0 = ((api.u3.Zippable$c) o0).b();
                    o0 = api.V7.o.u(o0);
                    o2 = api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry.$allocate();
                    i3 = 1;
                    arg1 = ((api.u3.Zippable) arg1).a();
                    ((api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry) o2).$init(i3, arg1, o1, o0);
                    o0 = o2;
                case 4:
                    return o0;
                case 5:
                    iA1 = (arg1 instanceof api.u3.Zippable$a ? 1 : 0);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.u3.AndroidZipperImpl.d;
                    o0 = "Directory should be expanded before conversion";
                    ((api.F2.Logger) arg1).error(o0);
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
