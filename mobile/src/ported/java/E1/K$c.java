package E1;

/** OutboundProxySettingsStorageImpl.kt */
public final class K$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.K e;

    public K$c(E1.K item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.K item = this.e;
        X3.c item2 = E1.K.a(item);
        I0.c item3 = new I0.c((Integer) null, (String) null, (I0.c$a) null, false, 15, (kotlin.jvm.internal.h) null);
        a4.a item4 = new a4.a((X3.a) item3);
        Object object = item2.b(it, (X3.a) item4);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
