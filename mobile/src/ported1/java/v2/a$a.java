package v2;

/** BaiduSuggestionResponse.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        v2.a item2 = this.b(item);
        return item2;
    }

    public v2.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        v2.a$a$a item = v2.a$a$a.e;
        java.util.List list = view.m("g", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            return new v2.a((java.util.List) null);
        }
        java.util.List list2 = f7.q.i0((Iterable) list);
        return new v2.a(list2);
    }
}
