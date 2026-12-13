package p165S2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import p003A2.CloseableExtensions;
import p003A2.InputStreamExtensions;
import p021C2.CountingInputStream;
import p156R2.Fallback;
import p165S2.HttpBuilder;
import p197V7.Regex4;
import p197V7.Strings2;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializer2;
import p376m6.Tuples3;
import p376m6.UninitializedPropertyAccessException;
import p376m6.Unit;
import p386n6.Maps2;
import p496y6.Closeable;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S2.a, reason: use source file name */
/* JADX INFO: compiled from: HttpBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0002 \u0001*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u0010*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00028\u00012\u0006\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010\"\u001a\u00028\u00012\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00028\u00012\u0006\u0010$\u001a\u00020 H\u0016¢\u0006\u0004\b%\u0010#J\u001f\u0010(\u001a\u00028\u00012\u0006\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00028\u00012\u0006\u0010*\u001a\u00020\u0017H\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H$¢\u0006\u0004\b0\u0010\u0016J\u000f\u00101\u001a\u00020\u0010H$¢\u0006\u0004\b1\u0010\u0016J1\u00106\u001a\u00020\u00102\b\u00102\u001a\u0004\u0018\u00010\f2\u0016\u00105\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010403\"\u0004\u0018\u000104H\u0004¢\u0006\u0004\b6\u00107J'\u0010:\u001a\u00020\u0010*\u00020\f2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r08H\u0004¢\u0006\u0004\b:\u0010;J7\u0010\u0002\u001a\u0004\u0018\u00010\f2\u0006\u0010=\u001a\u00020<2\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010>2\u0006\u0010*\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u0002\u0010@JA\u0010I\u001a\u00020\u00102\b\u00102\u001a\u0004\u0018\u00010\f2\n\u0010C\u001a\u00060Aj\u0002`B2\u0006\u0010D\u001a\u00020\r2\b\b\u0002\u0010F\u001a\u00020E2\b\b\u0002\u0010H\u001a\u00020GH\u0004¢\u0006\u0004\bI\u0010JR \u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000-8EX\u0084\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010/R&\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r088\u0004X\u0084\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\"\u0010H\u001a\u00020G8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010\u001b\u001a\u00020\r8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010\u0014\"\u0004\b]\u0010^R\"\u0010=\u001a\u00020<8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010!\u001a\u00020 8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0015\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010$\u001a\u00020 8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0015\u001a\u0004\bi\u0010f\"\u0004\bj\u0010hR\"\u0010*\u001a\u00020\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b:\u0010k\u001a\u0004\bl\u0010\u0019\"\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010[R\u0018\u0010p\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010[R\u0018\u0010q\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010[R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010[¨\u0006r"}, m19802d2 = {"LS2/a;", "T", "B", "LS2/r;", "Ljava/lang/Class;", "clazz", "La3/a;", "deserializable", "La3/c;", "jsonSerializer", "<init>", "(Ljava/lang/Class;La3/a;La3/c;)V", "Ljava/net/HttpURLConnection;", "", "headerName", "defaultValue", "Lm6/E;", "h", "(Ljava/net/HttpURLConnection;Ljava/lang/String;Ljava/lang/String;)V", "t", "()Ljava/lang/String;", "I", "()V", "", "E", "()Z", "l", "baseUrl", "j", "(Ljava/lang/String;)LS2/a;", "fallbackDomain", "p", "", "readTimeout", "D", "(I)LS2/a;", "socketTimeout", "H", Action.NAME_ATTRIBUTE, "value", "g", "(Ljava/lang/String;Ljava/lang/String;)LS2/a;", "onlyOnSuccess", "A", "(Z)LS2/a;", "LS2/v;", "x", "()LS2/v;", "C", "k", "connection", "", "Ljava/io/Closeable;", "closeables", "o", "(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V", "", "defaultHeaders", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/net/HttpURLConnection;Ljava/util/Map;)V", "Ljava/net/URL;", "url", "", "headers", "(Ljava/net/URL;Ljava/util/Map;Z)Ljava/net/HttpURLConnection;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ex", "logErrorMessage", "", "postDataLength", "Ljava/nio/charset/Charset;", "charset", "m", "(Ljava/net/HttpURLConnection;Ljava/lang/Exception;Ljava/lang/String;JLjava/nio/charset/Charset;)V", "b", "LS2/v;", "v", "requestResult", "c", "Ljava/util/Map;", "s", "()Ljava/util/Map;", "customHeaders", DateTokenConverter.CONVERTER_KEY, "Ljava/nio/charset/Charset;", "r", "()Ljava/nio/charset/Charset;", "setCharset", "(Ljava/nio/charset/Charset;)V", "e", "Ljava/lang/String;", "q", "F", "(Ljava/lang/String;)V", "f", "Ljava/net/URL;", "z", "()Ljava/net/URL;", "G", "(Ljava/net/URL;)V", "w", "()I", "setReadTimeout", "(I)V", "y", "setSocketTimeout", "Z", "u", "setOnlyOnSuccess", "(Z)V", "userAgent", "appName", "appVersion", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class HttpBuilder<T, B extends HttpBuilder<?, ? extends B>> implements HttpBuilder2<T, B> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RequestResult2<T> requestResult;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map<String, String> customHeaders;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Charset charset;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String baseUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public URL url;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int readTimeout;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int socketTimeout;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean onlyOnSuccess;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String userAgent;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String appName;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String appVersion;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String fallbackDomain;

    public HttpBuilder(Class<T> clazz, JsonDeserializable<T> jsonDeserializable, JsonSerializer2 jsonSerializer2) {
        Intrinsics.m19859f(clazz, "clazz");
        this.requestResult = new RequestResult2<>(clazz, jsonDeserializable, jsonSerializer2);
        this.customHeaders = new HashMap();
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.m19858e(UTF_8, "UTF_8");
        this.charset = UTF_8;
        this.readTimeout = 10000;
        this.socketTimeout = 10000;
        this.userAgent = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_9_5) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/40.0.2214.85 Safari/537.36";
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m5972n(HttpBuilder httpBuilder, HttpURLConnection httpURLConnection, Exception exc, String str, long j9, Charset charset, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkOnlyOnSuccess");
        }
        if ((i9 & 8) != 0) {
            j9 = 0;
        }
        long j10 = j9;
        if ((i9 & 16) != 0) {
            charset = httpBuilder.charset;
        }
        httpBuilder.m5994m(httpURLConnection, exc, str, j10, charset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p165S2.HttpBuilder2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public B mo5983b(boolean onlyOnSuccess) {
        this.onlyOnSuccess = onlyOnSuccess;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder");
        return this;
    }

    /* JADX INFO: renamed from: B */
    public final HttpURLConnection m5974B(URL url, Map<String, String> headers, boolean onlyOnSuccess) throws IOException {
        Intrinsics.m19859f(url, "url");
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        Intrinsics.m19857d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        m5990i(httpURLConnection, Maps2.m21990l(Tuples3.m21624a("Accept-Encoding", "gzip")));
        httpURLConnection.setReadTimeout(this.readTimeout);
        httpURLConnection.setConnectTimeout(this.socketTimeout);
        httpURLConnection.connect();
        this.requestResult.m6040k(httpURLConnection.getResponseCode());
        int responseCode = this.requestResult.getResponseCode();
        if (400 <= responseCode && responseCode < 600) {
            if (!onlyOnSuccess) {
                return httpURLConnection;
            }
            throw new IOException("Response status is " + httpURLConnection.getResponseCode());
        }
        if (301 <= responseCode && responseCode < 400) {
            String headerField = httpURLConnection.getHeaderField("Location");
            httpURLConnection.disconnect();
            return m5974B(new URL(headerField), headers, onlyOnSuccess);
        }
        if (responseCode != 204) {
            return httpURLConnection;
        }
        httpURLConnection.disconnect();
        return null;
    }

    /* JADX INFO: renamed from: C */
    public abstract void mo5975C();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p165S2.HttpBuilder2
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public B mo5987f(int readTimeout) {
        this.readTimeout = readTimeout;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder");
        return this;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m5977E() {
        if (this.requestResult.getResponseCode() != -1) {
            return false;
        }
        String str = this.fallbackDomain;
        String strM5725d = str != null ? Fallback.INSTANCE.m5727a().m5725d(str) : null;
        if (strM5725d == null || strM5725d.length() == 0) {
            return false;
        }
        m5978F(new Regex4(".*\\://?([^\\/]+)").m7024h(m5997q(), strM5725d));
        Http.INSTANCE.m6014b().debug("Retrying with fallback " + strM5725d);
        return true;
    }

    /* JADX INFO: renamed from: F */
    public final void m5978F(String str) {
        Intrinsics.m19859f(str, "<set-?>");
        this.baseUrl = str;
    }

    /* JADX INFO: renamed from: G */
    public final void m5979G(URL url) {
        Intrinsics.m19859f(url, "<set-?>");
        this.url = url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p165S2.HttpBuilder2
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public B mo5986e(int socketTimeout) {
        this.socketTimeout = socketTimeout;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder");
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final void m5981I() {
        if (m5993l()) {
            mo5975C();
        }
        if (m5977E()) {
            this.requestResult.m6035e();
            mo5975C();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p165S2.HttpBuilder2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public B mo5985d(String name, String value) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(value, "value");
        this.customHeaders.put(name, value);
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder");
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m5989h(HttpURLConnection httpURLConnection, String str, String str2) {
        if (this.customHeaders.keySet().contains(str)) {
            return;
        }
        httpURLConnection.setRequestProperty(str, str2);
    }

    /* JADX INFO: renamed from: i */
    public final void m5990i(HttpURLConnection httpURLConnection, Map<String, String> defaultHeaders) {
        Intrinsics.m19859f(httpURLConnection, "<this>");
        Intrinsics.m19859f(defaultHeaders, "defaultHeaders");
        if (defaultHeaders.get("User-Agent") == null) {
            defaultHeaders.put("User-Agent", m6000t());
        }
        for (Map.Entry<String, String> entry : defaultHeaders.entrySet()) {
            m5989h(httpURLConnection, entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : this.customHeaders.entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p165S2.HttpBuilder2
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public B mo5984c(String baseUrl) {
        Intrinsics.m19859f(baseUrl, "baseUrl");
        m5978F(baseUrl);
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder");
        return this;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo5992k();

    /* JADX INFO: renamed from: l */
    public final boolean m5993l() {
        try {
            mo5992k();
            m5979G(new URL(m5997q()));
            return true;
        } catch (MalformedURLException e9) {
            this.requestResult.m6037h(e9);
            return false;
        } catch (UninitializedPropertyAccessException e10) {
            this.requestResult.m6037h(new C1371b(e10));
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m5994m(HttpURLConnection connection, Exception ex, String logErrorMessage, long postDataLength, Charset charset) {
        Intrinsics.m19859f(ex, "ex");
        Intrinsics.m19859f(logErrorMessage, "logErrorMessage");
        Intrinsics.m19859f(charset, "charset");
        if (this.onlyOnSuccess) {
            this.requestResult.m6037h(ex);
            return;
        }
        Unit unit = null;
        if (connection != null) {
            try {
                InputStream errorStream = connection.getErrorStream();
                Intrinsics.m19858e(errorStream, "getErrorStream(...)");
                CountingInputStream countingInputStream = new CountingInputStream(errorStream);
                try {
                    this.requestResult.m6039j(InputStreamExtensions.m95a(countingInputStream, charset));
                    Http.INSTANCE.m6015c(m6006z(), countingInputStream, postDataLength);
                    Unit unit2 = Unit.f18551a;
                    Closeable.m26207a(countingInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Closeable.m26207a(countingInputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception e9) {
                Http.INSTANCE.m6014b().error(logErrorMessage, e9);
                this.requestResult.m6037h(e9);
            }
            unit = Unit.f18551a;
        }
        if (unit == null) {
            this.requestResult.m6037h(ex);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m5995o(HttpURLConnection connection, java.io.Closeable... closeables) {
        Intrinsics.m19859f(closeables, "closeables");
        for (java.io.Closeable closeable : closeables) {
            if (closeable != null) {
                CloseableExtensions.m84a(closeable);
            }
        }
        if (connection != null) {
            connection.disconnect();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p165S2.HttpBuilder2
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public B mo5982a(String fallbackDomain) {
        Intrinsics.m19859f(fallbackDomain, "fallbackDomain");
        this.fallbackDomain = fallbackDomain;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder");
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final String m5997q() {
        String str = this.baseUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.m19876w("baseUrl");
        return null;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Charset getCharset() {
        return this.charset;
    }

    /* JADX INFO: renamed from: s */
    public final Map<String, String> m5999s() {
        return this.customHeaders;
    }

    /* JADX INFO: renamed from: t */
    public final String m6000t() {
        String str;
        String strM7215w0;
        String strM7022f;
        HttpBuilder2.Companion companion = HttpBuilder2.INSTANCE;
        boolean z9 = false;
        boolean z10 = (companion.m6017a() == null || companion.m6018b() == null) ? false : true;
        String str2 = this.appName;
        if (str2 != null && this.appVersion != null) {
            z9 = true;
        }
        if (!z10 && !z9) {
            return this.userAgent;
        }
        if (z9) {
            str = str2 + "/" + this.appVersion;
        } else {
            str = companion.m6017a() + "/" + companion.m6018b();
        }
        String str3 = str;
        try {
            String property = System.getProperty("http.agent");
            if (property != null && (strM7215w0 = Strings2.m7215w0(property, " (", str3, null, 4, null)) != null && (strM7022f = new Regex4("[^!-~\\s]").m7022f(strM7215w0, "")) != null) {
                return strM7022f;
            }
            return this.userAgent;
        } catch (Exception e9) {
            Http.INSTANCE.m6014b().warn("Failed to get \"http.agent\" from system properties", e9);
            return this.userAgent;
        }
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getOnlyOnSuccess() {
        return this.onlyOnSuccess;
    }

    /* JADX INFO: renamed from: v */
    public final RequestResult2<T> m6002v() {
        return this.requestResult;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getReadTimeout() {
        return this.readTimeout;
    }

    /* JADX INFO: renamed from: x */
    public RequestResult2<T> m6004x() {
        m5981I();
        if (!(this.requestResult.getException() instanceof C1371b)) {
            this.requestResult.m6041l(m5997q());
        }
        return this.requestResult;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final int getSocketTimeout() {
        return this.socketTimeout;
    }

    /* JADX INFO: renamed from: z */
    public final URL m6006z() {
        URL url = this.url;
        if (url != null) {
            return url;
        }
        Intrinsics.m19876w("url");
        return null;
    }

    public /* synthetic */ HttpBuilder(Class cls, JsonDeserializable jsonDeserializable, JsonSerializer2 jsonSerializer2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, (i9 & 2) != 0 ? null : jsonDeserializable, (i9 & 4) != 0 ? null : jsonSerializer2);
    }
}
