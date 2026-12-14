package E1;

/** FiltersStorageImpl.kt */
public final class u$e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E1.u$e$a e;

    static {
        E1.u$e$a item = new E1.u$e$a();
        e = item;
    }

    public u$e$a() {
        super(1);
    }

    public final java.util.List a(c4.a jsonView) {
        kotlin.jvm.internal.p.g((Object) jsonView, "jsonView");
        E1.u$e$a$a item = E1.u$e$a$a.e;
        java.util.List list = jsonView.h((kotlin.jvm.functions.Function1) item);
        if (list == null) {
            return null;
        }
        java.util.List list2 = f7.q.i0((Iterable) list);
        if (list2 == null) {
            return null;
        }
        java.util.List list3 = f7.q.Z0((Iterable) list2);
        return list3;
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        java.util.List list = this.a(item);
        return list;
    }
}
