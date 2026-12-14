package E1;

/** DnsServersSettingsStorageImpl.kt */
public final class k$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.k e;

    public k$b(E1.k item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.k item = this.e;
        X3.c item2 = E1.k.b(item);
        E1.k item3 = this.e;
        H3.b item4 = E1.k.a(item3);
        I3.b$a item5 = new I3.b$a(item4);
        a4.a item6 = new a4.a((X3.a) item5);
        Object object = item2.b(it, (X3.a) item6);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
