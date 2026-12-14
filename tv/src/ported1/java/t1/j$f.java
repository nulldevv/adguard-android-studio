package t1;

/** DnsFiltersStorageImpl.kt */
public final class j$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.j e;

    public j$f(t1.j item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.j item = this.e;
        a3.c item2 = t1.j.g(item);
        g1.a$a item3 = g1.a.j;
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
