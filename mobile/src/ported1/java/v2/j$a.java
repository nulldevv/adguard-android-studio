package v2;

/** DuckDuckGoSuggestionResponse.kt */
public final class j$a implements X3.a {
    public j$a() {}

    public j$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        v2.j item2 = this.b(item);
        return item2;
    }

    public v2.j b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        v2.j$a$a item = v2.j$a$a.e;
        java.util.List list = view.h((kotlin.jvm.functions.Function1) item);
        if (list == null) {
            java.util.List list2 = f7.q.m();
            return new v2.j(list2);
        }
        java.util.List list3 = f7.q.i0((Iterable) list);
        if (list3 == null) {
            java.util.List list4 = f7.q.m();
            return new v2.j(list4);
        }
        return new v2.j(list3);
    }
}
