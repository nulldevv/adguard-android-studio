package E1;

/** HttpsFilteringSettingsStorageImpl.kt */
public final class C$l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E1.C$l$a e;

    static {
        E1.C$l$a item = new E1.C$l$a();
        e = item;
    }

    public C$l$a() {
        super(1);
    }

    public final java.util.List a(c4.a jsonView) {
        kotlin.jvm.internal.p.g((Object) jsonView, "jsonView");
        E1.C$l$a$a item = E1.C$l$a$a.e;
        java.util.List list = jsonView.h((kotlin.jvm.functions.Function1) item);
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
