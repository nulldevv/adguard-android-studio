package t1;

/** FiltersStorageImpl.kt */
public final class u$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.u e;

    public u$g(t1.u item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.u item = this.e;
        a3.c item2 = t1.u.n(item);
        h1.b$a item3 = h1.b.k;
        d3.a item4 = new d3.a((a3.a) item3);
        Object object = item2.a(it, (a3.a) item4);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
