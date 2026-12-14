package E1;

/** DnsFiltersStorageImpl.kt */
public final class j$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.j e;

    public j$f(E1.j item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.j item = this.e;
        X3.c item2 = E1.j.i(item);
        o1.a$a item3 = o1.a.j;
        a4.a item4 = new a4.a((X3.a) item3);
        Object object = item2.b(it, (X3.a) item4);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
