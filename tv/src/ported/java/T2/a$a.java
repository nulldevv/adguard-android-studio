package T2;

/** HttpClient.kt */
public final class a$a {
    private a$a() {}

    public static T2.f a(T2.a item, T2.j item2, String text, kotlin.jvm.functions.Function1 function1, T2.n item3) {
        T2.h item4 = new T2.h(item3);
        item4.k(item2);
        item4.l(text);
        function1.invoke((Object) item4);
        return item4.a();
    }

    public static T2.f b(T2.a item, T2.j item2, String text, kotlin.jvm.functions.Function1 function1, T2.n item3, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildRequest");
            throw unsupportedOperationException;
        }
        int value2 = (value & 8);
        if (value2 == 0) {
            return T2.a$a.a(item, item2, text, function1, item3);
        }
        return T2.a$a.a(item, item2, text, function1, (T2.n) null);
    }

    public static T2.l c(T2.a item, String url, T2.n sink, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        kotlin.jvm.internal.p.f((Object) sink, "sink");
        kotlin.jvm.internal.p.f((Object) block, "block");
        T2.j item2 = T2.j.GET;
        T2.f item3 = T2.a$a.a(item, item2, url, block, sink);
        return item.a(item3);
    }

    public static T2.l d(T2.a item, String text, T2.n item2, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: download");
            throw unsupportedOperationException;
        }
        int value2 = (value & 4);
        if (value2 == 0) {
            return item.c(text, item2, function1);
        }
        T2.a$a$a item3 = T2.a$a$a.e;
        return item.c(text, item2, (kotlin.jvm.functions.Function1) item3);
    }

    public static T2.l e(T2.a item, String url, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        kotlin.jvm.internal.p.f((Object) block, "block");
        T2.j item2 = T2.j.GET;
        T2.f item3 = T2.a$a.b(item, item2, url, block, (T2.n) null, 8, (Object) null);
        return item.a(item3);
    }

    public static T2.l f(T2.a item, String text, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            return item.d(text, function1);
        }
        T2.a$a$b item2 = T2.a$a$b.e;
        return item.d(text, (kotlin.jvm.functions.Function1) item2);
    }

    public static T2.l g(T2.a item, String url, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        kotlin.jvm.internal.p.f((Object) block, "block");
        T2.j item2 = T2.j.POST;
        T2.f item3 = T2.a$a.b(item, item2, url, block, (T2.n) null, 8, (Object) null);
        return item.a(item3);
    }
}
