package t1;

/** DnsFiltersStorageImpl.kt */
public final class j$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.j e;

    public j$c(t1.j item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.j item = this.e;
        a3.c item2 = t1.j.g(item);
        t1.j$c$a item3 = t1.j$c$a.e;
        Object object = item2.b(it, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
