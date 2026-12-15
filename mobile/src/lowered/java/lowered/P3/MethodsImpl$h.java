package lowered.P3;

/** MethodsImpl.kt (P3.h) */
public final class MethodsImpl$h {
    /** LP3/e; */
    public Object holder;

    /** <init>(LP3/e;)V */
    public static void initialize(Object self, Object holder) throws Throwable {
        Object o0 = null;
        o0 = "holder";
        api.kotlin.jvm.internal.Intrinsics.g(holder, o0);
        ((api.P3.Methods$d) self).$init();
        ((api.P3.MethodsImpl$h) self).holder = holder;
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = api.P3.Http$l.a;
                    o3 = ((api.P3.Http$a) o2).getLOG();
                    o4 = api.x5.Urlizer.a;
                    o5 = ((api.P3.a) self).getUrl();
                    o5 = ((api.java.net.URL) o5).$toString();
                    o6 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    o5 = ((api.x5.Urlizer) o4).i(o5);
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Start binary downloading from ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = " by ChunkBuilder";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o3).debug(o7);
                    o3 = ((api.P3.MethodsImpl$h) self).holder;
                    o7 = api.P3.Methods$f.InProgress;
                    ((api.P3.Methods$e) o3).e(o7);
                    i3 = 0;
                    o3 = null;
                case 1:
                    try {
                        o7 = ((api.P3.a) self).getUrl();
                        o8 = ((api.P3.a) self).getCustomHeaders();
                        o7 = ((api.P3.a) self).B(o7, o8, i1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 2:
                    if (o7 != null) { block = 9; continue; }
                case 3:
                    try {
                        o8 = ((api.P3.MethodsImpl$h) self).holder;
                        o9 = api.P3.Methods$f.Canceled;
                        o10 = api.P3.Methods$a.NoOpenConnection;
                        o9 = ((api.P3.Methods$f) o9).with(o10);
                        ((api.P3.Methods$e) o8).e(o9);
                        o2 = ((api.P3.Http$a) o2).getLOG();
                        o8 = ((api.P3.a) self).getUrl();
                        o8 = ((api.java.net.URL) o8).$toString();
                        api.kotlin.jvm.internal.Intrinsics.f(o8, o6);
                        o4 = ((api.x5.Urlizer) o4).i(o8);
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        o8 = "Failed to download binary from ";
                        ((api.java.lang.StringBuilder) o6).append(o8);
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        ((api.java.lang.StringBuilder) o6).append(o5);
                        o4 = ((api.java.lang.StringBuilder) o6).$toString();
                        ((api.C3.Logger) o2).debug(o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = new api.java.io.Closeable[] {(api.java.io.Closeable) o3};
                    ((api.P3.a) self).o(o7, o0);
                    return;
                case 5:
                    o2 = caughtError;
                    o4 = o3;
                case 6:
                    o3 = o7;
                    block = 36; continue;
                case 7:
                    o2 = caughtError;
                    o4 = o3;
                case 8:
                    o3 = o7;
                    block = 29; continue;
                case 9:
                    try {
                        i2 = ((api.java.net.URLConnection) o7).getContentLength();
                        o4 = ((api.P3.MethodsImpl$h) self).holder;
                        ((api.P3.Methods$e) o4).d(i2);
                        o4 = api.z3.CountingInputStream.$allocate();
                        o5 = ((api.java.net.URLConnection) o7).getInputStream();
                        o6 = "getInputStream(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                        ((api.z3.CountingInputStream) o4).$init(o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o3 = "gzip";
                        o5 = "Content-Encoding";
                        o5 = ((api.java.net.URLConnection) o7).getHeaderField(o5);
                        i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o5);
                        if (i3 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        o3 = api.java.util.zip.GZIPInputStream.$allocate();
                        ((api.java.util.zip.GZIPInputStream) o3).$init(o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 16; continue;
                case 13:
                    o2 = caughtError;
                    block = 6; continue;
                case 14:
                    o2 = caughtError;
                    block = 8; continue;
                case 15:
                    o3 = o4;
                case 16:
                    i5 = 4096;
                case 17:
                    try {
                        o6 = new byte[i5];
                        i8 = i0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        o9 = ((api.P3.MethodsImpl$h) self).holder;
                        i9 = ((api.P3.Methods$e) o9).b();
                        if (i9 != 0) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        if (i8 >= i2) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        i9 = ((api.java.io.InputStream) o3).read(o6, i0, i5);
                        i10 = -1;
                        if (i9 == i10) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        o10 = ((api.P3.MethodsImpl$h) self).holder;
                        ((api.P3.Methods$e) o10).c(i9, o6);
                        i8 = i8 + i9;
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    try {
                        o2 = api.P3.Http$l.a;
                        o5 = ((api.P3.a) self).getUrl();
                        l8 = 0L;
                        ((api.P3.Http$a) o2).c(o5, o4, l8);
                        o2 = ((api.P3.MethodsImpl$h) self).holder;
                        i2 = ((api.P3.Methods$e) o2).b();
                        if (i2 == 0) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 23:
                    try {
                        o2 = ((api.P3.MethodsImpl$h) self).holder;
                        o4 = api.P3.Methods$f.Canceled;
                        o5 = api.P3.Methods$a.ByUser;
                        o4 = ((api.P3.Methods$f) o4).with(o5);
                        ((api.P3.Methods$e) o2).e(o4);
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 24:
                    try {
                        o2 = ((api.P3.MethodsImpl$h) self).holder;
                        o4 = api.P3.Methods$f.Done;
                        ((api.P3.Methods$e) o2).e(o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 25:
                    try {
                        o2 = ((api.P3.a) self).getRequestResult();
                        ((api.P3.RequestResult) o2).m();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 26:
                    o1 = new api.java.io.Closeable[i1];
                    ((Object[]) o1)[i0] = o3;
                    ((api.P3.a) self).o(o7, o1);
                    block = 35; continue;
                case 27:
                    o2 = caughtError;
                    o4 = o3;
                    block = 36; continue;
                case 28:
                    o2 = caughtError;
                    o4 = o3;
                case 29:
                    try {
                        o5 = api.P3.Http$l.a;
                        o6 = ((api.P3.Http$a) o5).getLOG();
                        i6 = ((api.C3.Logger) o6).isDebugEnabled();
                        if (i6 == 0) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 30:
                    try {
                        o5 = ((api.P3.Http$a) o5).getLOG();
                        o6 = api.x5.Urlizer.a;
                        o7 = ((api.P3.a) self).getBaseUrl();
                        o6 = ((api.x5.Urlizer) o6).i(o7);
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Error downloading from ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        o6 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.Logger) o5).warn(o6, o2);
                        block = 33; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 31:
                    try {
                        o2 = caughtError;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 32:
                    try {
                        o5 = ((api.P3.Http$a) o5).getLOG();
                        o6 = api.x5.Urlizer.a;
                        o7 = ((api.P3.a) self).getBaseUrl();
                        o6 = ((api.x5.Urlizer) o6).i(o7);
                        o7 = ((api.java.lang.Throwable) o2).getMessage();
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        o9 = "Cannot download from ";
                        ((api.java.lang.StringBuilder) o8).append(o9);
                        ((api.java.lang.StringBuilder) o8).append(o6);
                        o6 = ": ";
                        ((api.java.lang.StringBuilder) o8).append(o6);
                        ((api.java.lang.StringBuilder) o8).append(o7);
                        o6 = ((api.java.lang.StringBuilder) o8).$toString();
                        ((api.C3.Logger) o5).warn(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 33:
                    try {
                        o5 = ((api.P3.a) self).getRequestResult();
                        ((api.P3.RequestResult) o5).setException(o2);
                        o2 = ((api.P3.MethodsImpl$h) self).holder;
                        o5 = api.P3.Methods$f.Canceled;
                        o6 = api.P3.Methods$a.ByException;
                        o5 = ((api.P3.Methods$f) o5).with(o6);
                        ((api.P3.Methods$e) o2).e(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 34:
                    o1 = new api.java.io.Closeable[i1];
                    ((Object[]) o1)[i0] = o4;
                    ((api.P3.a) self).o(o3, o1);
                case 35:
                    return;
                case 36:
                    o1 = new api.java.io.Closeable[i1];
                    ((Object[]) o1)[i0] = o4;
                    ((api.P3.a) self).o(o3, o1);
                    throw (Throwable) o2;
            }
        }
    }

    /** J(I)LP3/h; */
    public static Object J(Object self, int offset) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (offset <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "bytes=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(offset);
                    oA1 = "-";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "Range";
                    oA1 = ((api.P3.a) self).g(o0, oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.P3.MethodsImpl$h.class);
                    block = 3; continue;
                case 2:
                    oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.ChunkBuilder";
                    api.kotlin.jvm.internal.Intrinsics.e(self, oA1);
                    oA1 = self;
                case 3:
                    return oA1;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        return;
    }
}
