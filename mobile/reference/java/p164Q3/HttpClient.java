package p164Q3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Q3.a, reason: use source file name */
/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ5\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LQ3/a;", "", "LQ3/f;", "request", "LQ3/l;", "a", "(LQ3/f;)LQ3/l;", "", "url", "Lkotlin/Function1;", "LQ3/h;", "Le7/E;", "block", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LQ3/l;", "b", "LQ3/n;", "sink", "c", "(Ljava/lang/String;LQ3/n;Lkotlin/jvm/functions/Function1;)LQ3/l;", "LQ3/j;", "method", "buildRequest", "(LQ3/j;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQ3/n;)LQ3/f;", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface HttpClient {

    /* JADX INFO: renamed from: Q3.a$a */
    /* JADX INFO: compiled from: HttpClient.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: Q3.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpClient.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10970a extends Lambda implements Function1<HttpRequestBuilder, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C10970a f8651e = new C10970a();

            public C10970a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m10168a(HttpRequestBuilder httpRequestBuilder) {
                Intrinsics3.m34267g(httpRequestBuilder, "$this$null");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
                m10168a(httpRequestBuilder);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: Q3.a$a$b */
        /* JADX INFO: compiled from: HttpClient.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<HttpRequestBuilder, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f8652e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m10169a(HttpRequestBuilder httpRequestBuilder) {
                Intrinsics3.m34267g(httpRequestBuilder, "$this$null");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
                m10169a(httpRequestBuilder);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: a */
        public static HttpRequest m10161a(HttpClient httpClient, HttpRequestMethod httpRequestMethod, String str, Function1<? super HttpRequestBuilder, Unit> function1, HttpResponseSink httpResponseSink) {
            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder(httpResponseSink);
            httpRequestBuilder.m10198k(httpRequestMethod);
            httpRequestBuilder.m10199l(str);
            function1.invoke(httpRequestBuilder);
            return httpRequestBuilder.m10188a();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ HttpRequest m10162b(HttpClient httpClient, HttpRequestMethod httpRequestMethod, String str, Function1 function1, HttpResponseSink httpResponseSink, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildRequest");
            }
            if ((i10 & 8) != 0) {
                httpResponseSink = null;
            }
            return m10161a(httpClient, httpRequestMethod, str, function1, httpResponseSink);
        }

        /* JADX INFO: renamed from: c */
        public static HttpResponse m10163c(HttpClient httpClient, String url, HttpResponseSink sink, Function1<? super HttpRequestBuilder, Unit> block) {
            Intrinsics3.m34267g(url, "url");
            Intrinsics3.m34267g(sink, "sink");
            Intrinsics3.m34267g(block, "block");
            return httpClient.mo10157a(m10161a(httpClient, HttpRequestMethod.GET, url, block, sink));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: d */
        public static /* synthetic */ HttpResponse m10164d(HttpClient httpClient, String str, HttpResponseSink httpResponseSink, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: download");
            }
            if ((i10 & 4) != 0) {
                function1 = C10970a.f8651e;
            }
            return httpClient.mo10159c(str, httpResponseSink, function1);
        }

        /* JADX INFO: renamed from: e */
        public static HttpResponse m10165e(HttpClient httpClient, String url, Function1<? super HttpRequestBuilder, Unit> block) {
            Intrinsics3.m34267g(url, "url");
            Intrinsics3.m34267g(block, "block");
            return httpClient.mo10157a(m10162b(httpClient, HttpRequestMethod.GET, url, block, null, 8, null));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ HttpResponse m10166f(HttpClient httpClient, String str, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
            }
            if ((i10 & 2) != 0) {
                function1 = b.f8652e;
            }
            return httpClient.mo10160d(str, function1);
        }

        /* JADX INFO: renamed from: g */
        public static HttpResponse m10167g(HttpClient httpClient, String url, Function1<? super HttpRequestBuilder, Unit> block) {
            Intrinsics3.m34267g(url, "url");
            Intrinsics3.m34267g(block, "block");
            return httpClient.mo10157a(m10162b(httpClient, HttpRequestMethod.POST, url, block, null, 8, null));
        }
    }

    /* JADX INFO: renamed from: a */
    HttpResponse mo10157a(HttpRequest request);

    /* JADX INFO: renamed from: b */
    HttpResponse mo10158b(String url, Function1<? super HttpRequestBuilder, Unit> block);

    /* JADX INFO: renamed from: c */
    HttpResponse mo10159c(String url, HttpResponseSink sink, Function1<? super HttpRequestBuilder, Unit> block);

    /* JADX INFO: renamed from: d */
    HttpResponse mo10160d(String url, Function1<? super HttpRequestBuilder, Unit> block);
}
