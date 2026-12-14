package A1;

/** FilteringLogStorageImpl.kt */
public final class d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A1.d e;

    public d$c(A1.d item) {
        super(1);
        this.e = item;
    }

    public final java.util.Set a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        A1.d item = this.e;
        X3.c item2 = A1.d.a(item);
        A1.d$c$a item3 = A1.d$c$a.e;
        Object object = item2.a(it, (kotlin.jvm.functions.Function1) item3);
        java.util.List list = (java.util.List) object;
        if (list == null) {
            return null;
        }
        java.util.List list2 = f7.q.i0((Iterable) list);
        if (list2 == null) {
            return null;
        }
        java.util.Set set = f7.q.d1((Iterable) list2);
        return set;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.Set set = this.a(text);
        return set;
    }
}
