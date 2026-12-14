package n0;

/** Adaptation_N100.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final n0.a$c e;

    static {
        n0.a$c item = new n0.a$c();
        e = item;
    }

    public a$c() {
        super(1);
    }

    public final java.util.List a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        n0.a$c$a item = n0.a$c$a.e;
        java.util.List list = view.h((kotlin.jvm.functions.Function1) item);
        if (list == null) {
            return null;
        }
        java.util.List list2 = n6.q.j0((Iterable) list);
        return list2;
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        java.util.List list = this.a(item);
        return list;
    }
}
