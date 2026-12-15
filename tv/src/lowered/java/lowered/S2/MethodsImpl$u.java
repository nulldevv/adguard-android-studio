package lowered.S2;

/** MethodsImpl.kt (S2.u) */
public final class MethodsImpl$u {
    /** LS2/u$a; */
    public static Object t;
    public boolean compress;
    public String postData;
    public String multipartBoundary;
    /** Lm6/n; */
    public Object file;
    public String fileName;
    /** Ljava/util/Map; */
    public Object parameters;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.S2.MethodsImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.S2.MethodsImpl$a) o0).$init(o1);
        api.S2.MethodsImpl$u.t = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;La3/a;La3/c;)V */
    public static void initialize(Object self, Object clazz, Object deserializable, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "clazz";
        api.kotlin.jvm.internal.Intrinsics.f(clazz, o0);
        ((api.S2.Methods$t) self).$init(clazz, deserializable, jsonSerializer);
        clazz = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) clazz).$init();
        ((api.S2.MethodsImpl$u) self).parameters = clazz;
        return;
    }

    /** <init>(Ljava/lang/Class;La3/a;La3/c;ILkotlin/jvm/internal/h;)V */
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
                    ((api.S2.MethodsImpl$u) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l2 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    i11 = 2;
                    i12 = 0;
                    o12 = null;
                    i13 = 1;
                    o0 = api.S2.Http$l.a;
                    o1 = ((api.S2.Http$a) o0).getLOG();
                    o2 = api.t4.Urlizer.a;
                    o3 = ((api.S2.a) self).getUrl();
                    o3 = ((api.java.net.URL) o3).$toString();
                    o4 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o2 = ((api.t4.Urlizer) o2).i(o3);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Start performing POST request to ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).debug(o2);
                    i1 = 0;
                    o1 = null;
                    l2 = 0L;
                case 1:
                    try {
                        o4 = ((api.S2.a) self).getUrl();
                        o4 = ((api.java.net.URL) o4).openConnection();
                        o5 = "null cannot be cast to non-null type java.net.HttpURLConnection";
                        api.kotlin.jvm.internal.Intrinsics.d(o4, o5);
                        o4 = bridge.Runtime.cast(o4, api.java.net.HttpURLConnection.class);
                        o5 = "POST";
                        ((api.java.net.HttpURLConnection) o4).setRequestMethod(o5);
                        ((api.S2.MethodsImpl$u) o10).L(o4);
                        i5 = ((api.S2.a) self).getSocketTimeout();
                        ((api.java.net.URLConnection) o4).setConnectTimeout(i5);
                        i5 = ((api.S2.a) self).getReadTimeout();
                        ((api.java.net.URLConnection) o4).setReadTimeout(i5);
                        ((api.java.net.URLConnection) o4).setDoOutput(i13);
                        ((api.java.net.URLConnection) o4).connect();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 2:
                    try {
                        o5 = ((api.S2.MethodsImpl$u) o10).postData;
                        if (o5 != null) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o5 = ((api.S2.MethodsImpl$u) o10).file;
                        if (o5 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o6 = o1;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        o6 = o1;
                        o16 = o6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = o4;
                        block = 32; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        o15 = o1;
                        o16 = o15;
                        l5 = l2;
                        o14 = o4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o3 = o0;
                        block = 26; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o5 = api.C2.CountingOutputStream.$allocate();
                        o6 = ((api.java.net.URLConnection) o4).getOutputStream();
                        o7 = "getOutputStream(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o6, o7);
                        ((api.C2.CountingOutputStream) o5).$init(o6);
                        o6 = ((api.S2.MethodsImpl$u) o10).O(o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o7 = ((api.S2.MethodsImpl$u) o10).file;
                        if (o7 == null) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        ((api.S2.MethodsImpl$u) o10).Q(o6);
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o0 = caughtError;
                        o16 = o1;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        o0 = caughtError;
                        o16 = o1;
                        o14 = o4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        o15 = o6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        l5 = l2;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        o7 = ((api.S2.MethodsImpl$u) o10).postData;
                        o8 = ((api.S2.a) self).getCharset();
                        api.A2.OutputStreamExtensions.a(o6, o7, o8);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    try {
                        ((api.S2.MethodsImpl$u) o10).N(o6);
                        l2 = ((api.C2.CountingOutputStream) o5).getCount();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 19:
                    try {
                        o5 = ((api.S2.a) self).getRequestResult();
                        i7 = ((api.java.net.HttpURLConnection) o4).getResponseCode();
                        ((api.S2.RequestResult) o5).setResponseCode(i7);
                        o5 = api.C2.CountingInputStream.$allocate();
                        o7 = ((api.java.net.URLConnection) o4).getInputStream();
                        o8 = "getInputStream(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o7, o8);
                        ((api.C2.CountingInputStream) o5).$init(o7);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 20:
                    try {
                        o1 = ((api.S2.a) self).getUrl();
                        ((api.S2.Http$a) o0).c(o1, o5, l2);
                        o0 = ((api.S2.a) self).getRequestResult();
                        o1 = ((api.S2.a) self).getCharset();
                        o1 = api.A2.InputStreamExtensions.a(o5, o1);
                        ((api.S2.RequestResult) o0).setResponse(o1);
                        o0 = ((api.S2.a) self).getRequestResult();
                        ((api.S2.RequestResult) o0).m();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    o0 = new api.java.io.Closeable[i11];
                    ((Object[]) o0)[i12] = o6;
                    ((Object[]) o0)[i13] = o5;
                    ((api.S2.a) o10).o(o4, o0);
                    return;
                case 22:
                    o0 = caughtError;
                    o1 = o4;
                    o16 = o5;
                    block = 32; continue;
                case 23:
                    o0 = caughtError;
                    o14 = o4;
                    o16 = o5;
                    block = 15; continue;
                case 24:
                    o0 = caughtError;
                    o6 = o1;
                    o16 = o6;
                    block = 32; continue;
                case 25:
                    o0 = caughtError;
                    o14 = o1;
                    o15 = o14;
                    o16 = o15;
                    block = 16; continue;
                case 26:
                    try {
                        o0 = ((api.S2.a) self).getUrl();
                        o1 = ((api.S2.MethodsImpl$u) o10).postData;
                        if (o1 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 27:
                    try {
                        i1 = ((api.java.lang.String) o1).length();
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        o0 = caughtError;
                        o1 = o14;
                        o6 = o15;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 29:
                    try {
                        i1 = i12;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 30:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o4 = "Error posting request to ";
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        ((api.java.lang.StringBuilder) o2).append$2(o0);
                        o0 = ", post data length=";
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(i1);
                        o4 = ((api.java.lang.StringBuilder) o2).$toString();
                        i8 = 16;
                        i9 = 0;
                        o9 = null;
                        i7 = 0;
                        o7 = null;
                        o1 = self;
                        o2 = o14;
                        api.S2.a.n(o1, o2, o3, o4, l5, o7, i8, o9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 31:
                    o0 = new api.java.io.Closeable[i11];
                    ((Object[]) o0)[i12] = o15;
                    ((Object[]) o0)[i13] = o16;
                    ((api.S2.a) o10).o(o14, o0);
                    return;
                case 32:
                    o2 = new api.java.io.Closeable[i11];
                    ((Object[]) o2)[i12] = o6;
                    ((Object[]) o2)[i13] = o16;
                    ((api.S2.a) o10).o(o1, o2);
                    throw (Throwable) o0;
            }
        }
    }

    /** J(Ljava/lang/String;Ljava/io/File;)LS2/u; */
    public static Object J(Object self, Object name, Object file) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    if (file == null) { block = 2; continue; }
                case 1:
                    o0 = api.m6.Tuples$n.$allocate();
                    ((api.m6.Tuples$n) o0).$init(name, file);
                    ((api.S2.MethodsImpl$u) self).file = o0;
                    iA1 = 0;
                    name = null;
                    ((api.S2.MethodsImpl$u) self).fileName = name;
                    name = api.java.util.UUID.randomUUID();
                    name = ((api.java.util.UUID) name).$toString();
                    ((api.S2.MethodsImpl$u) self).multipartBoundary = name;
                case 2:
                    name = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder";
                    api.kotlin.jvm.internal.Intrinsics.d(self, name);
                    return self;
            }
        }
    }

    /** K(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)LS2/u; */
    public static Object K(Object self, Object name, Object file, Object fileName) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    o0 = "fileName";
                    api.kotlin.jvm.internal.Intrinsics.f(fileName, o0);
                    ((api.S2.MethodsImpl$u) self).J(name, file);
                    if (file == null) { block = 2; continue; }
                case 1:
                    ((api.S2.MethodsImpl$u) self).fileName = fileName;
                case 2:
                    name = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder";
                    api.kotlin.jvm.internal.Intrinsics.d(self, name);
                    return self;
            }
        }
    }

    /** L(Ljava/net/HttpURLConnection;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.S2.MethodsImpl$u) self).file;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = "Cache-Control";
                    o2 = "no-cache";
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = "Accept";
                    o2 = "*/*";
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = "Expect";
                    o2 = "100-continue";
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = ((api.S2.MethodsImpl$u) self).multipartBoundary;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "multipart/form-data;boundary=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = "application/x-www-form-urlencoded";
                case 3:
                    o2 = "Content-Type";
                    ((api.java.util.Map) o0).put(o2, o1);
                    i1 = ((api.S2.MethodsImpl$u) self).compress;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = "Content-Encoding";
                    o2 = "gzip";
                    ((api.java.util.Map) o0).put(o1, o2);
                case 5:
                    ((api.S2.a) self).i(arg1, o0);
                    return;
            }
        }
    }

    /** M(Ljava/lang/String;Ljava/lang/String;)LS2/u; */
    public static Object M(Object self, Object name, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    if (value == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.S2.MethodsImpl$u) self).parameters;
                    ((api.java.util.Map) o0).put(name, value);
                case 2:
                    name = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder";
                    api.kotlin.jvm.internal.Intrinsics.d(self, name);
                    return self;
            }
        }
    }

    /** N(Ljava/io/OutputStream;)V */
    public static void N(Object self, Object outputStream) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S2.MethodsImpl$u) self).compress;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "null cannot be cast to non-null type java.util.zip.GZIPOutputStream";
                    api.kotlin.jvm.internal.Intrinsics.d(outputStream, o0);
                    outputStream = bridge.Runtime.cast(outputStream, api.java.util.zip.GZIPOutputStream.class);
                    ((api.java.util.zip.GZIPOutputStream) outputStream).finish();
                    block = 3; continue;
                case 2:
                    ((api.java.io.OutputStream) outputStream).flush();
                case 3:
                    return;
            }
        }
    }

    /** O(LC2/b;)Ljava/io/OutputStream; */
    public static Object O(Object self, Object countingOutputStream) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S2.MethodsImpl$u) self).compress;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.zip.GZIPOutputStream.$allocate();
                    ((api.java.util.zip.GZIPOutputStream) o0).$init(countingOutputStream);
                    countingOutputStream = o0;
                case 2:
                    return countingOutputStream;
            }
        }
    }

    /** P(Ljava/lang/String;)LS2/u; */
    public static Object P(Object self, Object postData) throws Throwable {
        Object o0 = null;
        o0 = "postData";
        api.kotlin.jvm.internal.Intrinsics.f(postData, o0);
        ((api.S2.MethodsImpl$u) self).postData = postData;
        postData = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder";
        api.kotlin.jvm.internal.Intrinsics.d(self, postData);
        return self;
    }

    /** Q(Ljava/io/OutputStream;)V */
    public static void Q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.MethodsImpl$u) self).file;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.m6.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.m6.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.io.File.class);
                    o2 = ((api.S2.MethodsImpl$u) self).fileName;
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.io.File) o0).getName();
                case 3:
                    o3 = ((api.S2.MethodsImpl$u) self).postData;
                    o4 = "getBytes(...)";
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o5 = api.V7.Charsets.b;
                    o3 = ((api.java.lang.String) o3).getBytes(o5);
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    ((api.java.io.OutputStream) arg1).write(o3);
                case 5:
                    o3 = ((api.S2.MethodsImpl$u) self).multipartBoundary;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "\r\n--";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = "\r\n";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    o5 = api.V7.Charsets.b;
                    o3 = ((api.java.lang.String) o3).getBytes(o5);
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    ((api.java.io.OutputStream) arg1).write(o3);
                    o3 = api.S2.MethodsImpl$u.t;
                    o1 = api.S2.MethodsImpl$a.a(o3, o1);
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    o2 = api.S2.MethodsImpl$a.a(o3, o2);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o7 = "Content-Disposition: form-data; name=\"";
                    ((api.java.lang.StringBuilder) o3).append(o7);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = "\"; filename=\"";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o1 = "\"\r\n";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o1 = ((api.java.lang.String) o1).getBytes(o5);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    ((api.java.io.OutputStream) arg1).write(o1);
                    o1 = "Content-Type: application/octet-stream\r\n\r\n";
                    o1 = ((api.java.lang.String) o1).getBytes(o5);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    ((api.java.io.OutputStream) arg1).write(o1);
                    o0 = api.y6.i.b(o0);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    o0 = ((api.S2.MethodsImpl$u) self).multipartBoundary;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "--\r\n";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.java.lang.String) o0).getBytes(o5);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    return;
                case 6:
                    arg1 = api.java.io.IOException.$allocate();
                    o0 = "File to be posted is not specified";
                    ((api.java.io.IOException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.MethodsImpl$u) self).file;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.S2.MethodsImpl$u) self).parameters;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o4 = ((api.S2.MethodsImpl$u) self).multipartBoundary;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "\r\n--";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = "\r\n";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Content-Disposition: form-data; name=\"";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = "\"\r\n\r\n";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 2; continue;
                case 4:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.S2.MethodsImpl$u) self).postData = o0;
                    block = 11; continue;
                case 5:
                    o0 = ((api.S2.MethodsImpl$u) self).parameters;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 11; continue; }
                case 6:
                    o0 = api.G4.StringBuilder.$allocate();
                    ((api.G4.StringBuilder) o0).$init();
                    o1 = ((api.S2.MethodsImpl$u) self).postData;
                    if (o1 == null) { block = 10; continue; }
                case 7:
                    i2 = ((api.java.lang.CharSequence) o1).length();
                    if (i2 <= 0) { block = 10; continue; }
                case 8:
                    ((api.G4.StringBuilder) o0).e(o1);
                    i1 = api.V7.o.j1(o1);
                    i2 = 38;
                    if (i1 == i2) { block = 10; continue; }
                case 9:
                    o1 = api.java.lang.Character.valueOf(i2);
                    ((api.G4.StringBuilder) o0).e(o1);
                case 10:
                    o1 = api.t4.Urlizer.a;
                    o2 = ((api.S2.MethodsImpl$u) self).parameters;
                    o0 = ((api.t4.Urlizer) o1).b(o2, o0);
                    o0 = ((api.G4.StringBuilderBase) o0).$toString();
                    ((api.S2.MethodsImpl$u) self).postData = o0;
                case 11:
                    o0 = ((api.S2.a) self).getRequestResult();
                    o1 = ((api.S2.MethodsImpl$u) self).postData;
                    ((api.S2.RequestResult) o0).setPostData(o1);
                    return;
            }
        }
    }
}
