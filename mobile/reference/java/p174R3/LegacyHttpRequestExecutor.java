package p174R3;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p106K5.StringBuilder;
import p139N8.StringsJVM;
import p154P3.C1636s;
import p154P3.Http2;
import p154P3.Http4;
import p154P3.Http5;
import p154P3.Http6;
import p154P3.HttpBuilder2;
import p154P3.RequestResult2;
import p164Q3.C1830o;
import p164Q3.C1833r;
import p164Q3.HttpClientConfiguration;
import p164Q3.HttpFilePart;
import p164Q3.HttpRequest;
import p164Q3.HttpRequestBody;
import p164Q3.HttpRequestExecutor;
import p164Q3.HttpRequestMethod;
import p164Q3.HttpRequestOptions;
import p164Q3.HttpResponse;
import p164Q3.HttpResponseSink;
import p323e7.NoWhenBranchMatchedException;
import p334f7._Collections;
import p530x5.Urlizer;
import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: R3.c, reason: use source file name */
/* JADX INFO: compiled from: LegacyHttpRequestExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0002\t\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u00020\u001c*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010 \u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b \u0010!J/\u0010'\u001a\u00060\"j\u0002`#2\n\u0010$\u001a\u00060\"j\u0002`#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001b\u0010/\u001a\u00020.*\u00020\u00062\u0006\u0010-\u001a\u00020)H\u0002¢\u0006\u0004\b/\u00100R\u001a\u00105\u001a\u0004\u0018\u000102*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, m34209d2 = {"LR3/c;", "LQ3/i;", "LQ3/b;", "configuration", "<init>", "(LQ3/b;)V", "LQ3/f;", "request", "LQ3/l;", "a", "(LQ3/f;)LQ3/l;", "e", "g", "LQ3/g;", "body", DateTokenConverter.CONVERTER_KEY, "(LQ3/f;LQ3/g;)LQ3/l;", "LQ3/g$d;", "f", "(LQ3/f;LQ3/g$d;)LQ3/l;", "LQ3/n;", "sink", "h", "(LQ3/f;LQ3/n;)LQ3/l;", "", "b", "(LQ3/g;)[B", "LP3/r;", "Le7/E;", "c", "(LP3/r;LQ3/f;)V", "LP3/v;", "k", "(LP3/v;LQ3/f;[B)LQ3/l;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "statusCode", "l", "(Ljava/lang/Exception;LQ3/f;I)Ljava/lang/Exception;", "", "reason", "m", "(LQ3/f;Ljava/lang/String;)LQ3/l;", Action.NAME_ATTRIBUTE, "", "j", "(LQ3/f;Ljava/lang/String;)Z", "LQ3/k;", "", IntegerTokenConverter.CONVERTER_KEY, "(LQ3/k;)Ljava/lang/Long;", "responseSizeLimit", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LegacyHttpRequestExecutor implements HttpRequestExecutor {

    /* JADX INFO: renamed from: b */
    public static final Logger2 f8782b = LoggerFactory.f756a.m1215b(Reflection.m34216b(LegacyHttpRequestExecutor.class));

    /* JADX INFO: renamed from: c */
    public static final PrimitiveRanges2 f8783c = new PrimitiveRanges2(400, 599);

    /* JADX INFO: renamed from: R3.c$b */
    /* JADX INFO: compiled from: LegacyHttpRequestExecutor.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LR3/c$b;", "Ljava/io/OutputStream;", "LQ3/n;", "sink", "<init>", "(LQ3/n;)V", "", "b", "Le7/E;", "write", "(I)V", "", "off", "len", "([BII)V", "e", "LQ3/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final HttpResponseSink sink;

        public b(HttpResponseSink sink) {
            Intrinsics3.m34267g(sink, "sink");
            this.sink = sink;
        }

        @Override // java.io.OutputStream
        public void write(int b10) {
            write(new byte[]{(byte) b10}, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b10, int off, int len) {
            Intrinsics3.m34267g(b10, "b");
            this.sink.mo10221a(b10, off, len);
        }
    }

    /* JADX INFO: renamed from: R3.c$c */
    /* JADX INFO: compiled from: LegacyHttpRequestExecutor.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8785a;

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
            f8785a = iArr;
        }
    }

    public LegacyHttpRequestExecutor(HttpClientConfiguration configuration) {
        Intrinsics3.m34267g(configuration, "configuration");
        String appName = configuration.getAppName();
        String appVersion = configuration.getAppVersion();
        if (appName == null || appVersion == null) {
            return;
        }
        HttpBuilder2.INSTANCE.m9585c(appName, appVersion);
    }

    @Override // p164Q3.HttpRequestExecutor
    /* JADX INFO: renamed from: a */
    public HttpResponse mo10201a(HttpRequest request) {
        Intrinsics3.m34267g(request, "request");
        int i10 = c.f8785a[request.getMethod().ordinal()];
        if (i10 == 1) {
            return m10298e(request);
        }
        if (i10 == 2) {
            return m10300g(request);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m10295b(HttpRequestBody body) {
        if (body instanceof HttpRequestBody.Raw) {
            return ((HttpRequestBody.Raw) body).getBytes();
        }
        if (body instanceof HttpRequestBody.Json) {
            return StringsJVM.m8993u(((HttpRequestBody.Json) body).getJson());
        }
        if (body instanceof HttpRequestBody.Form) {
            return StringsJVM.m8993u(Urlizer.f41809a.m39964b(((HttpRequestBody.Form) body).m10183a(), new StringBuilder()).toString());
        }
        if (Intrinsics3.m34262b(body, HttpRequestBody.a.f8664a)) {
            return null;
        }
        if (body instanceof HttpRequestBody.Multipart) {
            throw new IllegalStateException("Handled by a dedicated path".toString());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: c */
    public final void m10296c(HttpBuilder2<?, ?> httpBuilder2, HttpRequest httpRequest) {
        httpBuilder2.mo9549c(httpRequest.getUrl());
        for (Map.Entry<String, String> entry : httpRequest.m10178b().entrySet()) {
            httpBuilder2.mo9550d(entry.getKey(), entry.getValue());
        }
        Integer readTimeoutMs = httpRequest.getOptions().getReadTimeoutMs();
        if (readTimeoutMs != null) {
            httpBuilder2.mo9552f(readTimeoutMs.intValue());
        }
        Integer connectTimeoutMs = httpRequest.getOptions().getConnectTimeoutMs();
        if (connectTimeoutMs != null) {
            httpBuilder2.mo9551e(connectTimeoutMs.intValue());
        }
        String fallbackDomain = httpRequest.getOptions().getFallbackDomain();
        if (fallbackDomain != null) {
            httpBuilder2.mo9547a(fallbackDomain);
        }
        if (httpRequest.getOptions().getExpectSuccess()) {
            httpBuilder2.mo9548b(true);
        }
    }

    /* JADX INFO: renamed from: d */
    public final HttpResponse m10297d(HttpRequest request, HttpRequestBody body) {
        if (m10302i(request.getOptions()) != null) {
            f8782b.debug("The historical POST path has no response size limit, ignoring it for '" + Urlizer.f41809a.m39971i(request.getUrl()) + "'");
        }
        Http6 http6 = new Http6();
        m10296c(http6, request);
        if (body instanceof HttpRequestBody.Form) {
            for (Map.Entry<String, String> entry : ((HttpRequestBody.Form) body).m10183a().entrySet()) {
                http6.m9589M(entry.getKey(), entry.getValue());
            }
        } else if (body instanceof HttpRequestBody.Json) {
            HttpRequestBody.Json json = (HttpRequestBody.Json) body;
            http6.m9592P(json.getJson()).mo9550d("Content-Type", json.getContentType());
        } else if (!Intrinsics3.m34262b(body, HttpRequestBody.a.f8664a) && ((body instanceof HttpRequestBody.Multipart) || (body instanceof HttpRequestBody.Raw))) {
            throw new IllegalStateException("Handled by a dedicated path".toString());
        }
        RequestResult2<?> requestResult2M9569x = http6.m9569x();
        String response = requestResult2M9569x.getResponse();
        return m10304k(requestResult2M9569x, request, response != null ? StringsJVM.m8993u(response) : null);
    }

    /* JADX INFO: renamed from: e */
    public final HttpResponse m10298e(HttpRequest request) {
        HttpResponseSink responseSink = request.getResponseSink();
        if (responseSink != null) {
            Http2 http2 = new Http2(new b(responseSink));
            m10296c(http2, request);
            Long lM10302i = m10302i(request.getOptions());
            if (lM10302i != null) {
                http2.m9574J(lM10302i.longValue());
            }
            return m10304k(http2.m9569x(), request, null);
        }
        Http5 http5 = new Http5();
        m10296c(http5, request);
        Long lM10302i2 = m10302i(request.getOptions());
        if (lM10302i2 != null) {
            http5.m9578J(lM10302i2.longValue());
        }
        RequestResult2<?> requestResult2M9569x = http5.m9569x();
        String response = requestResult2M9569x.getResponse();
        return m10304k(requestResult2M9569x, request, response != null ? StringsJVM.m8993u(response) : null);
    }

    /* JADX INFO: renamed from: f */
    public final HttpResponse m10299f(HttpRequest request, HttpRequestBody.Multipart body) {
        HttpFilePart httpFilePart = (HttpFilePart) _Collections.m28181O0(body.m10186b());
        if (httpFilePart == null) {
            return m10306m(request, "The historical Android HTTP stack sends exactly one file per multipart request");
        }
        Http6 http6 = new Http6();
        m10296c(http6, request);
        for (Map.Entry<String, String> entry : body.m10185a().entrySet()) {
            http6.m9589M(entry.getKey(), entry.getValue());
        }
        http6.m9587K(httpFilePart.getName(), new File(httpFilePart.getPath()), httpFilePart.getFileName());
        RequestResult2<?> requestResult2M9569x = http6.m9569x();
        String response = requestResult2M9569x.getResponse();
        return m10304k(requestResult2M9569x, request, response != null ? StringsJVM.m8993u(response) : null);
    }

    /* JADX INFO: renamed from: g */
    public final HttpResponse m10300g(HttpRequest request) {
        HttpRequestBody body = request.getBody();
        HttpResponseSink responseSink = request.getResponseSink();
        boolean z9 = body instanceof HttpRequestBody.Multipart;
        if (z9 && responseSink != null) {
            return m10306m(request, "A multipart POST cannot stream its response through the historical Android HTTP stack");
        }
        if ((body instanceof HttpRequestBody.Raw) || responseSink != null) {
            return m10301h(request, responseSink);
        }
        return z9 ? m10299f(request, (HttpRequestBody.Multipart) body) : m10297d(request, body);
    }

    /* JADX INFO: renamed from: h */
    public final HttpResponse m10301h(HttpRequest request, HttpResponseSink sink) {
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
        m10296c(http4, request);
        Long lM10302i = m10302i(request.getOptions());
        if (lM10302i != null) {
            http4.m9577K(lM10302i.longValue());
        }
        HttpRequestBody body = request.getBody();
        String contentType = body.getContentType();
        if (contentType != null) {
            if (!(!m10303j(request, "Content-Type"))) {
                contentType = null;
            }
            if (contentType != null) {
                http4.mo9550d("Content-Type", contentType);
            }
        }
        byte[] bArrM10295b = m10295b(body);
        if (bArrM10295b != null) {
            http4.m9576J(bArrM10295b);
        }
        RequestResult2<?> requestResult2M9569x = http4.m9569x();
        if (byteArrayOutputStream != null) {
            if (requestResult2M9569x.getException() != null) {
                byteArrayOutputStream = null;
            }
            if (byteArrayOutputStream != null) {
                byteArray = byteArrayOutputStream.toByteArray();
            }
        }
        return m10304k(requestResult2M9569x, request, byteArray);
    }

    /* JADX INFO: renamed from: i */
    public final Long m10302i(HttpRequestOptions httpRequestOptions) {
        Long lValueOf = Long.valueOf(httpRequestOptions.getResponseSizeLimitBytes());
        if (lValueOf.longValue() != -1) {
            return lValueOf;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10303j(HttpRequest httpRequest, String str) {
        Set<String> setKeySet = httpRequest.m10178b().keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            if (StringsJVM.m8996x((String) it.next(), str, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final HttpResponse m10304k(RequestResult2<?> requestResult2, HttpRequest httpRequest, byte[] bArr) {
        int responseCode = requestResult2.getResponseCode() != -1 ? requestResult2.getResponseCode() : -1;
        Exception exception = requestResult2.getException();
        Exception excM10305l = exception != null ? m10305l(exception, httpRequest, responseCode) : null;
        String url = requestResult2.getUrl();
        if (url == null) {
            url = httpRequest.getUrl();
        }
        return new HttpResponse(httpRequest, url, responseCode, (bArr == null || (excM10305l != null && httpRequest.getOptions().getExpectSuccess())) ? null : bArr, excM10305l);
    }

    /* JADX INFO: renamed from: l */
    public final Exception m10305l(Exception exception, HttpRequest request, int statusCode) {
        if (exception instanceof C1636s) {
            return new C1833r(request.getOptions().getResponseSizeLimitBytes(), request.getUrl());
        }
        if (!request.getOptions().getExpectSuccess()) {
            return exception;
        }
        PrimitiveRanges2 primitiveRanges2 = f8783c;
        return (statusCode > primitiveRanges2.getLast() || primitiveRanges2.getFirst() > statusCode || !(exception instanceof IOException)) ? exception : new C1830o(statusCode);
    }

    /* JADX INFO: renamed from: m */
    public final HttpResponse m10306m(HttpRequest request, String reason) {
        f8782b.warn("Cannot perform the request to '" + Urlizer.f41809a.m39971i(request.getUrl()) + "': " + reason);
        return HttpResponse.INSTANCE.m10218b(request, reason);
    }
}
