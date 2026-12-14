package M;

/** ImportAssistantImpl.kt */
public final class f$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final M.f$c$a e;

    static {
        M.f$c$a item = new M.f$c$a();
        e = item;
    }

    public f$c$a() {
        super(1);
    }

    public final java.util.List a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        M.f$c$a$a item = M.f$c$a$a.e;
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
