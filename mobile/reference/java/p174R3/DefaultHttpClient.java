package p174R3;

import p164Q3.HttpClient;
import p164Q3.HttpRequest;
import p164Q3.HttpRequestBuilder;
import p164Q3.HttpRequestExecutor;
import p164Q3.HttpResponse;
import p164Q3.HttpResponseSink;
import p164Q3.HttpUrls;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R3.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultHttpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LR3/a;", "LQ3/a;", "LQ3/i;", "executor", "Lkotlin/Function1;", "", "Le7/E;", "log", "<init>", "(LQ3/i;Lkotlin/jvm/functions/Function1;)V", "LQ3/f;", "request", "LQ3/l;", "a", "(LQ3/f;)LQ3/l;", "message", "e", "(Ljava/lang/String;)V", "LQ3/i;", "b", "Lkotlin/jvm/functions/Function1;", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultHttpClient implements HttpClient {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpRequestExecutor executor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<String, Unit> log;

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultHttpClient(HttpRequestExecutor executor, Function1<? super String, Unit> log) {
        Intrinsics3.m34267g(executor, "executor");
        Intrinsics3.m34267g(log, "log");
        this.executor = executor;
        this.log = log;
    }

    @Override // p164Q3.HttpClient
    /* JADX INFO: renamed from: a */
    public HttpResponse mo10157a(HttpRequest request) {
        Intrinsics3.m34267g(request, "request");
        try {
            return this.executor.mo10201a(request);
        } catch (Exception e10) {
            m10293e("The request to '" + HttpUrls.m10223b(request.getUrl()) + "' could not be performed: " + e10.getMessage());
            return HttpResponse.INSTANCE.m10217a(request, e10);
        }
    }

    @Override // p164Q3.HttpClient
    /* JADX INFO: renamed from: b */
    public HttpResponse mo10158b(String str, Function1<? super HttpRequestBuilder, Unit> function1) {
        return HttpClient.a.m10167g(this, str, function1);
    }

    @Override // p164Q3.HttpClient
    /* JADX INFO: renamed from: c */
    public HttpResponse mo10159c(String str, HttpResponseSink httpResponseSink, Function1<? super HttpRequestBuilder, Unit> function1) {
        return HttpClient.a.m10163c(this, str, httpResponseSink, function1);
    }

    @Override // p164Q3.HttpClient
    /* JADX INFO: renamed from: d */
    public HttpResponse mo10160d(String str, Function1<? super HttpRequestBuilder, Unit> function1) {
        return HttpClient.a.m10165e(this, str, function1);
    }

    /* JADX INFO: renamed from: e */
    public final void m10293e(String message) {
        try {
            this.log.invoke(message);
        } catch (Exception unused) {
        }
    }
}
