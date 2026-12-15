package lowered.Q3;

/** HttpRequest.kt (Q3.f) */
public final class HttpRequest {
    public String url;
    /** LQ3/j; */
    public Object method;
    /** Ljava/util/Map; */
    public Object headers;
    /** LQ3/g; */
    public Object body;
    /** LQ3/k; */
    public Object options;
    /** LQ3/n; */
    public Object responseSink;

    /** <init>(Ljava/lang/String;LQ3/j;Ljava/util/Map;LQ3/g;LQ3/k;LQ3/n;)V */
    public static void initialize(Object self, Object url, Object method, Object headers, Object body, Object options, Object responseSink) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = "method";
        api.kotlin.jvm.internal.Intrinsics.g(method, o0);
        o0 = "headers";
        api.kotlin.jvm.internal.Intrinsics.g(headers, o0);
        o0 = "body";
        api.kotlin.jvm.internal.Intrinsics.g(body, o0);
        o0 = "options";
        api.kotlin.jvm.internal.Intrinsics.g(options, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Q3.HttpRequest) self).url = url;
        ((api.Q3.HttpRequest) self).method = method;
        ((api.Q3.HttpRequest) self).headers = headers;
        ((api.Q3.HttpRequest) self).body = body;
        ((api.Q3.HttpRequest) self).options = options;
        ((api.Q3.HttpRequest) self).responseSink = responseSink;
        return;
    }

    /** <init>(Ljava/lang/String;LQ3/j;Ljava/util/Map;LQ3/g;LQ3/k;LQ3/n;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int iA3 = 0, iA6 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 4;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.f7.L.h();
                case 2:
                    o3 = arg3;
                    iA3 = arg7 & 8;
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    arg4 = api.Q3.HttpRequestBody$a.a;
                case 4:
                    o4 = arg4;
                    iA3 = arg7 & 16;
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    arg3 = api.Q3.HttpRequestOptions.f;
                    arg5 = ((api.Q3.HttpRequestOptions$a) arg3).a();
                case 6:
                    o5 = arg5;
                    iA3 = arg7 & 32;
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    iA6 = 0;
                    arg6 = null;
                case 8:
                    o6 = arg6;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.Q3.HttpRequest) o0).$init(o1, o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** a()LQ3/g; */
    public static Object getBody(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q3.HttpRequest) self).body;
        return o0;
    }

    /** b()Ljava/util/Map; */
    public static Object getHeaders(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q3.HttpRequest) self).headers;
        return o0;
    }

    /** c()LQ3/j; */
    public static Object getMethod(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q3.HttpRequest) self).method;
        return o0;
    }

    /** d()LQ3/k; */
    public static Object getOptions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q3.HttpRequest) self).options;
        return o0;
    }

    /** e()LQ3/n; */
    public static Object getResponseSink(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q3.HttpRequest) self).responseSink;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.Q3.HttpRequest ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.Q3.HttpRequest.class);
                    o1 = ((api.Q3.HttpRequest) self).url;
                    o3 = ((api.Q3.HttpRequest) other).url;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.Q3.HttpRequest) self).method;
                    o3 = ((api.Q3.HttpRequest) other).method;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.Q3.HttpRequest) self).headers;
                    o3 = ((api.Q3.HttpRequest) other).headers;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.Q3.HttpRequest) self).body;
                    o3 = ((api.Q3.HttpRequest) other).body;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.Q3.HttpRequest) self).options;
                    o3 = ((api.Q3.HttpRequest) other).options;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.Q3.HttpRequest) self).responseSink;
                    other = ((api.Q3.HttpRequest) other).responseSink;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q3.HttpRequest) self).url;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.HttpRequest) self).url;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.Q3.HttpRequest) self).method;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.Q3.HttpRequest) self).headers;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.Q3.HttpRequest) self).body;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.Q3.HttpRequest) self).options;
                    i1 = ((api.Q3.HttpRequestOptions) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.Q3.HttpRequest) self).responseSink;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.Q3.HttpRequest) self).url;
        o1 = ((api.Q3.HttpRequest) self).method;
        o2 = ((api.Q3.HttpRequest) self).headers;
        o3 = ((api.Q3.HttpRequest) self).body;
        o4 = ((api.Q3.HttpRequest) self).options;
        o5 = ((api.Q3.HttpRequest) self).responseSink;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "HttpRequest(url=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ", method=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o1);
        o0 = ", headers=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o2);
        o0 = ", body=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o3);
        o0 = ", options=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o4);
        o0 = ", responseSink=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
