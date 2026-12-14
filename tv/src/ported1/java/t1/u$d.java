package t1;

/** FiltersStorageImpl.kt */
public final class u$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.u e;

    public u$d(t1.u item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.u item = this.e;
        a3.c item2 = t1.u.n(item);
        t1.u$d$a item3 = t1.u$d$a.e;
        Object object = item2.b(it, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
