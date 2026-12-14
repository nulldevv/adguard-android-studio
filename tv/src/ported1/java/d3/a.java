package d3;

/** ListDeserializer.kt */
public final class a implements a3.a {
    public final a3.a e;

    public a(a3.a itemDeserializer) {
        kotlin.jvm.internal.p.f((Object) itemDeserializer, "itemDeserializer");
        this.e = itemDeserializer;
    }

    public static final a3.a b(d3.a item) {
        return item.e;
    }

    public Object a(f3.a item) {
        java.util.List list = this.c(item);
        return list;
    }

    public java.util.List c(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        d3.a$a item = new d3.a$a(this);
        java.util.List list = view.h((kotlin.jvm.functions.Function1) item);
        if (list == null) {
            return n6.q.m();
        }
        java.util.List list2 = n6.q.j0((Iterable) list);
        if (list2 == null) {
            return n6.q.m();
        }
        return list2;
    }
}
