package Q3;

/** HttpClient.kt */
public final class a$a {
    private a$a() {}

    public static Q3.f a(Q3.a item, Q3.j item2, String text, kotlin.jvm.functions.Function1 function1, Q3.n item3) {
        Q3.h item4 = new Q3.h(item3);
        item4.k(item2);
        item4.l(text);
        function1.invoke((Object) item4);
        return item4.a();
    }

    public static Q3.f b(Q3.a item, Q3.j item2, String text, kotlin.jvm.functions.Function1 function1, Q3.n item3, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildRequest");
            throw unsupportedOperationException;
        }
        int value2 = (value & 8);
        if (value2 == 0) {
            return Q3.a$a.a(item, item2, text, function1, item3);
        }
        return Q3.a$a.a(item, item2, text, function1, (Q3.n) null);
    }

    public static Q3.l c(Q3.a item, String url, Q3.n sink, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        kotlin.jvm.internal.p.g((Object) sink, "sink");
        kotlin.jvm.internal.p.g((Object) block, "block");
        Q3.j item2 = Q3.j.GET;
        Q3.f item3 = Q3.a$a.a(item, item2, url, block, sink);
        return item.a(item3);
    }

    public static Q3.l d(Q3.a item, String text, Q3.n item2, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: download");
            throw unsupportedOperationException;
        }
        int value2 = (value & 4);
        if (value2 == 0) {
            return item.c(text, item2, function1);
        }
        Q3.a$a$a item3 = Q3.a$a$a.e;
        return item.c(text, item2, (kotlin.jvm.functions.Function1) item3);
    }

    public static Q3.l e(Q3.a item, String url, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        kotlin.jvm.internal.p.g((Object) block, "block");
        Q3.j item2 = Q3.j.GET;
        Q3.f item3 = Q3.a$a.b(item, item2, url, block, (Q3.n) null, 8, (Object) null);
        return item.a(item3);
    }

    public static Q3.l f(Q3.a item, String text, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            return item.d(text, function1);
        }
        Q3.a$a$b item2 = Q3.a$a$b.e;
        return item.d(text, (kotlin.jvm.functions.Function1) item2);
    }

    public static Q3.l g(Q3.a item, String url, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        kotlin.jvm.internal.p.g((Object) block, "block");
        Q3.j item2 = Q3.j.POST;
        Q3.f item3 = Q3.a$a.b(item, item2, url, block, (Q3.n) null, 8, (Object) null);
        return item.a(item3);
    }
}
