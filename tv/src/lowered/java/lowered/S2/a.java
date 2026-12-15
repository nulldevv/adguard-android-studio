package lowered.S2;

/** HttpBuilder.kt (S2.a) */
public abstract class a {
    /** LS2/v; */
    public Object requestResult;
    /** Ljava/util/Map; */
    public Object customHeaders;
    /** Ljava/nio/charset/Charset; */
    public Object charset;
    public String baseUrl;
    /** Ljava/net/URL; */
    public Object url;
    public int readTimeout;
    public int socketTimeout;
    public boolean onlyOnSuccess;
    public String userAgent;
    public String appName;
    public String appVersion;
    public String fallbackDomain;

    /** C()V */
    public abstract void C();

    /** k()V */
    public abstract void k();

    /** <init>(Ljava/lang/Class;La3/a;La3/c;)V */
    public static void initialize(Object self, Object clazz, Object deserializable, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "clazz";
        api.kotlin.jvm.internal.Intrinsics.f(clazz, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.S2.RequestResult.$allocate();
        ((api.S2.RequestResult) o0).$init(clazz, deserializable, jsonSerializer);
        ((api.S2.a) self).requestResult = o0;
        clazz = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) clazz).$init();
        ((api.S2.a) self).customHeaders = clazz;
        clazz = api.java.nio.charset.StandardCharsets.UTF_8;
        deserializable = "UTF_8";
        api.kotlin.jvm.internal.Intrinsics.e(clazz, deserializable);
        ((api.S2.a) self).charset = clazz;
        iA1 = 10000;
        ((api.S2.a) self).readTimeout = iA1;
        ((api.S2.a) self).socketTimeout = iA1;
        clazz = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_9_5) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/40.0.2214.85 Safari/537.36";
        ((api.S2.a) self).userAgent = clazz;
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
                    ((api.S2.a) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** n(LS2/a;Ljava/net/HttpURLConnection;Ljava/lang/Exception;Ljava/lang/String;JLjava/nio/charset/Charset;ILjava/lang/Object;)V */
    public static void n(Object arg1, Object arg2, Object arg3, Object arg4, long arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int iA4 = 0, iA8 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg8 != null) { block = 6; continue; }
                case 1:
                    iA8 = arg7 & 8;
                    if (iA8 == 0) { block = 3; continue; }
                case 2:
                    arg5 = 0L;
                case 3:
                    l4 = arg5;
                    iA4 = arg7 & 16;
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    arg6 = ((api.S2.a) arg1).charset;
                case 5:
                    o6 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    ((api.S2.a) o0).m(o1, o2, o3, l4, o6);
                    return;
                case 6:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: checkOnlyOnSuccess";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** A(Z)LS2/a; */
    public static Object A(Object self, int onlyOnSuccess) throws Throwable {
        Object oA1 = null;
        ((api.S2.a) self).onlyOnSuccess = onlyOnSuccess;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.Intrinsics.d(self, oA1);
        return self;
    }

    /** B(Ljava/net/URL;Ljava/util/Map;Z)Ljava/net/HttpURLConnection; */
    public static Object B(Object self, Object url, Object headers, int onlyOnSuccess) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.f(url, o0);
                    url = ((api.java.net.URL) url).openConnection();
                    o0 = "null cannot be cast to non-null type java.net.HttpURLConnection";
                    api.kotlin.jvm.internal.Intrinsics.d(url, o0);
                    url = bridge.Runtime.cast(url, api.java.net.HttpURLConnection.class);
                    o0 = "Accept-Encoding";
                    o1 = "gzip";
                    o0 = api.m6.Tuples$t.a(o0, o1);
                    o0 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o0};
                    o0 = api.n6.L.l(o0);
                    ((api.S2.a) self).i(url, o0);
                    i0 = ((api.S2.a) self).readTimeout;
                    ((api.java.net.URLConnection) url).setReadTimeout(i0);
                    i0 = ((api.S2.a) self).socketTimeout;
                    ((api.java.net.URLConnection) url).setConnectTimeout(i0);
                    ((api.java.net.URLConnection) url).connect();
                    o0 = ((api.S2.a) self).requestResult;
                    i1 = ((api.java.net.HttpURLConnection) url).getResponseCode();
                    ((api.S2.RequestResult) o0).setResponseCode(i1);
                    o0 = ((api.S2.a) self).requestResult;
                    i0 = ((api.S2.RequestResult) o0).getResponseCode();
                    i1 = 400;
                    if (i1 > i0) { block = 5; continue; }
                case 1:
                    i2 = 600;
                    if (i0 >= i2) { block = 5; continue; }
                case 2:
                    if (onlyOnSuccess != 0) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    headers = api.java.io.IOException.$allocate();
                    iA1 = ((api.java.net.HttpURLConnection) url).getResponseCode();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Response status is ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(iA1);
                    url = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.IOException) headers).$init(url);
                    throw (Throwable) headers;
                case 5:
                    i2 = 301;
                    if (i2 > i0) { block = 8; continue; }
                case 6:
                    if (i0 >= i1) { block = 8; continue; }
                case 7:
                    o0 = "Location";
                    o0 = ((api.java.net.URLConnection) url).getHeaderField(o0);
                    ((api.java.net.HttpURLConnection) url).disconnect();
                    url = api.java.net.URL.$allocate();
                    ((api.java.net.URL) url).$init(o0);
                    url = ((api.S2.a) self).B(url, headers, onlyOnSuccess);
                    return url;
                case 8:
                    iA2 = 204;
                    if (i0 != iA2) { block = 10; continue; }
                case 9:
                    ((api.java.net.HttpURLConnection) url).disconnect();
                    iA1 = 0;
                    url = null;
                case 10:
                    return url;
            }
        }
    }

    /** D(I)LS2/a; */
    public static Object D(Object self, int readTimeout) throws Throwable {
        Object oA1 = null;
        ((api.S2.a) self).readTimeout = readTimeout;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.Intrinsics.d(self, oA1);
        return self;
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.a) self).requestResult;
                    i0 = ((api.S2.RequestResult) o0).getResponseCode();
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o0 = ((api.S2.a) self).fallbackDomain;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.R2.Fallback.b;
                    o1 = ((api.R2.Fallback$a) o1).a();
                    o0 = ((api.R2.Fallback) o1).d(o0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = ((api.S2.a) self).getBaseUrl();
                    o2 = api.V7.Regex$k.$allocate();
                    o3 = ".*\\://?([^\\/]+)";
                    ((api.V7.Regex$k) o2).$init(o3);
                    o1 = ((api.V7.Regex$k) o2).h(o1, o0);
                    ((api.S2.a) self).setBaseUrl(o1);
                    o1 = api.S2.Http$l.a;
                    o1 = ((api.S2.Http$a) o1).getLOG();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Retrying with fallback ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).debug(o0);
                    i0 = 1;
                    return i0;
                case 9:
                    return i2;
            }
        }
    }

    /** F(Ljava/lang/String;)V */
    public static void setBaseUrl(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.S2.a) self).baseUrl = arg1;
        return;
    }

    /** G(Ljava/net/URL;)V */
    public static void setUrl(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.S2.a) self).url = arg1;
        return;
    }

    /** H(I)LS2/a; */
    public static Object H(Object self, int socketTimeout) throws Throwable {
        Object oA1 = null;
        ((api.S2.a) self).socketTimeout = socketTimeout;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.Intrinsics.d(self, oA1);
        return self;
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S2.a) self).l();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.S2.a) self).C();
                case 2:
                    i0 = ((api.S2.a) self).E();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.S2.a) self).requestResult;
                    ((api.S2.RequestResult) o0).e();
                    ((api.S2.a) self).C();
                case 4:
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)LS2/r; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.S2.a) self).p(arg1);
        return arg1;
    }

    /** b(Z)LS2/r; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.S2.a) self).A(arg1);
        return oA1;
    }

    /** c(Ljava/lang/String;)LS2/r; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.S2.a) self).j(arg1);
        return arg1;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)LS2/r; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.S2.a) self).g(arg1, arg2);
        return arg1;
    }

    /** e(I)LS2/r; */
    public static Object e(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.S2.a) self).H(arg1);
        return oA1;
    }

    /** f(I)LS2/r; */
    public static Object f(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.S2.a) self).D(arg1);
        return oA1;
    }

    /** g(Ljava/lang/String;Ljava/lang/String;)LS2/a; */
    public static Object g(Object self, Object name, Object value) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(value, o0);
        o0 = ((api.S2.a) self).customHeaders;
        ((api.java.util.Map) o0).put(name, value);
        name = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.Intrinsics.d(self, name);
        return self;
    }

    /** h(Ljava/net/HttpURLConnection;Ljava/lang/String;Ljava/lang/String;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.a) self).customHeaders;
                    o0 = ((api.java.util.Map) o0).keySet();
                    i0 = ((api.java.util.Set) o0).contains(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.java.net.URLConnection) arg1).setRequestProperty(arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** i(Ljava/net/HttpURLConnection;Ljava/util/Map;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "defaultHeaders";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "User-Agent";
                    o1 = ((api.java.util.Map) arg2).get(o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.S2.a) self).t();
                    ((api.java.util.Map) arg2).put(o0, o1);
                case 2:
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.S2.a) self).h(arg1, o1, o0);
                    block = 3; continue;
                case 5:
                    arg2 = ((api.S2.a) self).customHeaders;
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 6:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.java.net.URLConnection) arg1).setRequestProperty(o1, o0);
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** j(Ljava/lang/String;)LS2/a; */
    public static Object j(Object self, Object baseUrl) throws Throwable {
        Object o0 = null;
        o0 = "baseUrl";
        api.kotlin.jvm.internal.Intrinsics.f(baseUrl, o0);
        ((api.S2.a) self).setBaseUrl(baseUrl);
        baseUrl = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.Intrinsics.d(self, baseUrl);
        return self;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.S2.a) self).k();
                        o1 = api.java.net.URL.$allocate();
                        o2 = ((api.S2.a) self).getBaseUrl();
                        ((api.java.net.URL) o1).$init(o2);
                        ((api.S2.a) self).setUrl(o1);
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.m6.UninitializedPropertyAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i0 = 1;
                    block = 7; continue;
                case 3:
                    o1 = caughtError;
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    block = 6; continue;
                case 5:
                    o2 = ((api.S2.a) self).requestResult;
                    o3 = api.S2.Exceptions$b.$allocate();
                    ((api.S2.Exceptions$b) o3).$init(o1);
                    ((api.S2.RequestResult) o2).setException(o3);
                    block = 7; continue;
                case 6:
                    o2 = ((api.S2.a) self).requestResult;
                    ((api.S2.RequestResult) o2).setException(o1);
                case 7:
                    return i0;
            }
        }
    }

    /** m(Ljava/net/HttpURLConnection;Ljava/lang/Exception;Ljava/lang/String;JLjava/nio/charset/Charset;)V */
    public static void m(Object self, Object connection, Object ex, Object logErrorMessage, long postDataLength, Object charset) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ex";
                    api.kotlin.jvm.internal.Intrinsics.f(ex, o0);
                    o0 = "logErrorMessage";
                    api.kotlin.jvm.internal.Intrinsics.f(logErrorMessage, o0);
                    o0 = "charset";
                    api.kotlin.jvm.internal.Intrinsics.f(charset, o0);
                    i0 = ((api.S2.a) self).onlyOnSuccess;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    connection = ((api.S2.a) self).requestResult;
                    ((api.S2.RequestResult) connection).setException(ex);
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (connection == null) { block = 14; continue; }
                case 3:
                    try {
                        o1 = api.C2.CountingInputStream.$allocate();
                        connection = ((api.java.net.HttpURLConnection) connection).getErrorStream();
                        o2 = "getErrorStream(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(connection, o2);
                        ((api.C2.CountingInputStream) o1).$init(connection);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        connection = ((api.S2.a) self).requestResult;
                        charset = api.A2.InputStreamExtensions.a(o1, charset);
                        ((api.S2.RequestResult) connection).setResponse(charset);
                        connection = api.S2.Http$l.a;
                        charset = ((api.S2.a) self).getUrl();
                        ((api.S2.Http$a) connection).c(charset, o1, postDataLength);
                        connection = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        api.y6.Closeable.a(o1, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 13; continue;
                case 7:
                    connection = caughtError;
                    block = 12; continue;
                case 8:
                    connection = caughtError;
                case 9:
                    try {
                        throw (Throwable) connection;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    oA4 = caughtError;
                case 11:
                    try {
                        api.y6.Closeable.a(o1, connection);
                        throw (Throwable) oA4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    oA4 = api.S2.Http$l.a;
                    oA4 = ((api.S2.Http$a) oA4).getLOG();
                    ((api.F2.Logger) oA4).error(logErrorMessage, connection);
                    logErrorMessage = ((api.S2.a) self).requestResult;
                    ((api.S2.RequestResult) logErrorMessage).setException(connection);
                case 13:
                    o0 = api.m6.Unit.a;
                case 14:
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    connection = ((api.S2.a) self).requestResult;
                    ((api.S2.RequestResult) connection).setException(ex);
                case 16:
                    return;
            }
        }
    }

    /** o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V */
    public static void o(Object self, Object connection, Object closeables) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "closeables";
                    api.kotlin.jvm.internal.Intrinsics.f(closeables, o0);
                    i0 = java.lang.reflect.Array.getLength(closeables);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) closeables)[i1];
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    api.A2.CloseableExtensions.a(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    if (connection == null) { block = 7; continue; }
                case 6:
                    ((api.java.net.HttpURLConnection) connection).disconnect();
                case 7:
                    return;
            }
        }
    }

    /** p(Ljava/lang/String;)LS2/a; */
    public static Object p(Object self, Object fallbackDomain) throws Throwable {
        Object o0 = null;
        o0 = "fallbackDomain";
        api.kotlin.jvm.internal.Intrinsics.f(fallbackDomain, o0);
        ((api.S2.a) self).fallbackDomain = fallbackDomain;
        fallbackDomain = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.Intrinsics.d(self, fallbackDomain);
        return self;
    }

    /** q()Ljava/lang/String; */
    public static Object getBaseUrl(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.a) self).baseUrl;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "baseUrl";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** r()Ljava/nio/charset/Charset; */
    public static Object getCharset(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a) self).charset;
        return o0;
    }

    /** s()Ljava/util/Map; */
    public static Object getCustomHeaders(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a) self).customHeaders;
        return o0;
    }

    /** t()Ljava/lang/String; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S2.HttpBuilder$r.a;
                    o1 = ((api.S2.HttpBuilder$a) o0).getAppName();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.S2.HttpBuilder$a) o0).getAppVersion();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = i3;
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    o4 = ((api.S2.a) self).appName;
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    o5 = ((api.S2.a) self).appVersion;
                    if (o5 == null) { block = 7; continue; }
                case 6:
                    i2 = i3;
                case 7:
                    if (i1 != 0) { block = 10; continue; }
                case 8:
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.S2.a) self).userAgent;
                    return o0;
                case 10:
                    o1 = "/";
                    if (i2 == 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.S2.a) self).appVersion;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                case 12:
                    o3 = o0;
                    block = 14; continue;
                case 13:
                    o2 = ((api.S2.HttpBuilder$a) o0).getAppName();
                    o0 = ((api.S2.HttpBuilder$a) o0).getAppVersion();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 12; continue;
                case 14:
                    try {
                        o0 = "http.agent";
                        o1 = api.java.lang.System.getProperty(o0);
                        if (o1 == null) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 15:
                    try {
                        o2 = " (";
                        i5 = 4;
                        i6 = 0;
                        o6 = null;
                        i4 = 0;
                        o4 = null;
                        o0 = api.V7.o.w0(o1, o2, o3, o4, i5, o6);
                        if (o0 == null) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 16:
                    try {
                        o1 = api.V7.Regex$k.$allocate();
                        o2 = "[^!-~\\s]";
                        ((api.V7.Regex$k) o1).$init(o2);
                        o2 = "";
                        o0 = ((api.V7.Regex$k) o1).f(o0, o2);
                        if (o0 != null) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    try {
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o0 = caughtError;
                        block = 21; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 19:
                    try {
                        o0 = ((api.S2.a) self).userAgent;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 20:
                    block = 22; continue;
                case 21:
                    o1 = api.S2.Http$l.a;
                    o1 = ((api.S2.Http$a) o1).getLOG();
                    o2 = "Failed to get \"http.agent\" from system properties";
                    ((api.F2.Logger) o1).warn(o2, o0);
                    o0 = ((api.S2.a) self).userAgent;
                case 22:
                    return o0;
            }
        }
    }

    /** u()Z */
    public static int getOnlyOnSuccess(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.a) self).onlyOnSuccess;
        return i0;
    }

    /** v()LS2/v; */
    public static Object getRequestResult(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a) self).requestResult;
        return o0;
    }

    /** w()I */
    public static int getReadTimeout(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.a) self).readTimeout;
        return i0;
    }

    /** x()LS2/v; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.S2.a) self).I();
                    o0 = ((api.S2.a) self).requestResult;
                    o0 = ((api.S2.RequestResult) o0).getException();
                    i0 = (o0 instanceof api.S2.Exceptions$b ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.S2.a) self).requestResult;
                    o1 = ((api.S2.a) self).getBaseUrl();
                    ((api.S2.RequestResult) o0).setUrl(o1);
                case 2:
                    o0 = ((api.S2.a) self).requestResult;
                    return o0;
            }
        }
    }

    /** y()I */
    public static int getSocketTimeout(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.a) self).socketTimeout;
        return i0;
    }

    /** z()Ljava/net/URL; */
    public static Object getUrl(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.a) self).url;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }
}
