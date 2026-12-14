package F0;

/** Adaptation_N99.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final F0.a$c e;

    static {
        F0.a$c item = new F0.a$c();
        e = item;
    }

    public a$c() {
        super(1);
    }

    public final java.util.List a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        F0.a$c$a item = F0.a$c$a.e;
        java.util.List list = view.h((kotlin.jvm.functions.Function1) item);
        if (list == null) {
            return null;
        }
        java.util.List list2 = f7.q.i0((Iterable) list);
        return list2;
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        java.util.List list = this.a(item);
        return list;
    }
}
