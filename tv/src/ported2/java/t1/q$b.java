package t1;

/** FilteringPermissionsStorageImpl.kt */
public final class q$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.q e;

    public q$b(t1.q item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List items) {
        kotlin.jvm.internal.p.f((Object) items, "items");
        t1.q item = this.e;
        a3.c item2 = t1.q.c(item);
        d3.b item3 = new d3.b(items);
        return item2.c((a3.b) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
