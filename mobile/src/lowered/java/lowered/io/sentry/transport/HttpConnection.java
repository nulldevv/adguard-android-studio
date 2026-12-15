package lowered.io.sentry.transport;

/** HttpConnection.java (io.sentry.transport.o) */
public final class HttpConnection {
    /** Ljava/nio/charset/Charset; */
    public static Object e;
    /** Ljava/net/Proxy; */
    public Object a;
    /** Lio/sentry/b1; */
    public Object b;
    /** Lio/sentry/q2; */
    public Object c;
    /** Lio/sentry/transport/z; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.transport.HttpConnection.e = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/b1;Lio/sentry/transport/m;Lio/sentry/transport/z;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.io.sentry.transport.HttpConnection) self).b = arg2;
                    ((api.io.sentry.transport.HttpConnection) self).c = arg1;
                    ((api.io.sentry.transport.HttpConnection) self).d = arg4;
                    arg2 = ((api.io.sentry.SentryOptions) arg1).getProxy();
                    arg2 = ((api.io.sentry.transport.HttpConnection) self).g(arg2);
                    ((api.io.sentry.transport.HttpConnection) self).a = arg2;
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    arg2 = ((api.io.sentry.SentryOptions) arg1).getProxy();
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    arg2 = ((api.io.sentry.SentryOptions) arg1).getProxy();
                    arg2 = ((api.io.sentry.SentryOptions$i) arg2).e();
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getProxy();
                    arg1 = ((api.io.sentry.SentryOptions$i) arg1).b();
                    if (arg2 == null) { block = 5; continue; }
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg4 = api.io.sentry.transport.ProxyAuthenticator.$allocate();
                    ((api.io.sentry.transport.ProxyAuthenticator) arg4).$init(arg2, arg1);
                    ((api.io.sentry.transport.AuthenticatorWrapper) arg3).b(arg4);
                case 5:
                    return;
            }
        }
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/b1;Lio/sentry/transport/z;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.transport.AuthenticatorWrapper.a();
        ((api.io.sentry.transport.HttpConnection) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** a(Ljava/net/HttpURLConnection;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.net.URLConnection) arg1).getInputStream();
                        ((api.java.io.InputStream) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    ((api.java.net.HttpURLConnection) arg1).disconnect();
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    ((api.java.net.HttpURLConnection) arg1).disconnect();
                    throw (Throwable) o0;
                case 3:
                    return;
            }
        }
    }

    /** b()Ljava/net/HttpURLConnection; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.HttpConnection) self).e();
                    o1 = ((api.io.sentry.transport.HttpConnection) self).b;
                    o1 = ((api.io.sentry.RequestDetails) o1).a();
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.java.net.URLConnection) o0).setRequestProperty(o3, o2);
                    block = 1; continue;
                case 3:
                    o1 = "POST";
                    ((api.java.net.HttpURLConnection) o0).setRequestMethod(o1);
                    i1 = 1;
                    ((api.java.net.URLConnection) o0).setDoOutput(i1);
                    o1 = "Content-Encoding";
                    o2 = "gzip";
                    ((api.java.net.URLConnection) o0).setRequestProperty(o1, o2);
                    o1 = "Content-Type";
                    o2 = "application/x-sentry-envelope";
                    ((api.java.net.URLConnection) o0).setRequestProperty(o1, o2);
                    o1 = "Accept";
                    o2 = "application/json";
                    ((api.java.net.URLConnection) o0).setRequestProperty(o1, o2);
                    o1 = "Connection";
                    o2 = "close";
                    ((api.java.net.URLConnection) o0).setRequestProperty(o1, o2);
                    o1 = ((api.io.sentry.transport.HttpConnection) self).c;
                    i1 = ((api.io.sentry.SentryOptions) o1).getConnectionTimeoutMillis();
                    ((api.java.net.URLConnection) o0).setConnectTimeout(i1);
                    o1 = ((api.io.sentry.transport.HttpConnection) self).c;
                    i1 = ((api.io.sentry.SentryOptions) o1).getReadTimeoutMillis();
                    ((api.java.net.URLConnection) o0).setReadTimeout(i1);
                    o1 = ((api.io.sentry.transport.HttpConnection) self).c;
                    o1 = ((api.io.sentry.SentryOptions) o1).getSslSocketFactory();
                    i2 = (o0 instanceof api.javax.net.ssl.HttpsURLConnection ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.javax.net.ssl.HttpsURLConnection.class);
                    ((api.javax.net.ssl.HttpsURLConnection) o2).setSSLSocketFactory(o1);
                case 6:
                    ((api.java.net.URLConnection) o0).connect();
                    return o0;
            }
        }
    }

    /** c(Ljava/net/HttpURLConnection;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.net.HttpURLConnection) arg1).getErrorStream();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 1:
                    try {
                        o0 = api.java.io.BufferedReader.$allocate();
                        o1 = api.java.io.InputStreamReader.$allocate();
                        o2 = api.io.sentry.transport.HttpConnection.e;
                        ((api.java.io.InputStreamReader) o1).$init(arg1, o2);
                        ((api.java.io.BufferedReader) o0).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 2:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        i2 = 1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.io.BufferedReader) o0).readLine();
                        if (o3 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (i2 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o2 = "\n";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        i2 = 0;
                        o2 = null;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        ((api.java.io.BufferedReader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 10:
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 12:
                    return o1;
                case 13:
                    o0 = caughtError;
                    block = 19; continue;
                case 14:
                    try {
                        ((api.java.io.BufferedReader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 18; continue;
                case 16:
                    o0 = caughtError;
                case 17:
                    try {
                        ((api.java.lang.Throwable) o1).addSuppressed(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 19:
                    if (arg1 == null) { block = 24; continue; }
                case 20:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    block = 24; continue;
                case 22:
                    arg1 = caughtError;
                case 23:
                    try {
                        ((api.java.lang.Throwable) o0).addSuppressed(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    try {
                        throw (Throwable) o0;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    arg1 = "Failed to obtain error message while analyzing send failure.";
                    return arg1;
            }
        }
    }

    /** d(I)Z */
    public static int d(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 200;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** e()Ljava/net/HttpURLConnection; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.HttpConnection) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.transport.HttpConnection) self).b;
                    o0 = ((api.io.sentry.RequestDetails) o0).b();
                    o0 = ((api.java.net.URL) o0).openConnection();
                    block = 3; continue;
                case 2:
                    o0 = ((api.io.sentry.transport.HttpConnection) self).b;
                    o0 = ((api.io.sentry.RequestDetails) o0).b();
                    o1 = ((api.io.sentry.transport.HttpConnection) self).a;
                    o0 = ((api.java.net.URL) o0).openConnection(o1);
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.net.HttpURLConnection.class);
                    return o0;
            }
        }
    }

    /** f(Ljava/net/HttpURLConnection;)Lio/sentry/transport/B; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        i1 = ((api.java.net.HttpURLConnection) arg1).getResponseCode();
                        ((api.io.sentry.transport.HttpConnection) self).i(arg1, i1);
                        i2 = ((api.io.sentry.transport.HttpConnection) self).d(i1);
                        if (i2 != 0) { block = 8; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.io.sentry.transport.HttpConnection) self).c;
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        o3 = api.io.sentry.SentryLevel.ERROR;
                        o4 = "Request failed, API returned %s";
                        o5 = api.java.lang.Integer.valueOf(i1);
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                        ((api.io.sentry.ILogger) o2).c(o3, o4, o5);
                        o2 = ((api.io.sentry.transport.HttpConnection) self).c;
                        i2 = ((api.io.sentry.SentryOptions) o2).isDebug();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.io.sentry.transport.HttpConnection) self).c(arg1);
                        o4 = ((api.io.sentry.transport.HttpConnection) self).c;
                        o4 = ((api.io.sentry.SentryOptions) o4).getLogger();
                        o5 = "%s";
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        ((api.io.sentry.ILogger) o4).c(o3, o5, o2);
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = api.io.sentry.transport.TransportResult.b(i1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    ((api.io.sentry.transport.HttpConnection) self).a(arg1);
                    return o0;
                case 8:
                    try {
                        o1 = ((api.io.sentry.transport.HttpConnection) self).c;
                        o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                        o2 = api.io.sentry.SentryLevel.DEBUG;
                        o3 = "Envelope sent successfully.";
                        o4 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                        o0 = api.io.sentry.transport.TransportResult.e();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    ((api.io.sentry.transport.HttpConnection) self).a(arg1);
                    return o0;
                case 10:
                    try {
                        o2 = ((api.io.sentry.transport.HttpConnection) self).c;
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        o3 = api.io.sentry.SentryLevel.ERROR;
                        o4 = "Error reading and logging the response stream";
                        o0 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) o2).a(o3, o1, o4, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    ((api.io.sentry.transport.HttpConnection) self).a(arg1);
                    arg1 = api.io.sentry.transport.TransportResult.a();
                    return arg1;
                case 12:
                    ((api.io.sentry.transport.HttpConnection) self).a(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** g(Lio/sentry/q2$i;)Ljava/net/Proxy; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryOptions$i) arg1).c();
                    o1 = ((api.io.sentry.SentryOptions$i) arg1).a();
                    if (o0 == null) { block = 10; continue; }
                case 2:
                    if (o1 == null) { block = 10; continue; }
                case 3:
                    try {
                        o2 = ((api.io.sentry.SentryOptions$i) arg1).d();
                        if (o2 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.io.sentry.SentryOptions$i) arg1).d();
                        block = 7; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o2 = api.java.net.Proxy$Type.HTTP;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o3 = api.java.net.InetSocketAddress.$allocate();
                        i0 = api.java.lang.Integer.parseInt(o0);
                        ((api.java.net.InetSocketAddress) o3).$init(o1, i0);
                        o0 = api.java.net.Proxy.$allocate();
                        ((api.java.net.Proxy) o0).$init(o2, o3);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    o1 = ((api.io.sentry.transport.HttpConnection) self).c;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to parse Sentry Proxy port: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    arg1 = ((api.io.sentry.SentryOptions$i) arg1).c();
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ". Proxy is ignored";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    i3 = 0;
                    o3 = null;
                    o3 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o1).a(o2, o0, arg1, o3);
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    return o0;
            }
        }
    }

    /** h(Lio/sentry/B1;)Lio/sentry/transport/B; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.HttpConnection) self).b();
                case 1:
                    try {
                        o1 = ((api.java.net.URLConnection) o0).getOutputStream();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        o2 = api.java.util.zip.GZIPOutputStream.$allocate();
                        ((api.java.util.zip.GZIPOutputStream) o2).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.io.sentry.transport.HttpConnection) self).c;
                        o3 = ((api.io.sentry.SentryOptions) o3).getSerializer();
                        ((api.io.sentry.ISerializer) o3).b(arg1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        ((api.java.io.OutputStream) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    if (o1 == null) { block = 9; continue; }
                case 6:
                    try {
                        ((api.java.io.OutputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    block = 23; continue;
                case 9:
                    arg1 = ((api.io.sentry.transport.HttpConnection) self).f(o0);
                    block = 25; continue;
                case 10:
                    arg1 = caughtError;
                    block = 17; continue;
                case 11:
                    arg1 = caughtError;
                case 12:
                    try {
                        ((api.java.io.OutputStream) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 16; continue;
                case 14:
                    o2 = caughtError;
                case 15:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    if (o1 == null) { block = 22; continue; }
                case 18:
                    try {
                        ((api.java.io.OutputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    block = 22; continue;
                case 20:
                    o1 = caughtError;
                case 21:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        o1 = ((api.io.sentry.transport.HttpConnection) self).c;
                        o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                        o2 = api.io.sentry.SentryLevel.ERROR;
                        o3 = "An exception occurred while submitting the envelope to the Sentry server.";
                        i4 = 0;
                        o4 = null;
                        o4 = new api.java.lang.Object[i4];
                        ((api.io.sentry.ILogger) o1).a(o2, arg1, o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 24:
                    block = 9; continue;
                case 25:
                    return arg1;
                case 26:
                    arg1 = caughtError;
                    ((api.io.sentry.transport.HttpConnection) self).f(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Ljava/net/HttpURLConnection;I)V */
    public static void i(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "Retry-After";
        o0 = ((api.java.net.URLConnection) arg1).getHeaderField(o0);
        o1 = "X-Sentry-Rate-Limits";
        arg1 = ((api.java.net.URLConnection) arg1).getHeaderField(o1);
        o1 = ((api.io.sentry.transport.HttpConnection) self).d;
        ((api.io.sentry.transport.RateLimiter) o1).I0(arg1, o0, arg2);
        return;
    }
}
