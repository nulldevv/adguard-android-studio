package E1;

/** FiltersStorageImpl.kt */
public final class u$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.u e;

    public u$f(E1.u item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List listValue) {
        kotlin.jvm.internal.p.g((Object) listValue, "listValue");
        E1.u item = this.e;
        X3.c item2 = E1.u.i(item);
        E1.u$f$a item3 = new E1.u$f$a(listValue);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
