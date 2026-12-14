package t1;

/** UiSettingsStorageImpl.kt */
public final class X$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t1.X$d$a e;

    static {
        t1.X$d$a item = new t1.X$d$a();
        e = item;
    }

    public X$d$a() {
        super(1);
    }

    public final java.util.List a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        t1.X$d$a$a item = t1.X$d$a$a.e;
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
