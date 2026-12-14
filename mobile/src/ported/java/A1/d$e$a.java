package A1;

/** FilteringLogStorageImpl.kt */
public final class d$e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final A1.d$e$a e;

    static {
        A1.d$e$a item = new A1.d$e$a();
        e = item;
    }

    public d$e$a() {
        super(1);
    }

    public final java.util.List a(c4.a arrayView) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        A1.d$e$a$a item = A1.d$e$a$a.e;
        java.util.List list = arrayView.h((kotlin.jvm.functions.Function1) item);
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
