package t1;

/** FirewallSettingsStorageImpl.kt */
public final class w$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.w e;

    public w$a(t1.w item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.w item = this.e;
        a3.c item2 = t1.w.j(item);
        o1.l item3 = new o1.l((java.util.List) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, 63, (kotlin.jvm.internal.h) null);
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
