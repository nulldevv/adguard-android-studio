package p183U2;

import p174T2.HttpClient;
import p174T2.HttpRequest;
import p174T2.HttpRequestBuilder;
import p174T2.HttpRequestExecutor;
import p174T2.HttpResponse;
import p174T2.HttpResponseSink;
import p174T2.HttpUrls;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U2.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultHttpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"LU2/a;", "LT2/a;", "LT2/i;", "executor", "Lkotlin/Function1;", "", "Lm6/E;", "log", "<init>", "(LT2/i;Lkotlin/jvm/functions/Function1;)V", "LT2/f;", "request", "LT2/l;", "a", "(LT2/f;)LT2/l;", "message", "e", "(Ljava/lang/String;)V", "LT2/i;", "b", "Lkotlin/jvm/functions/Function1;", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DefaultHttpClient implements HttpClient {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpRequestExecutor executor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<String, Unit> log;

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultHttpClient(HttpRequestExecutor executor, Function1<? super String, Unit> log) {
        Intrinsics.m19859f(executor, "executor");
        Intrinsics.m19859f(log, "log");
        this.executor = executor;
        this.log = log;
    }

    @Override // p174T2.HttpClient
    /* JADX INFO: renamed from: a */
    public HttpResponse mo6220a(HttpRequest request) {
        Intrinsics.m19859f(request, "request");
        try {
            return this.executor.mo6264a(request);
        } catch (Exception e9) {
            m6502e("The request to '" + HttpUrls.m6286b(request.getUrl()) + "' could not be performed: " + e9.getMessage());
            return HttpResponse.INSTANCE.m6280a(request, e9);
        }
    }

    @Override // p174T2.HttpClient
    /* JADX INFO: renamed from: b */
    public HttpResponse mo6221b(String str, Function1<? super HttpRequestBuilder, Unit> function1) {
        return HttpClient.a.m6230g(this, str, function1);
    }

    @Override // p174T2.HttpClient
    /* JADX INFO: renamed from: c */
    public HttpResponse mo6222c(String str, HttpResponseSink httpResponseSink, Function1<? super HttpRequestBuilder, Unit> function1) {
        return HttpClient.a.m6226c(this, str, httpResponseSink, function1);
    }

    @Override // p174T2.HttpClient
    /* JADX INFO: renamed from: d */
    public HttpResponse mo6223d(String str, Function1<? super HttpRequestBuilder, Unit> function1) {
        return HttpClient.a.m6228e(this, str, function1);
    }

    /* JADX INFO: renamed from: e */
    public final void m6502e(String message) {
        try {
            this.log.invoke(message);
        } catch (Exception unused) {
        }
    }
}
