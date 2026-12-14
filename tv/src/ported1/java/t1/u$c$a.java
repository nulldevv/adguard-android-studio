package t1;

/** FiltersStorageImpl.kt */
public final class u$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t1.u$c$a e;

    static {
        t1.u$c$a item = new t1.u$c$a();
        e = item;
    }

    public u$c$a() {
        super(1);
    }

    public final java.util.Set a(f3.a jsonView) {
        kotlin.jvm.internal.p.f((Object) jsonView, "jsonView");
        t1.u$c$a$a item = t1.u$c$a$a.e;
        java.util.List list = jsonView.h((kotlin.jvm.functions.Function1) item);
        if (list == null) {
            return null;
        }
        java.util.List list2 = n6.q.j0((Iterable) list);
        if (list2 == null) {
            return null;
        }
        java.util.Set set = n6.q.d1((Iterable) list2);
        return set;
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        java.util.Set set = this.a(item);
        return set;
    }
}
