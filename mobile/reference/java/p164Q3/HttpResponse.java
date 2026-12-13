package p164Q3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p139N8.StringsJVM;
import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q3.l, reason: use source file name */
/* JADX INFO: compiled from: HttpResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u000fB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0019\u0010$R\u0011\u0010'\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b\"\u0010&¨\u0006("}, m34209d2 = {"LQ3/l;", "", "LQ3/f;", "request", "", "url", "", "statusCode", "", "body", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(LQ3/f;Ljava/lang/String;I[BLjava/lang/Exception;)V", "a", "()Ljava/lang/String;", "T", "Lkotlin/Function1;", "parse", "f", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "LQ3/f;", "getRequest", "()LQ3/f;", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "c", "I", "()I", "[B", "getBody", "()[B", "e", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "", "()Z", "isSuccess", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpResponse {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    public static final PrimitiveRanges2 f8689g = new PrimitiveRanges2(200, 299);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpRequest request;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int statusCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final byte[] body;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Exception exception;

    /* JADX INFO: renamed from: Q3.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HttpResponse.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LQ3/l$a;", "", "<init>", "()V", "LQ3/f;", "request", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "LQ3/l;", "a", "(LQ3/f;Ljava/lang/Exception;)LQ3/l;", "", "reason", "b", "(LQ3/f;Ljava/lang/String;)LQ3/l;", "", "NO_STATUS_CODE", "I", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final HttpResponse m10217a(HttpRequest request, Exception exception) {
            Intrinsics3.m34267g(request, "request");
            Intrinsics3.m34267g(exception, "exception");
            return new HttpResponse(request, request.getUrl(), -1, null, exception);
        }

        /* JADX INFO: renamed from: b */
        public final HttpResponse m10218b(HttpRequest request, String reason) {
            Intrinsics3.m34267g(request, "request");
            Intrinsics3.m34267g(reason, "reason");
            return m10217a(request, new UnsupportedOperationException(reason));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HttpResponse(HttpRequest request, String url, int i10, byte[] bArr, Exception exc) {
        Intrinsics3.m34267g(request, "request");
        Intrinsics3.m34267g(url, "url");
        this.request = request;
        this.url = url;
        this.statusCode = i10;
        this.body = bArr;
        this.exception = exc;
    }

    /* JADX INFO: renamed from: a */
    public final String m10211a() {
        byte[] bArr = this.body;
        if (bArr != null) {
            return StringsJVM.m8990r(bArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10215e() {
        PrimitiveRanges2 primitiveRanges2 = f8689g;
        int first = primitiveRanges2.getFirst();
        int last = primitiveRanges2.getLast();
        int i10 = this.statusCode;
        return first <= i10 && i10 <= last && this.exception == null;
    }

    /* JADX INFO: renamed from: f */
    public final <T> T m10216f(Function1<? super String, ? extends T> parse) {
        Intrinsics3.m34267g(parse, "parse");
        String strM10211a = m10211a();
        if (strM10211a == null) {
            return null;
        }
        return parse.invoke(strM10211a);
    }
}
