package t1;

/** HomeStoryCardsStorageImpl.kt */
public final class A$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final t1.A$a$a e;

    static {
        t1.A$a$a item = new t1.A$a$a();
        e = item;
    }

    public A$a$a() {
        super(1);
    }

    public final java.util.List a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        t1.A$a$a$a item = t1.A$a$a$a.e;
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
