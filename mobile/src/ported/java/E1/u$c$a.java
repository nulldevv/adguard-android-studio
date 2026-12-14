package E1;

/** FiltersStorageImpl.kt */
public final class u$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E1.u$c$a e;

    static {
        E1.u$c$a item = new E1.u$c$a();
        e = item;
    }

    public u$c$a() {
        super(1);
    }

    public final java.util.Set a(c4.a jsonView) {
        kotlin.jvm.internal.p.g((Object) jsonView, "jsonView");
        E1.u$c$a$a item = E1.u$c$a$a.e;
        java.util.List list = jsonView.h((kotlin.jvm.functions.Function1) item);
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
        c4.a item = (c4.a) object;
        java.util.Set set = this.a(item);
        return set;
    }
}
