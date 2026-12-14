package E1;

/** DnsServersSettingsStorageImpl.kt */
public final class k$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.k e;

    public k$c(E1.k item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.k item = this.e;
        X3.c item2 = E1.k.b(item);
        a4.b item3 = new a4.b(it);
        return item2.c((X3.b) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
