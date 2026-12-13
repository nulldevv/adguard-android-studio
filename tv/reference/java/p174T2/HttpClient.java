package p174T2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: T2.a, reason: use source file name */
/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ5\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"LT2/a;", "", "LT2/f;", "request", "LT2/l;", "a", "(LT2/f;)LT2/l;", "", "url", "Lkotlin/Function1;", "LT2/h;", "Lm6/E;", "block", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LT2/l;", "b", "LT2/n;", "sink", "c", "(Ljava/lang/String;LT2/n;Lkotlin/jvm/functions/Function1;)LT2/l;", "LT2/j;", "method", "buildRequest", "(LT2/j;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LT2/n;)LT2/f;", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface HttpClient {

    /* JADX INFO: renamed from: T2.a$a */
    /* JADX INFO: compiled from: HttpClient.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: T2.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpClient.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7720a extends Lambda implements Function1<HttpRequestBuilder, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C7720a f5406e = new C7720a();

            public C7720a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m6231a(HttpRequestBuilder httpRequestBuilder) {
                Intrinsics.m19859f(httpRequestBuilder, "$this$null");
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
                m6231a(httpRequestBuilder);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: T2.a$a$b */
        /* JADX INFO: compiled from: HttpClient.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<HttpRequestBuilder, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f5407e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m6232a(HttpRequestBuilder httpRequestBuilder) {
                Intrinsics.m19859f(httpRequestBuilder, "$this$null");
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
                m6232a(httpRequestBuilder);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: a */
        public static HttpRequest m6224a(HttpClient httpClient, HttpRequestMethod httpRequestMethod, String str, Function1<? super HttpRequestBuilder, Unit> function1, HttpResponseSink httpResponseSink) {
            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder(httpResponseSink);
            httpRequestBuilder.m6261k(httpRequestMethod);
            httpRequestBuilder.m6262l(str);
            function1.invoke(httpRequestBuilder);
            return httpRequestBuilder.m6251a();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ HttpRequest m6225b(HttpClient httpClient, HttpRequestMethod httpRequestMethod, String str, Function1 function1, HttpResponseSink httpResponseSink, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildRequest");
            }
            if ((i9 & 8) != 0) {
                httpResponseSink = null;
            }
            return m6224a(httpClient, httpRequestMethod, str, function1, httpResponseSink);
        }

        /* JADX INFO: renamed from: c */
        public static HttpResponse m6226c(HttpClient httpClient, String url, HttpResponseSink sink, Function1<? super HttpRequestBuilder, Unit> block) {
            Intrinsics.m19859f(url, "url");
            Intrinsics.m19859f(sink, "sink");
            Intrinsics.m19859f(block, "block");
            return httpClient.mo6220a(m6224a(httpClient, HttpRequestMethod.GET, url, block, sink));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: d */
        public static /* synthetic */ HttpResponse m6227d(HttpClient httpClient, String str, HttpResponseSink httpResponseSink, Function1 function1, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: download");
            }
            if ((i9 & 4) != 0) {
                function1 = C7720a.f5406e;
            }
            return httpClient.mo6222c(str, httpResponseSink, function1);
        }

        /* JADX INFO: renamed from: e */
        public static HttpResponse m6228e(HttpClient httpClient, String url, Function1<? super HttpRequestBuilder, Unit> block) {
            Intrinsics.m19859f(url, "url");
            Intrinsics.m19859f(block, "block");
            return httpClient.mo6220a(m6225b(httpClient, HttpRequestMethod.GET, url, block, null, 8, null));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ HttpResponse m6229f(HttpClient httpClient, String str, Function1 function1, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
            }
            if ((i9 & 2) != 0) {
                function1 = b.f5407e;
            }
            return httpClient.mo6223d(str, function1);
        }

        /* JADX INFO: renamed from: g */
        public static HttpResponse m6230g(HttpClient httpClient, String url, Function1<? super HttpRequestBuilder, Unit> block) {
            Intrinsics.m19859f(url, "url");
            Intrinsics.m19859f(block, "block");
            return httpClient.mo6220a(m6225b(httpClient, HttpRequestMethod.POST, url, block, null, 8, null));
        }
    }

    /* JADX INFO: renamed from: a */
    HttpResponse mo6220a(HttpRequest request);

    /* JADX INFO: renamed from: b */
    HttpResponse mo6221b(String url, Function1<? super HttpRequestBuilder, Unit> block);

    /* JADX INFO: renamed from: c */
    HttpResponse mo6222c(String url, HttpResponseSink sink, Function1<? super HttpRequestBuilder, Unit> block);

    /* JADX INFO: renamed from: d */
    HttpResponse mo6223d(String url, Function1<? super HttpRequestBuilder, Unit> block);
}
