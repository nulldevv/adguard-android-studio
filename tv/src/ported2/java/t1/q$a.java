package t1;

/** FilteringPermissionsStorageImpl.kt */
public final class q$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.q e;

    public q$a(t1.q item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.q item = this.e;
        a3.c item2 = t1.q.c(item);
        o1.m$a item3 = o1.m.l;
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
