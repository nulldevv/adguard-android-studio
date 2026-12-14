package Q3;

/** HttpResponse.kt */
public final class l$a {
    public l$a() {}

    public l$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final Q3.l a(Q3.f request, Exception exception) {
        kotlin.jvm.internal.p.g((Object) request, "request");
        kotlin.jvm.internal.p.g((Object) exception, "exception");
        String text = request.f();
        Q3.l item = new Q3.l(request, text, -1, (byte[]) null, exception);
        return item;
    }

    public final Q3.l b(Q3.f request, String reason) {
        kotlin.jvm.internal.p.g((Object) request, "request");
        kotlin.jvm.internal.p.g((Object) reason, "reason");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(reason);
        return this.a(request, (Exception) unsupportedOperationException);
    }
}
