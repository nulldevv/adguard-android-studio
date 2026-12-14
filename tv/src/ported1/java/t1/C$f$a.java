package t1;

/** HttpsFilteringSettingsStorageImpl.kt */
public final class C$f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t1.C$f$a e;

    static {
        t1.C$f$a item = new t1.C$f$a();
        e = item;
    }

    public C$f$a() {
        super(1);
    }

    public final java.util.List a(f3.a jsonView) {
        kotlin.jvm.internal.p.f((Object) jsonView, "jsonView");
        t1.C$f$a$a item = t1.C$f$a$a.e;
        java.util.List list = jsonView.h((kotlin.jvm.functions.Function1) item);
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
