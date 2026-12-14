package E1;

/** FirewallSettingsStorageImpl.kt */
public final class w$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.w e;

    public w$a(E1.w item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.w item = this.e;
        X3.c item2 = E1.w.a(item);
        z1.l item3 = new z1.l((java.util.List) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, 63, (kotlin.jvm.internal.h) null);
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
