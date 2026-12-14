package t1;

/** FiltersStorageImpl.kt */
public final class u$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t1.u$d$a e;

    static {
        t1.u$d$a item = new t1.u$d$a();
        e = item;
    }

    public u$d$a() {
        super(1);
    }

    public final java.util.List a(f3.a jsonView) {
        kotlin.jvm.internal.p.f((Object) jsonView, "jsonView");
        t1.u$d$a$a item = t1.u$d$a$a.e;
        java.util.List list = jsonView.h((kotlin.jvm.functions.Function1) item);
        if (list == null) {
            return null;
        }
        java.util.List list2 = n6.q.j0((Iterable) list);
        if (list2 == null) {
            return null;
        }
        java.util.List list3 = n6.q.Z0((Iterable) list2);
        return list3;
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        java.util.List list = this.a(item);
        return list;
    }
}
