package lowered.Y2;

/** CoreLibsHttpRequestHelper.kt (Y2.e) */
public final class CoreLibsHttpRequestHelper {
    /** LQ3/a; */
    public Object httpClient;
    /** Ljava/lang/Exception; */
    public Object exception;

    /** <init>(LQ3/a;)V */
    public static void initialize(Object self, Object httpClient) throws Throwable {
        Object o0 = null;
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.g(httpClient, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Y2.CoreLibsHttpRequestHelper) self).httpClient = httpClient;
        return;
    }

    /** a(LQ3/l;Ljava/lang/String;)I */
    public static int a(Object self, Object arg1, Object method) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.HttpResponse) arg1).b();
                    if (o0 != null) { block = 7; continue; }
                case 1:
                    i0 = ((api.Q3.HttpResponse) arg1).c();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.lang.Number) o0).intValue();
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    return iA1;
                case 6:
                    o0 = api.java.io.IOException.$allocate();
                    iA1 = ((api.Q3.HttpResponse) arg1).c();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown response code for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(method);
                    method = " request: ";
                    ((api.java.lang.StringBuilder) o1).append(method);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 7:
                    method = ((api.Q3.HttpResponse) arg1).b();
                    ((api.Y2.CoreLibsHttpRequestHelper) self).exception = method;
                    method = api.java.io.IOException.$allocate();
                    arg1 = ((api.Q3.HttpResponse) arg1).b();
                    ((api.java.io.IOException) method).$init$2(arg1);
                    throw (Throwable) method;
            }
        }
    }

    /** b()Ljava/lang/Exception; */
    public static Object getException(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y2.CoreLibsHttpRequestHelper) self).exception;
        return o0;
    }

    /** get(Ljava/lang/String;Ljava/io/OutputStream;)I */
    public static int get(Object self, Object url, Object out) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = "out";
                    api.kotlin.jvm.internal.Intrinsics.g(out, o0);
                case 1:
                    try {
                        o1 = ((api.Y2.CoreLibsHttpRequestHelper) self).httpClient;
                        o3 = api.Q3.OutputStreamHttpResponseSink.$allocate();
                        ((api.Q3.OutputStreamHttpResponseSink) o3).$init(out);
                        i5 = 4;
                        i6 = 0;
                        o6 = null;
                        i4 = 0;
                        o4 = null;
                        o2 = url;
                        url = api.Q3.HttpClient$a.d(o1, o2, o3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.x3.CloseableExtensions.a(out);
                    out = "GET";
                    iA1 = ((api.Y2.CoreLibsHttpRequestHelper) self).a(url, out);
                    return iA1;
                case 3:
                    url = caughtError;
                    api.x3.CloseableExtensions.a(out);
                    throw (Throwable) url;
            }
        }
    }

    /** post(Ljava/lang/String;[BLjava/io/OutputStream;)I */
    public static int post(Object self, Object url, Object body, Object out) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = "body";
                    api.kotlin.jvm.internal.Intrinsics.g(body, o0);
                    o0 = "out";
                    api.kotlin.jvm.internal.Intrinsics.g(out, o0);
                case 1:
                    try {
                        o0 = ((api.Y2.CoreLibsHttpRequestHelper) self).httpClient;
                        o10 = api.Q3.HttpRequest.$allocate();
                        o3 = api.Q3.HttpRequestMethod.POST;
                        o5 = api.Q3.HttpRequestBody$e.$allocate();
                        i1 = 2;
                        i2 = 0;
                        o2 = null;
                        ((api.Q3.HttpRequestBody$e) o5).$init(body, o2, i1, o2);
                        o7 = api.Q3.OutputStreamHttpResponseSink.$allocate();
                        ((api.Q3.OutputStreamHttpResponseSink) o7).$init(out);
                        i8 = 20;
                        i9 = 0;
                        o9 = null;
                        i4 = 0;
                        o4 = null;
                        i6 = 0;
                        o6 = null;
                        o1 = o10;
                        o2 = url;
                        ((api.Q3.HttpRequest) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
                        url = ((api.Q3.HttpClient) o0).a(o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.x3.CloseableExtensions.a(out);
                    body = "POST";
                    iA1 = ((api.Y2.CoreLibsHttpRequestHelper) self).a(url, body);
                    return iA1;
                case 3:
                    url = caughtError;
                    api.x3.CloseableExtensions.a(out);
                    throw (Throwable) url;
            }
        }
    }
}
