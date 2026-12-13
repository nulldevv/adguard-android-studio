package p174T2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Map;
import p386n6.Maps2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T2.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: HttpRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001c\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0019\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b%\u0010)¨\u0006*"}, m19802d2 = {"LT2/f;", "", "", "url", "LT2/j;", "method", "", "headers", "LT2/g;", "body", "LT2/k;", "options", "LT2/n;", "responseSink", "<init>", "(Ljava/lang/String;LT2/j;Ljava/util/Map;LT2/g;LT2/k;LT2/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "LT2/j;", "c", "()LT2/j;", "Ljava/util/Map;", "()Ljava/util/Map;", DateTokenConverter.CONVERTER_KEY, "LT2/g;", "()LT2/g;", "e", "LT2/k;", "()LT2/k;", "LT2/n;", "()LT2/n;", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class HttpRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final HttpRequestMethod method;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Map<String, String> headers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final HttpRequestBody body;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final HttpRequestOptions options;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final HttpResponseSink responseSink;

    public HttpRequest(String url, HttpRequestMethod method, Map<String, String> headers, HttpRequestBody body, HttpRequestOptions options, HttpResponseSink httpResponseSink) {
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(method, "method");
        Intrinsics.m19859f(headers, "headers");
        Intrinsics.m19859f(body, "body");
        Intrinsics.m19859f(options, "options");
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.body = body;
        this.options = options;
        this.responseSink = httpResponseSink;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final HttpRequestBody getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, String> m6241b() {
        return this.headers;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final HttpRequestMethod getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final HttpRequestOptions getOptions() {
        return this.options;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final HttpResponseSink getResponseSink() {
        return this.responseSink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpRequest)) {
            return false;
        }
        HttpRequest httpRequest = (HttpRequest) other;
        return Intrinsics.m19854a(this.url, httpRequest.url) && this.method == httpRequest.method && Intrinsics.m19854a(this.headers, httpRequest.headers) && Intrinsics.m19854a(this.body, httpRequest.body) && Intrinsics.m19854a(this.options, httpRequest.options) && Intrinsics.m19854a(this.responseSink, httpRequest.responseSink);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.url.hashCode() * 31) + this.method.hashCode()) * 31) + this.headers.hashCode()) * 31) + this.body.hashCode()) * 31) + this.options.hashCode()) * 31;
        HttpResponseSink httpResponseSink = this.responseSink;
        return iHashCode + (httpResponseSink == null ? 0 : httpResponseSink.hashCode());
    }

    public String toString() {
        return "HttpRequest(url=" + this.url + ", method=" + this.method + ", headers=" + this.headers + ", body=" + this.body + ", options=" + this.options + ", responseSink=" + this.responseSink + ")";
    }

    public /* synthetic */ HttpRequest(String str, HttpRequestMethod httpRequestMethod, Map map, HttpRequestBody httpRequestBody, HttpRequestOptions httpRequestOptions, HttpResponseSink httpResponseSink, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, httpRequestMethod, (i9 & 4) != 0 ? Maps2.m21986h() : map, (i9 & 8) != 0 ? HttpRequestBody.a.f5419a : httpRequestBody, (i9 & 16) != 0 ? HttpRequestOptions.INSTANCE.m6273a() : httpRequestOptions, (i9 & 32) != 0 ? null : httpResponseSink);
    }
}
