package p164Q3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Maps2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q3.h, reason: use source file name */
/* JADX INFO: compiled from: HttpRequestBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0013J\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010'R\"\u0010,\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u0013R\"\u00103\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R&\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000605048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00106R0\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000608j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010:R0\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000608j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020=048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00106R\u0018\u0010@\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010?R\u0016\u0010C\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010B¨\u0006D"}, m34209d2 = {"LQ3/h;", "", "LQ3/n;", "responseSink", "<init>", "(LQ3/n;)V", "", Action.NAME_ATTRIBUTE, "value", "Le7/E;", "m", "(Ljava/lang/String;Ljava/lang/String;)V", "g", "fileName", "path", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "json", "h", "(Ljava/lang/String;)V", "", "timeoutMs", IntegerTokenConverter.CONVERTER_KEY, "(I)V", "c", "", "limitBytes", "j", "(J)V", "domain", "e", DateTokenConverter.CONVERTER_KEY, "()V", "LQ3/f;", "a", "()LQ3/f;", "LQ3/g;", "b", "()LQ3/g;", "LQ3/n;", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "l", "url", "LQ3/j;", "LQ3/j;", "getMethod", "()LQ3/j;", "k", "(LQ3/j;)V", "method", "", "Le7/n;", "Ljava/util/List;", "urlParams", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "headers", "formFields", "LQ3/e;", "files", "LQ3/g;", "body", "LQ3/k;", "LQ3/k;", "options", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpRequestBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpResponseSink responseSink;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String url;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public HttpRequestMethod method;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<Tuples<String, String>> urlParams;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final LinkedHashMap<String, String> headers;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final LinkedHashMap<String, String> formFields;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final List<HttpFilePart> files;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public HttpRequestBody body;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public HttpRequestOptions options;

    /* JADX WARN: Multi-variable type inference failed */
    public HttpRequestBuilder() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public final HttpRequest m10188a() {
        return new HttpRequest(HttpUrls.m10222a(this.url, this.urlParams), this.method, Maps2.m28291u(this.headers), m10189b(), this.options, this.responseSink);
    }

    /* JADX INFO: renamed from: b */
    public final HttpRequestBody m10189b() {
        HttpRequestBody httpRequestBody = this.body;
        if (httpRequestBody != null) {
            return httpRequestBody;
        }
        if (!this.files.isEmpty()) {
            return new HttpRequestBody.Multipart(Maps2.m28291u(this.formFields), _Collections.m28194Z0(this.files));
        }
        return ((this.formFields.isEmpty() ^ true) && this.method == HttpRequestMethod.POST) ? new HttpRequestBody.Form(Maps2.m28291u(this.formFields)) : HttpRequestBody.a.f8664a;
    }

    /* JADX INFO: renamed from: c */
    public final void m10190c(int timeoutMs) {
        this.options = HttpRequestOptions.m10203c(this.options, null, Integer.valueOf(timeoutMs), 0L, null, false, 29, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m10191d() {
        this.options = HttpRequestOptions.m10203c(this.options, null, null, 0L, null, true, 15, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m10192e(String domain) {
        Intrinsics3.m34267g(domain, "domain");
        this.options = HttpRequestOptions.m10203c(this.options, null, null, 0L, domain, false, 23, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m10193f(String name, String fileName, String path) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(fileName, "fileName");
        Intrinsics3.m34267g(path, "path");
        this.files.add(new HttpFilePart(name, fileName, path));
    }

    /* JADX INFO: renamed from: g */
    public final void m10194g(String name, String value) {
        Intrinsics3.m34267g(name, "name");
        if (value != null) {
            this.formFields.put(name, value);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m10195h(String json) {
        Intrinsics3.m34267g(json, "json");
        this.body = new HttpRequestBody.Json(json);
    }

    /* JADX INFO: renamed from: i */
    public final void m10196i(int timeoutMs) {
        this.options = HttpRequestOptions.m10203c(this.options, Integer.valueOf(timeoutMs), null, 0L, null, false, 30, null);
    }

    /* JADX INFO: renamed from: j */
    public final void m10197j(long limitBytes) {
        this.options = HttpRequestOptions.m10203c(this.options, null, null, limitBytes, null, false, 27, null);
    }

    /* JADX INFO: renamed from: k */
    public final void m10198k(HttpRequestMethod httpRequestMethod) {
        Intrinsics3.m34267g(httpRequestMethod, "<set-?>");
        this.method = httpRequestMethod;
    }

    /* JADX INFO: renamed from: l */
    public final void m10199l(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.url = str;
    }

    /* JADX INFO: renamed from: m */
    public final void m10200m(String name, String value) {
        Intrinsics3.m34267g(name, "name");
        if (value != null) {
            this.urlParams.add(Tuples3.m27680a(name, value));
        }
    }

    public HttpRequestBuilder(HttpResponseSink httpResponseSink) {
        this.responseSink = httpResponseSink;
        this.url = "";
        this.method = HttpRequestMethod.GET;
        this.urlParams = new ArrayList();
        this.headers = new LinkedHashMap<>();
        this.formFields = new LinkedHashMap<>();
        this.files = new ArrayList();
        this.options = HttpRequestOptions.INSTANCE.m10210a();
    }

    public /* synthetic */ HttpRequestBuilder(HttpResponseSink httpResponseSink, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : httpResponseSink);
    }
}
