package a4;

/** ListDeserializer.kt */
public final class a implements X3.a {
    public final X3.a e;

    public a(X3.a itemDeserializer) {
        kotlin.jvm.internal.p.g((Object) itemDeserializer, "itemDeserializer");
        this.e = itemDeserializer;
    }

    public static final X3.a b(a4.a item) {
        return item.e;
    }

    public Object a(c4.a item) {
        java.util.List list = this.c(item);
        return list;
    }

    public java.util.List c(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        a4.a$a item = new a4.a$a(this);
        java.util.List list = view.h((kotlin.jvm.functions.Function1) item);
        if (list == null) {
            return f7.q.m();
        }
        java.util.List list2 = f7.q.i0((Iterable) list);
        if (list2 == null) {
            return f7.q.m();
        }
        return list2;
    }
}
