package E1;

/** FiltersStorageImpl.kt */
public final class u$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.u e;

    public u$g(E1.u item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.u item = this.e;
        X3.c item2 = E1.u.i(item);
        p1.a$a item3 = p1.a.r;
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
