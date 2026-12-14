package E1;

/** FiltersStorageImpl.kt */
public final class u$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.u e;

    public u$d(E1.u item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.Set setValue) {
        kotlin.jvm.internal.p.g((Object) setValue, "setValue");
        E1.u item = this.e;
        X3.c item2 = E1.u.i(item);
        E1.u$d$a item3 = new E1.u$d$a(setValue);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.Set set = (java.util.Set) object;
        String text = this.a(set);
        return text;
    }
}
