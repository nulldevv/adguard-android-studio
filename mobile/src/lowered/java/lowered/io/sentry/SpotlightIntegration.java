package lowered.io.sentry;

/** SpotlightIntegration.java (io.sentry.SpotlightIntegration) */
public final class SpotlightIntegration {
    /** Lio/sentry/q2; */
    public Object e;
    /** Lio/sentry/ILogger; */
    public Object i;
    /** Lio/sentry/Y; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.io.sentry.NoOpLogger.e();
        ((api.io.sentry.SpotlightIntegration) self).i = o0;
        o0 = api.io.sentry.NoOpSentryExecutorService.e();
        ((api.io.sentry.SpotlightIntegration) self).j = o0;
        return;
    }

    /** i(Lio/sentry/SpotlightIntegration;Lio/sentry/B1;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.SpotlightIntegration) arg1).K(arg2);
        return;
    }

    /** D()Ljava/lang/String; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SpotlightIntegration) self).e;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryOptions) o0).getSpotlightConnectionUrl();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.SpotlightIntegration) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getSpotlightConnectionUrl();
                    return o0;
                case 3:
                    i0 = api.io.sentry.util.Platform.a();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = "http://10.0.2.2:8969/stream";
                    return o0;
                case 5:
                    o0 = "http://localhost:8969/stream";
                    return o0;
            }
        }
    }

    /** K(Lio/sentry/B1;)V */
    public static void K(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SpotlightIntegration) self).N(arg1);
        return;
    }

    /** N(Lio/sentry/B1;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Envelope sent to spotlight: %d";
                case 1:
                    try {
                        o1 = ((api.io.sentry.SpotlightIntegration) self).e;
                        if (o1 == null) { block = 31; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.SpotlightIntegration) self).D();
                        o1 = ((api.io.sentry.SpotlightIntegration) self).p(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.net.URLConnection) o1).getOutputStream();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        o3 = api.java.util.zip.GZIPOutputStream.$allocate();
                        ((api.java.util.zip.GZIPOutputStream) o3).$init(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.io.sentry.SpotlightIntegration) self).e;
                        o4 = ((api.io.sentry.SentryOptions) o4).getSerializer();
                        ((api.io.sentry.ISerializer) o4).b(arg1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 6:
                    try {
                        ((api.java.io.OutputStream) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 7:
                    if (o2 == null) { block = 11; continue; }
                case 8:
                    try {
                        ((api.java.io.OutputStream) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg1 = caughtError;
                    block = 28; continue;
                case 11:
                    try {
                        iA1 = ((api.java.net.HttpURLConnection) o1).getResponseCode();
                        o2 = ((api.io.sentry.SpotlightIntegration) self).i;
                        o3 = api.io.sentry.SentryLevel.DEBUG;
                        arg1 = api.java.lang.Integer.valueOf(iA1);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        ((api.io.sentry.ILogger) o2).c(o3, o0, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        ((api.io.sentry.SpotlightIntegration) self).n(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 33; continue;
                case 14:
                    arg1 = caughtError;
                    block = 32; continue;
                case 15:
                    arg1 = caughtError;
                    block = 22; continue;
                case 16:
                    arg1 = caughtError;
                case 17:
                    try {
                        ((api.java.io.OutputStream) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 21; continue;
                case 19:
                    o3 = caughtError;
                case 20:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 21:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 22:
                    if (o2 == null) { block = 27; continue; }
                case 23:
                    try {
                        ((api.java.io.OutputStream) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    block = 27; continue;
                case 25:
                    o2 = caughtError;
                case 26:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 27:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 28:
                    try {
                        o2 = ((api.io.sentry.SpotlightIntegration) self).i;
                        o3 = api.io.sentry.SentryLevel.ERROR;
                        o4 = "An exception occurred while submitting the envelope to the Sentry server.";
                        ((api.io.sentry.ILogger) o2).b(o3, o4, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    try {
                        iA1 = ((api.java.net.HttpURLConnection) o1).getResponseCode();
                        o2 = ((api.io.sentry.SpotlightIntegration) self).i;
                        o3 = api.io.sentry.SentryLevel.DEBUG;
                        arg1 = api.java.lang.Integer.valueOf(iA1);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        ((api.io.sentry.ILogger) o2).c(o3, o0, arg1);
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 30:
                    try {
                        arg1 = caughtError;
                        i2 = ((api.java.net.HttpURLConnection) o1).getResponseCode();
                        o3 = ((api.io.sentry.SpotlightIntegration) self).i;
                        o4 = api.io.sentry.SentryLevel.DEBUG;
                        o2 = api.java.lang.Integer.valueOf(i2);
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        ((api.io.sentry.ILogger) o3).c(o4, o0, o2);
                        ((api.io.sentry.SpotlightIntegration) self).n(o1);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 31:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = "SentryOptions are required to send envelopes.";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 32:
                    o0 = ((api.io.sentry.SpotlightIntegration) self).i;
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "An exception occurred while creating the connection to spotlight.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 33:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SpotlightIntegration) self).j;
                    l1 = 0L;
                    ((api.io.sentry.ISentryExecutorService) o0).a(l1);
                    o0 = ((api.io.sentry.SpotlightIntegration) self).e;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryOptions) o0).getBeforeEnvelopeCallback();
                    if (o0 != self) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.SpotlightIntegration) self).e;
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.SentryOptions) o0).setBeforeEnvelopeCallback(o1);
                case 3:
                    return;
            }
        }
    }

    /** f(Lio/sentry/B1;Lio/sentry/C;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg2 = ((api.io.sentry.SpotlightIntegration) self).j;
                        o0 = api.io.sentry.Q2.$allocate();
                        ((api.io.sentry.Q2) o0).$init(self, arg1);
                        ((api.io.sentry.ISentryExecutorService) arg2).submit(o0);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SpotlightIntegration) self).i;
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    o1 = "Spotlight envelope submission rejected.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** n(Ljava/net/HttpURLConnection;)V */
    public static void n(Object self, Object arg1) throws Throwable {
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

    /** p(Ljava/lang/String;)Ljava/net/HttpURLConnection; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        arg1 = api.java.net.URI.create(arg1);
        arg1 = ((api.java.net.URI) arg1).toURL();
        arg1 = ((api.java.net.URL) arg1).openConnection();
        arg1 = bridge.Runtime.cast(arg1, api.java.net.HttpURLConnection.class);
        i0 = 1000;
        ((api.java.net.URLConnection) arg1).setReadTimeout(i0);
        ((api.java.net.URLConnection) arg1).setConnectTimeout(i0);
        o0 = "POST";
        ((api.java.net.HttpURLConnection) arg1).setRequestMethod(o0);
        i0 = 1;
        ((api.java.net.URLConnection) arg1).setDoOutput(i0);
        o0 = "Content-Encoding";
        o1 = "gzip";
        ((api.java.net.URLConnection) arg1).setRequestProperty(o0, o1);
        o0 = "Content-Type";
        o1 = "application/x-sentry-envelope";
        ((api.java.net.URLConnection) arg1).setRequestProperty(o0, o1);
        o0 = "Accept";
        o1 = "application/json";
        ((api.java.net.URLConnection) arg1).setRequestProperty(o0, o1);
        o0 = "Connection";
        o1 = "close";
        ((api.java.net.URLConnection) arg1).setRequestProperty(o0, o1);
        ((api.java.net.URLConnection) arg1).connect();
        return arg1;
    }

    /** v(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.SpotlightIntegration) self).e = arg2;
                    arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    ((api.io.sentry.SpotlightIntegration) self).i = arg1;
                    arg1 = ((api.io.sentry.SentryOptions) arg2).getBeforeEnvelopeCallback();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.io.sentry.SentryOptions) arg2).isEnableSpotlight();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.io.sentry.SentryExecutorService.$allocate();
                    ((api.io.sentry.SentryExecutorService) arg1).$init();
                    ((api.io.sentry.SpotlightIntegration) self).j = arg1;
                    ((api.io.sentry.SentryOptions) arg2).setBeforeEnvelopeCallback(self);
                    arg1 = ((api.io.sentry.SpotlightIntegration) self).i;
                    arg2 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "SpotlightIntegration enabled.";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.io.sentry.SpotlightIntegration) self).i;
                    arg2 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "SpotlightIntegration is not enabled. BeforeEnvelopeCallback is already set or spotlight is not enabled.";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                case 4:
                    return;
            }
        }
    }
}
