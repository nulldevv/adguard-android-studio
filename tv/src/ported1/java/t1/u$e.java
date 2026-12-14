package t1;

/** FiltersStorageImpl.kt */
public final class u$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.u e;

    public u$e(t1.u item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List listValue) {
        kotlin.jvm.internal.p.f((Object) listValue, "listValue");
        t1.u item = this.e;
        a3.c item2 = t1.u.n(item);
        t1.u$e$a item3 = new t1.u$e$a(listValue);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
