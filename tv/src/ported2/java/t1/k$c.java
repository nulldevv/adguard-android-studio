package t1;

/** DnsServersSettingsStorageImpl.kt */
public final class k$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.k e;

    public k$c(t1.k item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.k item = this.e;
        a3.c item2 = t1.k.b(item);
        d3.b item3 = new d3.b(it);
        return item2.c((a3.b) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
