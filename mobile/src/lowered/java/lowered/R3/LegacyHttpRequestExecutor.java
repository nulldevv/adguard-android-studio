package lowered.R3;

/** LegacyHttpRequestExecutor.kt (R3.c) */
public final class LegacyHttpRequestExecutor {
    /** LR3/c$a; */
    public static Object a;
    /** LC3/n; */
    public static Object b;
    /** Lz7/h; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.R3.LegacyHttpRequestExecutor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.R3.LegacyHttpRequestExecutor$a) o0).$init(o1);
        api.R3.LegacyHttpRequestExecutor.a = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.R3.LegacyHttpRequestExecutor.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.R3.LegacyHttpRequestExecutor.b = o0;
        o0 = api.z7.PrimitiveRanges$h.$allocate();
        i1 = 400;
        i2 = 599;
        ((api.z7.PrimitiveRanges$h) o0).$init(i1, i2);
        api.R3.LegacyHttpRequestExecutor.c = o0;
        return;
    }

    /** <init>(LQ3/b;)V */
    public static void initialize(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(configuration, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.Q3.HttpClientConfiguration) configuration).getAppName();
                    configuration = ((api.Q3.HttpClientConfiguration) configuration).getAppVersion();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (configuration == null) { block = 3; continue; }
                case 2:
                    o1 = api.P3.HttpBuilder$r.a;
                    ((api.P3.HttpBuilder$a) o1).c(o0, configuration);
                case 3:
                    return;
            }
        }
    }

    /** a(LQ3/f;)LQ3/l; */
    public static Object a(Object self, Object request) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "request";
                    api.kotlin.jvm.internal.Intrinsics.g(request, o0);
                    o0 = ((api.Q3.HttpRequest) request).getMethod();
                    o1 = api.R3.LegacyHttpRequestExecutor$c.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    request = ((api.R3.LegacyHttpRequestExecutor) self).g(request);
                    block = 5; continue;
                case 3:
                    request = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) request).$init();
                    throw (Throwable) request;
                case 4:
                    request = ((api.R3.LegacyHttpRequestExecutor) self).e(request);
                case 5:
                    return request;
            }
        }
    }

    /** b(LQ3/g;)[B */
    public static Object b(Object self, Object body) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (body instanceof api.Q3.HttpRequestBody$e ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    body = bridge.Runtime.cast(body, api.Q3.HttpRequestBody$e.class);
                    body = ((api.Q3.HttpRequestBody$e) body).a();
                    block = 8; continue;
                case 2:
                    i0 = (body instanceof api.Q3.HttpRequestBody$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    body = bridge.Runtime.cast(body, api.Q3.HttpRequestBody$c.class);
                    body = ((api.Q3.HttpRequestBody$c) body).a();
                    body = api.N8.o.u(body);
                    block = 8; continue;
                case 4:
                    i0 = (body instanceof api.Q3.HttpRequestBody$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.x5.Urlizer.a;
                    body = bridge.Runtime.cast(body, api.Q3.HttpRequestBody$b.class);
                    body = ((api.Q3.HttpRequestBody$b) body).a();
                    o1 = api.K5.StringBuilder.$allocate();
                    ((api.K5.StringBuilder) o1).$init();
                    body = ((api.x5.Urlizer) o0).b(body, o1);
                    body = ((api.K5.StringBuilderBase) body).$toString();
                    body = api.N8.o.u(body);
                    block = 8; continue;
                case 6:
                    o0 = api.Q3.HttpRequestBody$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(body, o0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    iA1 = 0;
                    body = null;
                case 8:
                    return body;
                case 9:
                    iA1 = (body instanceof api.Q3.HttpRequestBody$d ? 1 : 0);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    body = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Handled by a dedicated path";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) body).$init(o0);
                    throw (Throwable) body;
                case 11:
                    body = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) body).$init();
                    throw (Throwable) body;
            }
        }
    }

    /** c(LP3/r;LQ3/f;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.HttpRequest) arg2).getUrl();
                    ((api.P3.HttpBuilder$r) arg1).c(o0);
                    o0 = ((api.Q3.HttpRequest) arg2).getHeaders();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.P3.HttpBuilder$r) arg1).d(o2, o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.Q3.HttpRequest) arg2).getOptions();
                    o0 = ((api.Q3.HttpRequestOptions) o0).getReadTimeoutMs();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    ((api.P3.HttpBuilder$r) arg1).f(i0);
                case 5:
                    o0 = ((api.Q3.HttpRequest) arg2).getOptions();
                    o0 = ((api.Q3.HttpRequestOptions) o0).getConnectTimeoutMs();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    ((api.P3.HttpBuilder$r) arg1).e(i0);
                case 7:
                    o0 = ((api.Q3.HttpRequest) arg2).getOptions();
                    o0 = ((api.Q3.HttpRequestOptions) o0).getFallbackDomain();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.P3.HttpBuilder$r) arg1).a(o0);
                case 9:
                    arg2 = ((api.Q3.HttpRequest) arg2).getOptions();
                    iA2 = ((api.Q3.HttpRequestOptions) arg2).getExpectSuccess();
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    iA2 = 1;
                    ((api.P3.HttpBuilder$r) arg1).b(iA2);
                case 11:
                    return;
            }
        }
    }

    /** d(LQ3/f;LQ3/g;)LQ3/l; */
    public static Object d(Object self, Object request, Object body) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.HttpRequest) request).getOptions();
                    o0 = ((api.R3.LegacyHttpRequestExecutor) self).getResponseSizeLimit(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.R3.LegacyHttpRequestExecutor.b;
                    o1 = api.x5.Urlizer.a;
                    o2 = ((api.Q3.HttpRequest) request).getUrl();
                    o1 = ((api.x5.Urlizer) o1).i(o2);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The historical POST path has no response size limit, ignoring it for \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                case 2:
                    o0 = api.P3.Http$q.$allocate();
                    ((api.P3.Http$q) o0).$init();
                    ((api.R3.LegacyHttpRequestExecutor) self).c(o0, request);
                    i1 = (body instanceof api.Q3.HttpRequestBody$b ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    body = bridge.Runtime.cast(body, api.Q3.HttpRequestBody$b.class);
                    body = ((api.Q3.HttpRequestBody$b) body).a();
                    body = ((api.java.util.Map) body).entrySet();
                    body = ((api.java.util.Set) body).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) body).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) body).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.P3.MethodsImpl$u) o0).M(o2, o1);
                    block = 4; continue;
                case 6:
                    i1 = (body instanceof api.Q3.HttpRequestBody$c ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    body = bridge.Runtime.cast(body, api.Q3.HttpRequestBody$c.class);
                    o1 = ((api.Q3.HttpRequestBody$c) body).a();
                    o1 = ((api.P3.MethodsImpl$u) o0).P(o1);
                    o1 = bridge.Runtime.cast(o1, api.P3.Http$q.class);
                    o2 = "Content-Type";
                    body = ((api.Q3.HttpRequestBody$c) body).getContentType();
                    ((api.P3.a) o1).g(o2, body);
                    block = 13; continue;
                case 8:
                    o1 = api.Q3.HttpRequestBody$a.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(body, o1);
                    if (i1 != 0) { block = 13; continue; }
                case 9:
                    i1 = (body instanceof api.Q3.HttpRequestBody$d ? 1 : 0);
                    if (i1 != 0) { block = 12; continue; }
                case 10:
                    iA2 = (body instanceof api.Q3.HttpRequestBody$e ? 1 : 0);
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    request = api.java.lang.IllegalStateException.$allocate();
                    body = "Handled by a dedicated path";
                    body = ((api.java.lang.Object) body).$toString();
                    ((api.java.lang.IllegalStateException) request).$init(body);
                    throw (Throwable) request;
                case 13:
                    body = ((api.P3.a) o0).x();
                    o0 = ((api.P3.RequestResult) body).getResponse();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o0 = api.N8.o.u(o0);
                    block = 16; continue;
                case 15:
                    i0 = 0;
                    o0 = null;
                case 16:
                    request = ((api.R3.LegacyHttpRequestExecutor) self).k(body, request, o0);
                    return request;
            }
        }
    }

    /** e(LQ3/f;)LQ3/l; */
    public static Object e(Object self, Object request) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.HttpRequest) request).getResponseSink();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o2 = api.P3.Http$m.$allocate();
                    o3 = api.R3.LegacyHttpRequestExecutor$b.$allocate();
                    ((api.R3.LegacyHttpRequestExecutor$b) o3).$init(o0);
                    ((api.P3.Http$m) o2).$init(o3);
                    ((api.R3.LegacyHttpRequestExecutor) self).c(o2, request);
                    o0 = ((api.Q3.HttpRequest) request).getOptions();
                    o0 = ((api.R3.LegacyHttpRequestExecutor) self).getResponseSizeLimit(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    l3 = ((api.java.lang.Number) o0).longValue();
                    ((api.P3.MethodsImpl$g) o2).J(l3);
                case 3:
                    o0 = ((api.P3.a) o2).x();
                    request = ((api.R3.LegacyHttpRequestExecutor) self).k(o0, request, o1);
                    return request;
                case 4:
                    o0 = api.P3.Http$p.$allocate();
                    ((api.P3.Http$p) o0).$init();
                    ((api.R3.LegacyHttpRequestExecutor) self).c(o0, request);
                    o2 = ((api.Q3.HttpRequest) request).getOptions();
                    o2 = ((api.R3.LegacyHttpRequestExecutor) self).getResponseSizeLimit(o2);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    l2 = ((api.java.lang.Number) o2).longValue();
                    ((api.P3.MethodsImpl$k) o0).J(l2);
                case 6:
                    o0 = ((api.P3.a) o0).x();
                    o2 = ((api.P3.RequestResult) o0).getResponse();
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o1 = api.N8.o.u(o2);
                case 8:
                    request = ((api.R3.LegacyHttpRequestExecutor) self).k(o0, request, o1);
                    return request;
            }
        }
    }

    /** f(LQ3/f;LQ3/g$d;)LQ3/l; */
    public static Object f(Object self, Object arg1, Object body) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.HttpRequestBody$d) body).b();
                    o0 = api.f7.q.O0(o0);
                    o0 = bridge.Runtime.cast(o0, api.Q3.HttpFilePart.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    body = "The historical Android HTTP stack sends exactly one file per multipart request";
                    arg1 = ((api.R3.LegacyHttpRequestExecutor) self).m(arg1, body);
                    return arg1;
                case 2:
                    o1 = api.P3.Http$q.$allocate();
                    ((api.P3.Http$q) o1).$init();
                    ((api.R3.LegacyHttpRequestExecutor) self).c(o1, arg1);
                    body = ((api.Q3.HttpRequestBody$d) body).a();
                    body = ((api.java.util.Map) body).entrySet();
                    body = ((api.java.util.Set) body).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) body).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) body).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.P3.MethodsImpl$u) o1).M(o3, o2);
                    block = 3; continue;
                case 5:
                    body = ((api.Q3.HttpFilePart) o0).b();
                    o2 = api.java.io.File.$allocate();
                    o3 = ((api.Q3.HttpFilePart) o0).c();
                    ((api.java.io.File) o2).$init(o3);
                    o0 = ((api.Q3.HttpFilePart) o0).a();
                    ((api.P3.MethodsImpl$u) o1).K(body, o2, o0);
                    body = ((api.P3.a) o1).x();
                    o0 = ((api.P3.RequestResult) body).getResponse();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = api.N8.o.u(o0);
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    arg1 = ((api.R3.LegacyHttpRequestExecutor) self).k(body, arg1, o0);
                    return arg1;
            }
        }
    }

    /** g(LQ3/f;)LQ3/l; */
    public static Object g(Object self, Object request) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q3.HttpRequest) request).getBody();
                    o1 = ((api.Q3.HttpRequest) request).getResponseSink();
                    i2 = (o0 instanceof api.Q3.HttpRequestBody$d ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o0 = "A multipart POST cannot stream its response through the historical Android HTTP stack";
                    request = ((api.R3.LegacyHttpRequestExecutor) self).m(request, o0);
                    block = 10; continue;
                case 3:
                    i3 = (o0 instanceof api.Q3.HttpRequestBody$e ? 1 : 0);
                    if (i3 != 0) { block = 9; continue; }
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.Q3.HttpRequestBody$d.class);
                    request = ((api.R3.LegacyHttpRequestExecutor) self).f(request, o0);
                    block = 10; continue;
                case 8:
                    request = ((api.R3.LegacyHttpRequestExecutor) self).d(request, o0);
                    block = 10; continue;
                case 9:
                    request = ((api.R3.LegacyHttpRequestExecutor) self).h(request, o1);
                case 10:
                    return request;
            }
        }
    }

    /** h(LQ3/f;LQ3/n;)LQ3/l; */
    public static Object h(Object self, Object request, Object sink) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i5 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (sink != null) { block = 2; continue; }
                case 1:
                    o1 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o1).$init();
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = o1;
                    block = 7; continue;
                case 5:
                    o2 = api.R3.LegacyHttpRequestExecutor$b.$allocate();
                    if (sink == null) { block = 24; continue; }
                case 6:
                    ((api.R3.LegacyHttpRequestExecutor$b) o2).$init(sink);
                case 7:
                    sink = api.P3.Http$o.$allocate();
                    ((api.P3.Http$o) sink).$init(o2);
                    ((api.R3.LegacyHttpRequestExecutor) self).c(sink, request);
                    o2 = ((api.Q3.HttpRequest) request).getOptions();
                    o2 = ((api.R3.LegacyHttpRequestExecutor) self).getResponseSizeLimit(o2);
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    l2 = ((api.java.lang.Number) o2).longValue();
                    ((api.P3.MethodsImpl$i) sink).K(l2);
                case 9:
                    o2 = ((api.Q3.HttpRequest) request).getBody();
                    o3 = ((api.Q3.HttpRequestBody) o2).getContentType();
                    if (o3 == null) { block = 15; continue; }
                case 10:
                    o4 = "Content-Type";
                    i5 = ((api.R3.LegacyHttpRequestExecutor) self).j(request, o4);
                    i5 = i5 ^ 1;
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o3 = o0;
                case 13:
                    if (o3 == null) { block = 15; continue; }
                case 14:
                    ((api.P3.a) sink).g(o4, o3);
                case 15:
                    o2 = ((api.R3.LegacyHttpRequestExecutor) self).b(o2);
                    if (o2 == null) { block = 17; continue; }
                case 16:
                    ((api.P3.MethodsImpl$i) sink).J(o2);
                case 17:
                    sink = ((api.P3.a) sink).x();
                    if (o1 == null) { block = 23; continue; }
                case 18:
                    o2 = ((api.P3.RequestResult) sink).getException();
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o1 = o0;
                case 21:
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    o0 = ((api.java.io.ByteArrayOutputStream) o1).toByteArray();
                case 23:
                    request = ((api.R3.LegacyHttpRequestExecutor) self).k(sink, request, o0);
                    return request;
                case 24:
                    request = api.java.lang.IllegalStateException.$allocate();
                    sink = "Required value was null.";
                    sink = ((api.java.lang.Object) sink).$toString();
                    ((api.java.lang.IllegalStateException) request).$init(sink);
                    throw (Throwable) request;
            }
        }
    }

    /** i(LQ3/k;)Ljava/lang/Long; */
    public static Object getResponseSizeLimit(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Q3.HttpRequestOptions) arg1).getResponseSizeLimitBytes();
                    arg1 = api.java.lang.Long.valueOf(l0);
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** j(LQ3/f;Ljava/lang/String;)Z */
    public static int j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.Q3.HttpRequest) arg1).getHeaders();
                    arg1 = ((api.java.util.Map) arg1).keySet();
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i2 = 1;
                    i0 = api.N8.o.x(o0, arg2, i2);
                    if (i0 == 0) { block = 4; continue; }
                case 6:
                    i1 = i2;
                case 7:
                    return i1;
            }
        }
    }

    /** k(LP3/v;LQ3/f;[B)LQ3/l; */
    public static Object k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P3.RequestResult) arg1).getResponseCode();
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i5 = i1;
                    block = 3; continue;
                case 2:
                    i1 = ((api.P3.RequestResult) arg1).getResponseCode();
                    block = 1; continue;
                case 3:
                    o0 = ((api.P3.RequestResult) arg1).getException();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.R3.LegacyHttpRequestExecutor) self).l(o0, arg2, i5);
                    o7 = o0;
                    block = 6; continue;
                case 5:
                    o7 = o1;
                case 6:
                    arg1 = ((api.P3.RequestResult) arg1).getUrl();
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.Q3.HttpRequest) arg2).getUrl();
                case 8:
                    o4 = arg1;
                    if (arg3 == null) { block = 12; continue; }
                case 9:
                    if (o7 == null) { block = 13; continue; }
                case 10:
                    arg1 = ((api.Q3.HttpRequest) arg2).getOptions();
                    iA1 = ((api.Q3.HttpRequestOptions) arg1).getExpectSuccess();
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o6 = o1;
                    block = 14; continue;
                case 13:
                    o6 = arg3;
                case 14:
                    arg1 = api.Q3.HttpResponse.$allocate();
                    o2 = arg1;
                    o3 = arg2;
                    ((api.Q3.HttpResponse) o2).$init(o3, o4, i5, o6, o7);
                    return arg1;
            }
        }
    }

    /** l(Ljava/lang/Exception;LQ3/f;I)Ljava/lang/Exception; */
    public static Object l(Object self, Object arg1, Object request, int statusCode) throws Throwable {
        Object oA3 = null;
        int i0 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.P3.Exceptions$s ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.Q3.Exceptions$r.$allocate();
                    oA3 = ((api.Q3.HttpRequest) request).getOptions();
                    l0 = ((api.Q3.HttpRequestOptions) oA3).getResponseSizeLimitBytes();
                    request = ((api.Q3.HttpRequest) request).getUrl();
                    ((api.Q3.Exceptions$r) arg1).$init(l0, request);
                    block = 7; continue;
                case 2:
                    request = ((api.Q3.HttpRequest) request).getOptions();
                    iA2 = ((api.Q3.HttpRequestOptions) request).getExpectSuccess();
                    if (iA2 == 0) { block = 7; continue; }
                case 3:
                    request = api.R3.LegacyHttpRequestExecutor.c;
                    i0 = ((api.z7.Progressions$f) request).getFirst();
                    iA2 = ((api.z7.Progressions$f) request).getLast();
                    if (statusCode > iA2) { block = 7; continue; }
                case 4:
                    if (i0 > statusCode) { block = 7; continue; }
                case 5:
                    iA2 = (arg1 instanceof api.java.io.IOException ? 1 : 0);
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.Q3.Exceptions$o.$allocate();
                    ((api.Q3.Exceptions$o) arg1).$init(statusCode);
                case 7:
                    return arg1;
            }
        }
    }

    /** m(LQ3/f;Ljava/lang/String;)LQ3/l; */
    public static Object m(Object self, Object arg1, Object reason) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.R3.LegacyHttpRequestExecutor.b;
        o1 = api.x5.Urlizer.a;
        o2 = ((api.Q3.HttpRequest) arg1).getUrl();
        o1 = ((api.x5.Urlizer) o1).i(o2);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Cannot perform the request to \'";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = "\': ";
        ((api.java.lang.StringBuilder) o2).append(o1);
        ((api.java.lang.StringBuilder) o2).append(reason);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.Logger) o0).warn(o1);
        o0 = api.Q3.HttpResponse.f;
        arg1 = ((api.Q3.HttpResponse$a) o0).b(arg1, reason);
        return arg1;
    }
}
