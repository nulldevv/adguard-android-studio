package lowered.R4;

/** DefaultLottieFetchResult.java (R4.a) */
public final class DefaultLottieFetchResult {
    /** Ljava/net/HttpURLConnection; */
    public Object e;

    /** <init>(Ljava/net/HttpURLConnection;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.R4.DefaultLottieFetchResult) self).e = arg1;
        return;
    }

    /** a0()Ljava/lang/String; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R4.DefaultLottieFetchResult) self).e;
        o0 = ((api.java.net.URLConnection) o0).getContentType();
        return o0;
    }

    /** c0()Ljava/lang/String; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.R4.DefaultLottieFetchResult) self).u0();
                        if (i0 == 0) { block = 2; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        i0 = 0;
                        o0 = null;
                        block = 3; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Unable to fetch ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.R4.DefaultLottieFetchResult) self).e;
                        o1 = ((api.java.net.URLConnection) o1).getURL();
                        ((api.java.lang.StringBuilder) o0).append$2(o1);
                        o1 = ". Failed with ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.R4.DefaultLottieFetchResult) self).e;
                        i1 = ((api.java.net.HttpURLConnection) o1).getResponseCode();
                        ((api.java.lang.StringBuilder) o0).append(i1);
                        o1 = "\n";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.R4.DefaultLottieFetchResult) self).e;
                        o1 = ((api.R4.DefaultLottieFetchResult) self).f(o1);
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    o0 = caughtError;
                    o1 = "get error failed ";
                    api.U4.Logger.d(o1, o0);
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    return o0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R4.DefaultLottieFetchResult) self).e;
        ((api.java.net.HttpURLConnection) o0).disconnect();
        return;
    }

    /** f(Ljava/net/HttpURLConnection;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.BufferedReader.$allocate();
                    o1 = api.java.io.InputStreamReader.$allocate();
                    arg1 = ((api.java.net.HttpURLConnection) arg1).getErrorStream();
                    ((api.java.io.InputStreamReader) o1).$init(arg1);
                    ((api.java.io.BufferedReader) o0).$init(o1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                case 1:
                    try {
                        o1 = ((api.java.io.BufferedReader) o0).readLine();
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.java.lang.StringBuilder) arg1).append(o1);
                        i1 = 10;
                        ((api.java.lang.StringBuilder) arg1).append$2(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 1; continue;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        ((api.java.io.BufferedReader) o0).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 7:
                    try {
                        ((api.java.io.BufferedReader) o0).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** h0()Ljava/io/InputStream; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R4.DefaultLottieFetchResult) self).e;
        o0 = ((api.java.net.URLConnection) o0).getInputStream();
        return o0;
    }

    /** u0()Z */
    public static int u0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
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
                        o1 = ((api.R4.DefaultLottieFetchResult) self).e;
                        i1 = ((api.java.net.HttpURLConnection) o1).getResponseCode();
                        i1 = i1 / 100;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    i2 = 2;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i0 = 1;
                case 4:
                    return i0;
            }
        }
    }
}
