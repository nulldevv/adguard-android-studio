package t1;

/** FirewallSettingsStorageImpl.kt */
public final class w$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.w e;

    public w$d(t1.w item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List items) {
        kotlin.jvm.internal.p.f((Object) items, "items");
        t1.w item = this.e;
        a3.c item2 = t1.w.j(item);
        d3.b item3 = new d3.b(items);
        return item2.c((a3.b) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
