package lowered.P3;

/** MethodsImpl.kt (P3.k) */
public final class MethodsImpl$k {
    /** Ljava/util/Map; */
    public Object parameters;
    public long limit;

    /** <init>(Ljava/lang/Class;LX3/a;LX3/c;)V */
    public static void initialize(Object self, Object clazz, Object deserializable, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        o0 = "clazz";
        api.kotlin.jvm.internal.Intrinsics.g(clazz, o0);
        ((api.P3.Methods$j) self).$init(clazz, deserializable, jsonSerializer);
        clazz = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) clazz).$init();
        ((api.P3.MethodsImpl$k) self).parameters = clazz;
        lA1 = -1L;
        ((api.P3.MethodsImpl$k) self).limit = lA1;
        return;
    }

    /** <init>(Ljava/lang/Class;LX3/a;LX3/c;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    ((api.P3.MethodsImpl$k) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l5 = 0L, l7 = 0L, l11 = 0L, l13 = 0L, l15 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    o0 = api.P3.Http$l.a;
                    o1 = ((api.P3.Http$a) o0).getLOG();
                    o2 = api.x5.Urlizer.a;
                    o3 = ((api.P3.a) self).getUrl();
                    o3 = ((api.java.net.URL) o3).$toString();
                    o4 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o3 = ((api.x5.Urlizer) o2).i(o3);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Start performing GET request to ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o1).debug(o3);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o3 = ((api.P3.a) self).getUrl();
                        o5 = ((api.P3.a) self).getCustomHeaders();
                        i6 = ((api.P3.a) self).getOnlyOnSuccess();
                        o3 = ((api.P3.a) o10).B(o3, o5, i6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 2:
                    if (o3 != null) { block = 10; continue; }
                case 3:
                    try {
                        o0 = ((api.P3.Http$a) o0).getLOG();
                        o5 = ((api.P3.a) self).getUrl();
                        o5 = ((api.java.net.URL) o5).$toString();
                        api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
                        o2 = ((api.x5.Urlizer) o2).i(o5);
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Failed to open connection with ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.Logger) o0).debug(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = new api.java.io.Closeable[] {(api.java.io.Closeable) o1};
                    ((api.P3.a) o10).o(o3, o0);
                    return;
                case 5:
                    o0 = caughtError;
                    o12 = o1;
                case 6:
                    o1 = o3;
                case 7:
                    i2 = 1;
                    block = 35; continue;
                case 8:
                    o0 = caughtError;
                    o12 = o1;
                case 9:
                    o11 = o3;
                    o3 = o0;
                    block = 28; continue;
                case 10:
                    try {
                        o2 = api.z3.CountingInputStream.$allocate();
                        o0 = ((api.java.net.URLConnection) o3).getInputStream();
                        o4 = "getInputStream(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                        ((api.z3.CountingInputStream) o2).$init(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o0 = "gzip";
                        o1 = "Content-Encoding";
                        o1 = ((api.java.net.URLConnection) o3).getHeaderField(o1);
                        i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                        if (i0 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        o0 = api.java.util.zip.GZIPInputStream.$allocate();
                        ((api.java.util.zip.GZIPInputStream) o0).$init(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    o1 = o0;
                    block = 17; continue;
                case 14:
                    o0 = caughtError;
                    o12 = o2;
                    block = 6; continue;
                case 15:
                    o0 = caughtError;
                    o12 = o2;
                    block = 9; continue;
                case 16:
                    o1 = o2;
                case 17:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o4 = api.java.io.InputStreamReader.$allocate();
                        o5 = ((api.P3.a) self).getCharset();
                        ((api.java.io.InputStreamReader) o4).$init(o1, o5);
                        i5 = 4096;
                        o5 = new char[i5];
                        o6 = api.kotlin.jvm.internal.Ref$E.$allocate();
                        ((api.kotlin.jvm.internal.Ref$E) o6).$init();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        i7 = ((api.java.io.Reader) o4).read(o5);
                        ((api.kotlin.jvm.internal.Ref$E) o6).e = i7;
                        i8 = -1;
                        l13 = 0L;
                        if (i7 == i8) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        l7 = ((api.P3.MethodsImpl$k) o10).limit;
                        l15 = -1L;
                        i7 = Long.compare(l7, l15);
                        if (i7 == 0) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        l7 = ((api.z3.CountingInputStream) o2).getCount();
                        l11 = ((api.P3.MethodsImpl$k) o10).limit;
                        i7 = Long.compare(l7, l11);
                        if (i7 <= 0) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        o0 = ((api.P3.a) self).getRequestResult();
                        o4 = api.P3.Exceptions$s.$allocate();
                        l5 = ((api.P3.MethodsImpl$k) o10).limit;
                        o7 = ((api.P3.a) self).getBaseUrl();
                        ((api.P3.Exceptions$s) o4).$init(l5, o7);
                        ((api.P3.RequestResult) o0).setException(o4);
                        o0 = api.P3.Http$l.a;
                        o4 = ((api.P3.a) self).getUrl();
                        ((api.P3.Http$a) o0).c(o4, o2, l13);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    i2 = 1;
                    o0 = new api.java.io.Closeable[i2];
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o1;
                    ((api.P3.a) o10).o(o3, o0);
                    return;
                case 23:
                    try {
                        i7 = ((api.kotlin.jvm.internal.Ref$E) o6).e;
                        i8 = 0;
                        o8 = null;
                        ((api.java.lang.StringBuilder) o0).append$2(o5, i8, i7);
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 24:
                    try {
                        o4 = api.P3.Http$l.a;
                        o5 = ((api.P3.a) self).getUrl();
                        ((api.P3.Http$a) o4).c(o5, o2, l13);
                        o2 = ((api.P3.a) self).getRequestResult();
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.P3.RequestResult) o2).setResponse(o0);
                        o0 = ((api.P3.a) self).getRequestResult();
                        ((api.P3.RequestResult) o0).m();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 25:
                    i2 = 1;
                    o0 = new api.java.io.Closeable[i2];
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o1;
                    ((api.P3.a) o10).o(o3, o0);
                    block = 34; continue;
                case 26:
                    o0 = caughtError;
                    o12 = o1;
                    block = 7; continue;
                case 27:
                    o0 = caughtError;
                    o3 = o0;
                    o11 = o1;
                    o12 = o11;
                case 28:
                    try {
                        o0 = api.P3.Http$l.a;
                        o1 = ((api.P3.Http$a) o0).getLOG();
                        i1 = ((api.C3.Logger) o1).isDebugEnabled();
                        if (i1 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    try {
                        o0 = ((api.P3.Http$a) o0).getLOG();
                        o1 = api.x5.Urlizer.a;
                        o2 = ((api.P3.a) self).getBaseUrl();
                        o1 = ((api.x5.Urlizer) o1).i(o2);
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o4 = "Error performing GET request to ";
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o0).warn(o1, o3);
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    try {
                        o0 = caughtError;
                        o1 = o11;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 31:
                    try {
                        o0 = ((api.P3.Http$a) o0).getLOG();
                        o1 = api.x5.Urlizer.a;
                        o2 = ((api.P3.a) self).getBaseUrl();
                        o1 = ((api.x5.Urlizer) o1).i(o2);
                        o2 = ((api.java.lang.Throwable) o3).getMessage();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Cannot perform GET request to ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        o1 = ": ";
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.Logger) o0).warn(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 32:
                    try {
                        o0 = api.x5.Urlizer.a;
                        o1 = ((api.P3.a) self).getBaseUrl();
                        o0 = ((api.x5.Urlizer) o0).i(o1);
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Error downloading string from ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = " (try to get error response)";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o4 = ((api.java.lang.StringBuilder) o1).$toString();
                        i8 = 24;
                        i9 = 0;
                        o9 = null;
                        l5 = 0L;
                        i7 = 0;
                        o7 = null;
                        o1 = self;
                        o2 = o11;
                        api.P3.a.n(o1, o2, o3, o4, l5, o7, i8, o9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 33:
                    i1 = 1;
                    o0 = new api.java.io.Closeable[i1];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = o12;
                    ((api.P3.a) o10).o(o11, o0);
                case 34:
                    return;
                case 35:
                    o2 = new api.java.io.Closeable[i2];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = o12;
                    ((api.P3.a) o10).o(o1, o2);
                    throw (Throwable) o0;
            }
        }
    }

    /** J(J)LP3/k; */
    public static Object J(Object self, long limit) throws Throwable {
        Object oA1 = null;
        ((api.P3.MethodsImpl$k) self).limit = limit;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.GetImpl.Builder";
        api.kotlin.jvm.internal.Intrinsics.e(self, oA1);
        return self;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.x5.Urlizer.a;
        o1 = ((api.P3.a) self).getBaseUrl();
        o2 = ((api.P3.MethodsImpl$k) self).parameters;
        o0 = ((api.x5.Urlizer) o0).d(o1, o2);
        ((api.P3.a) self).setBaseUrl(o0);
        return;
    }
}
