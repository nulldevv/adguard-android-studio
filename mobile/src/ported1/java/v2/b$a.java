package v2;

/** BingSuggestionResponse.kt */
public final class b$a implements X3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        v2.b item2 = this.b(item);
        return item2;
    }

    public v2.b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        v2.b$a$a item = v2.b$a$a.e;
        java.util.List list = view.m("s", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            return new v2.b((java.util.List) null);
        }
        java.util.List list2 = f7.q.i0((Iterable) list);
        return new v2.b(list2);
    }
}
