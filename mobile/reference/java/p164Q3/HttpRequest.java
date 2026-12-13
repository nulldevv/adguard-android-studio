package p164Q3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Map;
import p334f7.Maps2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q3.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: HttpRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001c\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0019\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b%\u0010)¨\u0006*"}, m34209d2 = {"LQ3/f;", "", "", "url", "LQ3/j;", "method", "", "headers", "LQ3/g;", "body", "LQ3/k;", "options", "LQ3/n;", "responseSink", "<init>", "(Ljava/lang/String;LQ3/j;Ljava/util/Map;LQ3/g;LQ3/k;LQ3/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "LQ3/j;", "c", "()LQ3/j;", "Ljava/util/Map;", "()Ljava/util/Map;", DateTokenConverter.CONVERTER_KEY, "LQ3/g;", "()LQ3/g;", "e", "LQ3/k;", "()LQ3/k;", "LQ3/n;", "()LQ3/n;", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(method, "method");
        Intrinsics3.m34267g(headers, "headers");
        Intrinsics3.m34267g(body, "body");
        Intrinsics3.m34267g(options, "options");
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
    public final Map<String, String> m10178b() {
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
        return Intrinsics3.m34262b(this.url, httpRequest.url) && this.method == httpRequest.method && Intrinsics3.m34262b(this.headers, httpRequest.headers) && Intrinsics3.m34262b(this.body, httpRequest.body) && Intrinsics3.m34262b(this.options, httpRequest.options) && Intrinsics3.m34262b(this.responseSink, httpRequest.responseSink);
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

    public /* synthetic */ HttpRequest(String str, HttpRequestMethod httpRequestMethod, Map map, HttpRequestBody httpRequestBody, HttpRequestOptions httpRequestOptions, HttpResponseSink httpResponseSink, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, httpRequestMethod, (i10 & 4) != 0 ? Maps2.m28278h() : map, (i10 & 8) != 0 ? HttpRequestBody.a.f8664a : httpRequestBody, (i10 & 16) != 0 ? HttpRequestOptions.INSTANCE.m10210a() : httpRequestOptions, (i10 & 32) != 0 ? null : httpResponseSink);
    }
}
