package p183U2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p059G4.StringBuilder;
import p070H6.PrimitiveRanges2;
import p165S2.C1388s;
import p165S2.Http2;
import p165S2.Http4;
import p165S2.Http5;
import p165S2.Http6;
import p165S2.HttpBuilder2;
import p165S2.RequestResult2;
import p174T2.C1475o;
import p174T2.C1478r;
import p174T2.HttpClientConfiguration;
import p174T2.HttpFilePart;
import p174T2.HttpRequest;
import p174T2.HttpRequestBody;
import p174T2.HttpRequestExecutor;
import p174T2.HttpRequestMethod;
import p174T2.HttpRequestOptions;
import p174T2.HttpResponse;
import p174T2.HttpResponseSink;
import p197V7.StringsJVM;
import p376m6.NoWhenBranchMatchedException;
import p386n6._Collections;
import p444t4.Urlizer;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: U2.c, reason: use source file name */
/* JADX INFO: compiled from: LegacyHttpRequestExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0002\t\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u00020\u001c*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010 \u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b \u0010!J/\u0010'\u001a\u00060\"j\u0002`#2\n\u0010$\u001a\u00060\"j\u0002`#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001b\u0010/\u001a\u00020.*\u00020\u00062\u0006\u0010-\u001a\u00020)H\u0002¢\u0006\u0004\b/\u00100R\u001a\u00105\u001a\u0004\u0018\u000102*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, m19802d2 = {"LU2/c;", "LT2/i;", "LT2/b;", "configuration", "<init>", "(LT2/b;)V", "LT2/f;", "request", "LT2/l;", "a", "(LT2/f;)LT2/l;", "e", "g", "LT2/g;", "body", DateTokenConverter.CONVERTER_KEY, "(LT2/f;LT2/g;)LT2/l;", "LT2/g$d;", "f", "(LT2/f;LT2/g$d;)LT2/l;", "LT2/n;", "sink", "h", "(LT2/f;LT2/n;)LT2/l;", "", "b", "(LT2/g;)[B", "LS2/r;", "Lm6/E;", "c", "(LS2/r;LT2/f;)V", "LS2/v;", "k", "(LS2/v;LT2/f;[B)LT2/l;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "statusCode", "l", "(Ljava/lang/Exception;LT2/f;I)Ljava/lang/Exception;", "", "reason", "m", "(LT2/f;Ljava/lang/String;)LT2/l;", Action.NAME_ATTRIBUTE, "", "j", "(LT2/f;Ljava/lang/String;)Z", "LT2/k;", "", IntegerTokenConverter.CONVERTER_KEY, "(LT2/k;)Ljava/lang/Long;", "responseSizeLimit", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LegacyHttpRequestExecutor implements HttpRequestExecutor {

    /* JADX INFO: renamed from: b */
    public static final Logger2 f5595b = LoggerFactory.f1319a.m1582b(Reflection.m19809b(LegacyHttpRequestExecutor.class));

    /* JADX INFO: renamed from: c */
    public static final PrimitiveRanges2 f5596c = new PrimitiveRanges2(400, 599);

    /* JADX INFO: renamed from: U2.c$b */
    /* JADX INFO: compiled from: LegacyHttpRequestExecutor.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LU2/c$b;", "Ljava/io/OutputStream;", "LT2/n;", "sink", "<init>", "(LT2/n;)V", "", "b", "Lm6/E;", "write", "(I)V", "", "off", "len", "([BII)V", "e", "LT2/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final HttpResponseSink sink;

        public b(HttpResponseSink sink) {
            Intrinsics.m19859f(sink, "sink");
            this.sink = sink;
        }

        @Override // java.io.OutputStream
        public void write(int b9) {
            write(new byte[]{(byte) b9}, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b9, int off, int len) {
            Intrinsics.m19859f(b9, "b");
            this.sink.mo6284a(b9, off, len);
        }
    }

    /* JADX INFO: renamed from: U2.c$c */
    /* JADX INFO: compiled from: LegacyHttpRequestExecutor.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5598a;

        static {
            int[] iArr = new int[HttpRequestMethod.values().length];
            try {
                iArr[HttpRequestMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HttpRequestMethod.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5598a = iArr;
        }
    }

    public LegacyHttpRequestExecutor(HttpClientConfiguration configuration) {
        Intrinsics.m19859f(configuration, "configuration");
        String appName = configuration.getAppName();
        String appVersion = configuration.getAppVersion();
        if (appName == null || appVersion == null) {
            return;
        }
        HttpBuilder2.INSTANCE.m6019c(appName, appVersion);
    }

    @Override // p174T2.HttpRequestExecutor
    /* JADX INFO: renamed from: a */
    public HttpResponse mo6264a(HttpRequest request) {
        Intrinsics.m19859f(request, "request");
        int i9 = c.f5598a[request.getMethod().ordinal()];
        if (i9 == 1) {
            return m6507e(request);
        }
        if (i9 == 2) {
            return m6509g(request);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m6504b(HttpRequestBody body) {
        if (body instanceof HttpRequestBody.Raw) {
            return ((HttpRequestBody.Raw) body).getBytes();
        }
        if (body instanceof HttpRequestBody.Json) {
            return StringsJVM.m7139u(((HttpRequestBody.Json) body).getJson());
        }
        if (body instanceof HttpRequestBody.Form) {
            return StringsJVM.m7139u(Urlizer.f20800a.m24769b(((HttpRequestBody.Form) body).m6246a(), new StringBuilder()).toString());
        }
        if (Intrinsics.m19854a(body, HttpRequestBody.a.f5419a)) {
            return null;
        }
        if (body instanceof HttpRequestBody.Multipart) {
            throw new IllegalStateException("Handled by a dedicated path".toString());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: c */
    public final void m6505c(HttpBuilder2<?, ?> httpBuilder2, HttpRequest httpRequest) {
        httpBuilder2.mo5984c(httpRequest.getUrl());
        for (Map.Entry<String, String> entry : httpRequest.m6241b().entrySet()) {
            httpBuilder2.mo5985d(entry.getKey(), entry.getValue());
        }
        Integer readTimeoutMs = httpRequest.getOptions().getReadTimeoutMs();
        if (readTimeoutMs != null) {
            httpBuilder2.mo5987f(readTimeoutMs.intValue());
        }
        Integer connectTimeoutMs = httpRequest.getOptions().getConnectTimeoutMs();
        if (connectTimeoutMs != null) {
            httpBuilder2.mo5986e(connectTimeoutMs.intValue());
        }
        String fallbackDomain = httpRequest.getOptions().getFallbackDomain();
        if (fallbackDomain != null) {
            httpBuilder2.mo5982a(fallbackDomain);
        }
        if (httpRequest.getOptions().getExpectSuccess()) {
            httpBuilder2.mo5983b(true);
        }
    }

    /* JADX INFO: renamed from: d */
    public final HttpResponse m6506d(HttpRequest request, HttpRequestBody body) {
        if (m6511i(request.getOptions()) != null) {
            f5595b.debug("The historical POST path has no response size limit, ignoring it for '" + Urlizer.f20800a.m24776i(request.getUrl()) + "'");
        }
        Http6 http6 = new Http6();
        m6505c(http6, request);
        if (body instanceof HttpRequestBody.Form) {
            for (Map.Entry<String, String> entry : ((HttpRequestBody.Form) body).m6246a().entrySet()) {
                http6.m6023M(entry.getKey(), entry.getValue());
            }
        } else if (body instanceof HttpRequestBody.Json) {
            HttpRequestBody.Json json = (HttpRequestBody.Json) body;
            http6.m6026P(json.getJson()).mo5985d("Content-Type", json.getContentType());
        } else if (!Intrinsics.m19854a(body, HttpRequestBody.a.f5419a) && ((body instanceof HttpRequestBody.Multipart) || (body instanceof HttpRequestBody.Raw))) {
            throw new IllegalStateException("Handled by a dedicated path".toString());
        }
        RequestResult2<?> requestResult2M6004x = http6.m6004x();
        String response = requestResult2M6004x.getResponse();
        return m6513k(requestResult2M6004x, request, response != null ? StringsJVM.m7139u(response) : null);
    }

    /* JADX INFO: renamed from: e */
    public final HttpResponse m6507e(HttpRequest request) {
        HttpResponseSink responseSink = request.getResponseSink();
        if (responseSink != null) {
            Http2 http2 = new Http2(new b(responseSink));
            m6505c(http2, request);
            Long lM6511i = m6511i(request.getOptions());
            if (lM6511i != null) {
                http2.m6008J(lM6511i.longValue());
            }
            return m6513k(http2.m6004x(), request, null);
        }
        Http5 http5 = new Http5();
        m6505c(http5, request);
        Long lM6511i2 = m6511i(request.getOptions());
        if (lM6511i2 != null) {
            http5.m6012J(lM6511i2.longValue());
        }
        RequestResult2<?> requestResult2M6004x = http5.m6004x();
        String response = requestResult2M6004x.getResponse();
        return m6513k(requestResult2M6004x, request, response != null ? StringsJVM.m7139u(response) : null);
    }

    /* JADX INFO: renamed from: f */
    public final HttpResponse m6508f(HttpRequest request, HttpRequestBody.Multipart body) {
        HttpFilePart httpFilePart = (HttpFilePart) _Collections.m21889O0(body.m6249b());
        if (httpFilePart == null) {
            return m6515m(request, "The historical Android HTTP stack sends exactly one file per multipart request");
        }
        Http6 http6 = new Http6();
        m6505c(http6, request);
        for (Map.Entry<String, String> entry : body.m6248a().entrySet()) {
            http6.m6023M(entry.getKey(), entry.getValue());
        }
        http6.m6021K(httpFilePart.getName(), new File(httpFilePart.getPath()), httpFilePart.getFileName());
        RequestResult2<?> requestResult2M6004x = http6.m6004x();
        String response = requestResult2M6004x.getResponse();
        return m6513k(requestResult2M6004x, request, response != null ? StringsJVM.m7139u(response) : null);
    }

    /* JADX INFO: renamed from: g */
    public final HttpResponse m6509g(HttpRequest request) {
        HttpRequestBody body = request.getBody();
        HttpResponseSink responseSink = request.getResponseSink();
        boolean z9 = body instanceof HttpRequestBody.Multipart;
        if (z9 && responseSink != null) {
            return m6515m(request, "A multipart POST cannot stream its response through the historical Android HTTP stack");
        }
        if ((body instanceof HttpRequestBody.Raw) || responseSink != null) {
            return m6510h(request, responseSink);
        }
        return z9 ? m6508f(request, (HttpRequestBody.Multipart) body) : m6506d(request, body);
    }

    /* JADX INFO: renamed from: h */
    public final HttpResponse m6510h(HttpRequest request, HttpResponseSink sink) {
        OutputStream bVar;
        byte[] byteArray = null;
        ByteArrayOutputStream byteArrayOutputStream = sink == null ? new ByteArrayOutputStream() : null;
        if (byteArrayOutputStream != null) {
            bVar = byteArrayOutputStream;
        } else {
            if (sink == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            bVar = new b(sink);
        }
        Http4 http4 = new Http4(bVar);
        m6505c(http4, request);
        Long lM6511i = m6511i(request.getOptions());
        if (lM6511i != null) {
            http4.m6011K(lM6511i.longValue());
        }
        HttpRequestBody body = request.getBody();
        String contentType = body.getContentType();
        if (contentType != null) {
            if (!(!m6512j(request, "Content-Type"))) {
                contentType = null;
            }
            if (contentType != null) {
                http4.mo5985d("Content-Type", contentType);
            }
        }
        byte[] bArrM6504b = m6504b(body);
        if (bArrM6504b != null) {
            http4.m6010J(bArrM6504b);
        }
        RequestResult2<?> requestResult2M6004x = http4.m6004x();
        if (byteArrayOutputStream != null) {
            if (requestResult2M6004x.getException() != null) {
                byteArrayOutputStream = null;
            }
            if (byteArrayOutputStream != null) {
                byteArray = byteArrayOutputStream.toByteArray();
            }
        }
        return m6513k(requestResult2M6004x, request, byteArray);
    }

    /* JADX INFO: renamed from: i */
    public final Long m6511i(HttpRequestOptions httpRequestOptions) {
        Long lValueOf = Long.valueOf(httpRequestOptions.getResponseSizeLimitBytes());
        if (lValueOf.longValue() != -1) {
            return lValueOf;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m6512j(HttpRequest httpRequest, String str) {
        Set<String> setKeySet = httpRequest.m6241b().keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            if (StringsJVM.m7142x((String) it.next(), str, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final HttpResponse m6513k(RequestResult2<?> requestResult2, HttpRequest httpRequest, byte[] bArr) {
        int responseCode = requestResult2.getResponseCode() != -1 ? requestResult2.getResponseCode() : -1;
        Exception exception = requestResult2.getException();
        Exception excM6514l = exception != null ? m6514l(exception, httpRequest, responseCode) : null;
        String url = requestResult2.getUrl();
        if (url == null) {
            url = httpRequest.getUrl();
        }
        return new HttpResponse(httpRequest, url, responseCode, (bArr == null || (excM6514l != null && httpRequest.getOptions().getExpectSuccess())) ? null : bArr, excM6514l);
    }

    /* JADX INFO: renamed from: l */
    public final Exception m6514l(Exception exception, HttpRequest request, int statusCode) {
        if (exception instanceof C1388s) {
            return new C1478r(request.getOptions().getResponseSizeLimitBytes(), request.getUrl());
        }
        if (!request.getOptions().getExpectSuccess()) {
            return exception;
        }
        PrimitiveRanges2 primitiveRanges2 = f5596c;
        return (statusCode > primitiveRanges2.getLast() || primitiveRanges2.getFirst() > statusCode || !(exception instanceof IOException)) ? exception : new C1475o(statusCode);
    }

    /* JADX INFO: renamed from: m */
    public final HttpResponse m6515m(HttpRequest request, String reason) {
        f5595b.warn("Cannot perform the request to '" + Urlizer.f20800a.m24776i(request.getUrl()) + "': " + reason);
        return HttpResponse.INSTANCE.m6281b(request, reason);
    }
}
