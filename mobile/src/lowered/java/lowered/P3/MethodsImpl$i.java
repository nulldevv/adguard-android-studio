package lowered.P3;

/** MethodsImpl.kt (P3.i) */
public final class MethodsImpl$i {
    /** Ljava/io/OutputStream; */
    public Object out;
    public long limit;
    /** [B */
    public byte[] body;

    /** <init>(Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object out) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "out";
        api.kotlin.jvm.internal.Intrinsics.g(out, o0);
        ((api.P3.Methods$c) self).$init();
        ((api.P3.MethodsImpl$i) self).out = out;
        l0 = -1L;
        ((api.P3.MethodsImpl$i) self).limit = l0;
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o16 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i11 = 0, i13 = 0, i14 = 0;
        long l4 = 0L, l7 = 0L, l9 = 0L, l13 = 0L, l15 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    i2 = 2;
                    o0 = ((api.P3.a) self).getRequestResult();
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    api.P3.RequestResult.g(o0, i3, i4, o5);
                    o0 = api.P3.Http$l.a;
                    o0 = ((api.P3.Http$a) o0).getLOG();
                    o6 = api.x5.Urlizer.a;
                    o7 = ((api.P3.a) self).getUrl();
                    o7 = ((api.java.net.URL) o7).$toString();
                    o8 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o8);
                    o6 = ((api.x5.Urlizer) o6).i(o7);
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Start binary downloading from ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o0).debug(o6);
                case 1:
                    try {
                        o0 = ((api.P3.a) self).getUrl();
                        o0 = ((api.java.net.URL) o0).openConnection();
                        o6 = "null cannot be cast to non-null type java.net.HttpURLConnection";
                        api.kotlin.jvm.internal.Intrinsics.e(o0, o6);
                        o6 = o0;
                        o6 = bridge.Runtime.cast(o6, api.java.net.HttpURLConnection.class);
                        o0 = "POST";
                        ((api.java.net.HttpURLConnection) o6).setRequestMethod(o0);
                        o0 = ((api.P3.a) self).getCustomHeaders();
                        ((api.P3.a) o1).i(o6, o0);
                        i0 = ((api.P3.a) self).getSocketTimeout();
                        ((api.java.net.URLConnection) o6).setConnectTimeout(i0);
                        i0 = ((api.P3.a) self).getReadTimeout();
                        ((api.java.net.URLConnection) o6).setReadTimeout(i0);
                        ((api.java.net.URLConnection) o6).setDoOutput(i4);
                        ((api.java.net.URLConnection) o6).connect();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.P3.MethodsImpl$i) o1).body;
                        l7 = 0L;
                        if (o0 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = api.z3.CountingOutputStream.$allocate();
                        o9 = ((api.java.net.URLConnection) o6).getOutputStream();
                        o10 = "getOutputStream(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o9, o10);
                        ((api.z3.CountingOutputStream) o0).$init(o9);
                        o9 = ((api.P3.MethodsImpl$i) o1).body;
                        ((api.z3.ProxyOutputStream) o0).write(o9);
                        ((api.z3.ProxyOutputStream) o0).flush();
                        l9 = ((api.z3.CountingOutputStream) o0).getCount();
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        o16 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o5 = o6;
                        block = 40; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        o16 = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o5 = o6;
                        block = 33; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        l9 = l7;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.P3.a) self).getRequestResult();
                        i11 = ((api.java.net.HttpURLConnection) o6).getResponseCode();
                        ((api.P3.RequestResult) o0).setResponseCode(i11);
                        o11 = api.z3.CountingInputStream.$allocate();
                        o0 = ((api.java.net.URLConnection) o6).getInputStream();
                        o12 = "getInputStream(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o12);
                        ((api.z3.CountingInputStream) o11).$init(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o0 = "gzip";
                        o5 = "Content-Encoding";
                        o5 = ((api.java.net.URLConnection) o6).getHeaderField(o5);
                        i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o5);
                        if (i0 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        o0 = api.java.util.zip.GZIPInputStream.$allocate();
                        ((api.java.util.zip.GZIPInputStream) o0).$init(o11);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    o5 = o0;
                    block = 16; continue;
                case 13:
                    o0 = caughtError;
                    o5 = o6;
                    o16 = o11;
                    block = 40; continue;
                case 14:
                    o0 = caughtError;
                    o5 = o6;
                    o16 = o11;
                    block = 33; continue;
                case 15:
                    o5 = o11;
                case 16:
                    i0 = 4096;
                case 17:
                    try {
                        o0 = new byte[i0];
                        o12 = api.kotlin.jvm.internal.Ref$E.$allocate();
                        ((api.kotlin.jvm.internal.Ref$E) o12).$init();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 18:
                    try {
                        i13 = ((api.java.io.InputStream) o5).read(o0);
                        ((api.kotlin.jvm.internal.Ref$E) o12).e = i13;
                        i14 = -1;
                        if (i13 == i14) { block = 29; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 19:
                    try {
                        l13 = ((api.P3.MethodsImpl$i) o1).limit;
                        l15 = -1L;
                        i13 = Long.compare(l13, l15);
                        if (i13 == 0) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 20:
                    try {
                        l13 = ((api.z3.CountingInputStream) o11).getCount();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    o16 = o5;
                case 22:
                    try {
                        l4 = ((api.P3.MethodsImpl$i) o1).limit;
                        i4 = Long.compare(l13, l4);
                        if (i4 <= 0) { block = 28; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 23:
                    try {
                        o0 = ((api.P3.a) self).getRequestResult();
                        o4 = api.P3.Exceptions$s.$allocate();
                        l9 = ((api.P3.MethodsImpl$i) o1).limit;
                        o5 = ((api.P3.a) self).getBaseUrl();
                        ((api.P3.Exceptions$s) o4).$init(l9, o5);
                        ((api.P3.RequestResult) o0).setException(o4);
                        o0 = api.P3.Http$l.a;
                        o4 = ((api.P3.a) self).getUrl();
                        ((api.P3.Http$a) o0).c(o4, o11, l7);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    o0 = ((api.P3.MethodsImpl$i) o1).out;
                    o2 = new api.java.io.Closeable[i2];
                    ((Object[]) o2)[i3] = o0;
                    i3 = 1;
                    ((Object[]) o2)[i3] = o16;
                    ((api.P3.a) o1).o(o6, o2);
                    return;
                case 25:
                    o0 = caughtError;
                    block = 5; continue;
                case 26:
                    o0 = caughtError;
                    block = 7; continue;
                case 27:
                    o16 = o5;
                case 28:
                    try {
                        o4 = ((api.P3.MethodsImpl$i) o1).out;
                        i5 = ((api.kotlin.jvm.internal.Ref$E) o12).e;
                        ((api.java.io.OutputStream) o4).write(o0, i3, i5);
                        o5 = o16;
                        i4 = 1;
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 29:
                    try {
                        o16 = o5;
                        o0 = api.P3.Http$l.a;
                        o4 = ((api.P3.a) self).getUrl();
                        ((api.P3.Http$a) o0).c(o4, o11, l9);
                        o0 = ((api.P3.a) self).getRequestResult();
                        ((api.P3.RequestResult) o0).m();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 30:
                    o0 = ((api.P3.MethodsImpl$i) o1).out;
                    o2 = new api.java.io.Closeable[i2];
                    ((Object[]) o2)[i3] = o0;
                    i3 = 1;
                    ((Object[]) o2)[i3] = o16;
                    ((api.P3.a) o1).o(o6, o2);
                    block = 39; continue;
                case 31:
                    o0 = caughtError;
                    o16 = o5;
                    block = 40; continue;
                case 32:
                    o0 = caughtError;
                    o16 = o5;
                case 33:
                    try {
                        o4 = api.P3.Http$l.a;
                        o6 = ((api.P3.Http$a) o4).getLOG();
                        i6 = ((api.C3.Logger) o6).isDebugEnabled();
                        if (i6 == 0) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 34:
                    try {
                        o4 = ((api.P3.Http$a) o4).getLOG();
                        o6 = api.x5.Urlizer.a;
                        o7 = ((api.P3.a) self).getBaseUrl();
                        o6 = ((api.x5.Urlizer) o6).i(o7);
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Error downloading from ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        o6 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.Logger) o4).warn(o6, o0);
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 35:
                    try {
                        o0 = caughtError;
                        block = 40; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 36:
                    try {
                        o4 = ((api.P3.Http$a) o4).getLOG();
                        o6 = api.x5.Urlizer.a;
                        o7 = ((api.P3.a) self).getBaseUrl();
                        o6 = ((api.x5.Urlizer) o6).i(o7);
                        o7 = ((api.java.lang.Throwable) o0).getMessage();
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        o9 = "Cannot download from ";
                        ((api.java.lang.StringBuilder) o8).append(o9);
                        ((api.java.lang.StringBuilder) o8).append(o6);
                        o6 = ": ";
                        ((api.java.lang.StringBuilder) o8).append(o6);
                        ((api.java.lang.StringBuilder) o8).append(o7);
                        o6 = ((api.java.lang.StringBuilder) o8).$toString();
                        ((api.C3.Logger) o4).warn(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 37:
                    try {
                        o4 = ((api.P3.a) self).getRequestResult();
                        ((api.P3.RequestResult) o4).setException(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 38:
                    o0 = ((api.P3.MethodsImpl$i) o1).out;
                    o2 = new api.java.io.Closeable[i2];
                    ((Object[]) o2)[i3] = o0;
                    i3 = 1;
                    ((Object[]) o2)[i3] = o16;
                    ((api.P3.a) o1).o(o5, o2);
                case 39:
                    return;
                case 40:
                    o4 = ((api.P3.MethodsImpl$i) o1).out;
                    o2 = new api.java.io.Closeable[i2];
                    ((Object[]) o2)[i3] = o4;
                    i3 = 1;
                    ((Object[]) o2)[i3] = o16;
                    ((api.P3.a) o1).o(o5, o2);
                    throw (Throwable) o0;
            }
        }
    }

    /** J([B)LP3/i; */
    public static Object J(Object self, Object body) throws Throwable {
        Object o0 = null;
        o0 = "body";
        api.kotlin.jvm.internal.Intrinsics.g(body, o0);
        ((api.P3.MethodsImpl$i) self).body = body;
        return self;
    }

    /** K(J)LP3/i; */
    public static Object K(Object self, long limit) throws Throwable {
        Object oA1 = null;
        ((api.P3.MethodsImpl$i) self).limit = limit;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.PostBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, oA1);
        return self;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        return;
    }
}
