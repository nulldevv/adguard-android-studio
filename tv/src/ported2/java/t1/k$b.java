package t1;

/** DnsServersSettingsStorageImpl.kt */
public final class k$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.k e;

    public k$b(t1.k item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.k item = this.e;
        a3.c item2 = t1.k.b(item);
        t1.k item3 = this.e;
        K2.b item4 = t1.k.a(item3);
        L2.b$a item5 = new L2.b$a(item4);
        d3.a item6 = new d3.a((a3.a) item5);
        Object object = item2.a(it, (a3.a) item6);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
