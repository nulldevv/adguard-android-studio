package p1;

/** FilteringLogStorageImpl.kt */
public final class d$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p1.d e;

    public d$e(p1.d item) {
        super(1);
        this.e = item;
    }

    public final java.util.Set a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        p1.d item = this.e;
        a3.c item2 = p1.d.m(item);
        p1.d$e$a item3 = p1.d$e$a.e;
        Object object = item2.b(it, (kotlin.jvm.functions.Function1) item3);
        java.util.List list = (java.util.List) object;
        if (list == null) {
            return null;
        }
        java.util.Set set = n6.q.d1((Iterable) list);
        return set;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.Set set = this.a(text);
        return set;
    }
}
