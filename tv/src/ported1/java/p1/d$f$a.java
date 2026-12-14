package p1;

/** FilteringLogStorageImpl.kt */
public final class d$f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final p1.d$f$a e;

    static {
        p1.d$f$a item = new p1.d$f$a();
        e = item;
    }

    public d$f$a() {
        super(1);
    }

    public final java.util.List a(f3.a arrayView) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        p1.d$f$a$a item = p1.d$f$a$a.e;
        java.util.List list = arrayView.h((kotlin.jvm.functions.Function1) item);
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
