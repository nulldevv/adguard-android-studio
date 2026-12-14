package E1;

/** FiltersStorageImpl.kt */
public final class u$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.u e;

    public u$e(E1.u item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.u item = this.e;
        X3.c item2 = E1.u.i(item);
        E1.u$e$a item3 = E1.u$e$a.e;
        Object object = item2.a(it, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
