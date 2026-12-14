package t1;

/** OutboundProxySettingsStorageImpl.kt */
public final class K$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.K e;

    public K$c(t1.K item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.K item = this.e;
        a3.c item2 = t1.K.i(item);
        C0.c item3 = new C0.c((Integer) null, (String) null, (C0.c$a) null, false, 15, (kotlin.jvm.internal.h) null);
        d3.a item4 = new d3.a((a3.a) item3);
        Object object = item2.a(it, (a3.a) item4);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
