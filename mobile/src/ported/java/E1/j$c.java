package E1;

/** DnsFiltersStorageImpl.kt */
public final class j$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.j e;

    public j$c(E1.j item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.j item = this.e;
        X3.c item2 = E1.j.i(item);
        E1.j$c$a item3 = E1.j$c$a.e;
        Object object = item2.a(it, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
