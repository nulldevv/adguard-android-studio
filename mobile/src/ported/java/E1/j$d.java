package E1;

/** DnsFiltersStorageImpl.kt */
public final class j$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.j e;

    public j$d(E1.j item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List rules) {
        kotlin.jvm.internal.p.g((Object) rules, "rules");
        E1.j item = this.e;
        X3.c item2 = E1.j.i(item);
        E1.j$d$a item3 = new E1.j$d$a(rules);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
