package T2;

/** HttpResponse.kt */
public final class l$a {
    public l$a() {}

    public l$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final T2.l a(T2.f request, Exception exception) {
        kotlin.jvm.internal.p.f((Object) request, "request");
        kotlin.jvm.internal.p.f((Object) exception, "exception");
        String text = request.f();
        T2.l item = new T2.l(request, text, -1, (byte[]) null, exception);
        return item;
    }

    public final T2.l b(T2.f request, String reason) {
        kotlin.jvm.internal.p.f((Object) request, "request");
        kotlin.jvm.internal.p.f((Object) reason, "reason");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(reason);
        return this.a(request, (Exception) unsupportedOperationException);
    }
}
