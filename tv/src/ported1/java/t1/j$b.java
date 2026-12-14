package t1;

/** DnsFiltersStorageImpl.kt */
public final class j$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.j e;

    public j$b(t1.j item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List rules) {
        kotlin.jvm.internal.p.f((Object) rules, "rules");
        t1.j item = this.e;
        a3.c item2 = t1.j.g(item);
        t1.j$b$a item3 = new t1.j$b$a(rules);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
